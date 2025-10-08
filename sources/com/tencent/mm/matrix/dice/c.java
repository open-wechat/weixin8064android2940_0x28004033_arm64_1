package com.tencent.mm.matrix.dice;

import com.tencent.mm.app.b0;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import rd5.t0;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static final c f64698f = new c();

    /* renamed from: d, reason: collision with root package name */
    public final Map f64699d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public IListener f64700e;

    public synchronized void a(a aVar) {
        if (((ConcurrentHashMap) this.f64699d).containsKey(aVar.key())) {
            throw new IllegalArgumentException(aVar.key() + " dice already exists");
        }
        ((ConcurrentHashMap) this.f64699d).put(aVar.key(), aVar);
        b(aVar);
        if (this.f64700e == null) {
            final b0 b0Var = b0.f50648d;
            IListener<PostSyncTaskEvent> iListener = new IListener<PostSyncTaskEvent>(b0Var) { // from class: com.tencent.mm.matrix.dice.DiceCup$1
                {
                    this.__eventId = -790196534;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    ((t0) t0.f344539d).h(this.f64694d, "MicroMsg.DiceCup");
                    this.f64694d.f64700e.dead();
                    return false;
                }
            };
            this.f64700e = iListener;
            iListener.alive();
        }
    }

    public final void b(a aVar) {
        try {
            m2.j("MicroMsg.DiceCup", "dice [%s]", aVar.key());
            r4 r4Var = b.f64695a;
            b.f64696b = z.f51272c + "_" + aVar.key();
            b.f64697c.getClass();
            String str = b.f64696b;
            r4 r4Var2 = b.f64695a;
            long jP = r4Var2.p(str, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jP < TimeUnit.MINUTES.toMillis(aVar.c2())) {
                m2.j("MicroMsg.DiceCup", "dice [%s] pass cycle", aVar.key());
                return;
            }
            r4Var2.y(b.f64696b, jCurrentTimeMillis);
            double dRandom = Math.random();
            if (dRandom > aVar.v2() || aVar.v2() < 0.0d) {
                return;
            }
            aVar.d9(dRandom);
        } catch (Throwable th6) {
            m2.n("MicroMsg.DiceCup", th6, "", new Object[0]);
        }
    }

    public synchronized void c(a aVar) {
        IListener iListener;
        a(aVar);
        synchronized (this) {
            ((ConcurrentHashMap) this.f64699d).remove(aVar.key());
            if (((ConcurrentHashMap) this.f64699d).isEmpty() && (iListener = this.f64700e) != null) {
                iListener.dead();
                this.f64700e = null;
            }
        }
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        Iterator it = ((ConcurrentHashMap) this.f64699d).entrySet().iterator();
        while (it.hasNext()) {
            b((a) ((Map.Entry) it.next()).getValue());
        }
    }
}
