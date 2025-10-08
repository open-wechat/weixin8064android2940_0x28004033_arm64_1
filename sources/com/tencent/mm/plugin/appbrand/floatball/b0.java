package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f73641d;

    public b0(u uVar) {
        this.f73641d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrandFloatBallLogic", "run pause, runtime:%s", this.f73641d.f73714a.f70470m);
        if (this.f73641d.f73717d != null) {
            this.f73641d.f73717d.F1();
        }
        if (this.f73641d.f73718e != null) {
            this.f73641d.f73718e.F1();
        }
        if (this.f73641d.f73719f != null) {
            this.f73641d.f73719f.F1();
        }
        if (this.f73641d.f73721h != null) {
            this.f73641d.f73721h.F1();
        }
        if (this.f73641d.f73720g != null) {
            this.f73641d.f73720g.F1();
        }
        if (this.f73641d.f73722i != null) {
            this.f73641d.f73722i.F1();
        }
        i iVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.w0.c(this.f73641d.f73714a);
        if (iVarC != null) {
            iVarC.F1();
        }
    }
}
