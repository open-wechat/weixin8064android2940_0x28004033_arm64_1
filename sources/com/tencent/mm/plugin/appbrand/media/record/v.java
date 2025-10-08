package com.tencent.mm.plugin.appbrand.media.record;

/* loaded from: classes15.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f80907d;

    public v(a0 a0Var) {
        this.f80907d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f80907d.f80845c) {
            a0.d(this.f80907d);
        }
    }
}
