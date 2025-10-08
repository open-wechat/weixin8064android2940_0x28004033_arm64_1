package a83;

import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import oh5.n;

/* loaded from: classes13.dex */
public final class f extends o0 implements Closeable {

    /* renamed from: e */
    public x73.f f1582e;

    /* renamed from: f */
    public Thread f1583f;

    /* renamed from: g */
    public final LinkedBlockingQueue f1584g = new LinkedBlockingQueue();

    /* renamed from: h */
    public final LinkedBlockingDeque f1585h = new LinkedBlockingDeque();

    /* renamed from: i */
    public final ArrayList f1586i = new ArrayList();

    public final void A(x73.f fVar, Runnable runnable) {
        if (fVar == null || o.b((HandlerThread) ((n) fVar.f421261c).getValue(), Thread.currentThread())) {
            runnable.run();
            return;
        }
        Handler handler = fVar.f421260b ? (Handler) ((n) fVar.f421262d).getValue() : null;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.GLDispatcher", "close", null);
        Iterator it = this.f1586i.iterator();
        while (it.hasNext()) {
            ((x73.a) it.next()).f421249h = false;
        }
        this.f1584g.clear();
        this.f1585h.clear();
        Thread thread = this.f1583f;
        if (thread != null) {
            thread.interrupt();
        }
        this.f1583f = null;
        x73.f fVar = this.f1582e;
        if (fVar != null) {
            ((Handler) ((n) fVar.f421262d).getValue()).post(new x73.c(fVar));
            ((HandlerThread) ((n) fVar.f421261c).getValue()).quitSafely();
        }
        this.f1582e = null;
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l context, Runnable block) {
        um0.h hVar;
        EGLContext eGLContext;
        o.g(context, "context");
        o.g(block, "block");
        m mVar = (m) context.get(m.f1590e);
        k kVar = mVar != null ? mVar.f1593d : null;
        if (kVar instanceof g) {
            A(this.f1582e, block);
            return;
        }
        if (kVar instanceof i) {
            A(this.f1582e, new a(kVar, this, block));
            return;
        }
        if (kVar instanceof j) {
            if (this.f1583f == null) {
                A(this.f1582e, new c(this));
            }
            this.f1585h.offer(block);
            return;
        }
        if (kVar instanceof h) {
            A(this.f1582e, block);
            return;
        }
        ArrayList arrayList = this.f1586i;
        boolean zIsEmpty = arrayList.isEmpty();
        LinkedBlockingQueue linkedBlockingQueue = this.f1584g;
        if (zIsEmpty || (linkedBlockingQueue.size() > arrayList.size() && arrayList.size() < 5)) {
            x73.f fVar = this.f1582e;
            if (fVar == null || (hVar = fVar.f421263e) == null || (eGLContext = hVar.f374258c) == null) {
                m2.e("MicroMsg.MTR.GLDispatcher", "main gl context is null", null);
                return;
            }
            x73.a aVar = new x73.a(linkedBlockingQueue, eGLContext, new d(arrayList), 10000L);
            arrayList.add(aVar);
            r83.g gVar = r83.g.f343355a;
            r83.g.f343372r = Math.max(r83.g.f343372r, arrayList.size());
            z(aVar);
        }
        linkedBlockingQueue.offer(block);
    }

    public final Thread z(x73.a aVar) {
        m2.j("MicroMsg.MTR.GLDispatcher", "runGlEnvironmentRunnable " + aVar.f421251m, null);
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(aVar.f421251m, -4);
        handlerThreadA.start();
        new Handler(handlerThreadA.getLooper()).post(new e(aVar, handlerThreadA));
        return handlerThreadA;
    }
}
