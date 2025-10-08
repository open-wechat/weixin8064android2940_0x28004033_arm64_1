package com.tencent.mm.plugin.appbrand.jsapi.coverview;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f75964d;

    public g(h hVar) {
        this.f75964d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f75964d;
        float f16 = hVar.f75969e;
        if (f16 >= 0.5f) {
            hVar.f75968d.u(f16);
            hVar.f75968d.h();
        }
    }
}
