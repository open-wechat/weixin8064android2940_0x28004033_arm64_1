package com.tencent.mm.plugin.appbrand.media.record;

/* loaded from: classes15.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f80909d;

    public x(a0 a0Var) {
        this.f80909d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f80909d.f80845c) {
            this.f80909d.b();
        }
    }
}
