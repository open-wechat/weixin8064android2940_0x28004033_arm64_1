package com.tencent.mm.sdk.event;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.Executor;
import rd5.t0;

/* loaded from: classes9.dex */
public abstract class IEvent {

    /* renamed from: e */
    public boolean f181875e;

    /* renamed from: d */
    public Runnable f181874d = null;

    /* renamed from: f */
    public int f181876f = 0;

    public int a() {
        if (this.f181876f == 0) {
            this.f181876f = getClass().getName().hashCode();
        }
        return this.f181876f;
    }

    public final void b(Looper looper) {
        final d dVar = d.f181880d;
        dVar.getClass();
        nh5.a.d("EventPoolImpl.asyncPublish event", this);
        nh5.a.d("EventPoolImpl.asyncPublish looper", looper);
        a();
        new q3(looper).post(new Runnable() { // from class: com.tencent.mm.sdk.event.d$$a
            @Override // java.lang.Runnable
            public final void run() {
                dVar.d(this, false);
            }
        });
    }

    public final void c(String str) {
        final d dVar = d.f181880d;
        dVar.getClass();
        a();
        ((t0) t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.sdk.event.d$$b
            @Override // java.lang.Runnable
            public final void run() {
                dVar.d(this, false);
            }
        }, str);
    }

    public final void d(Executor executor) {
        d dVar = d.f181880d;
        dVar.getClass();
        nh5.a.d("EventPoolImpl.asyncPublish event", this);
        nh5.a.d("EventPoolImpl.asyncPublish executor", executor);
        a();
        executor.execute(new f(dVar, this));
    }

    public final boolean e() {
        return d.f181880d.d(this, false);
    }
}
