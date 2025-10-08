package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f73743d;

    public z(u uVar) {
        this.f73743d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrandFloatBallLogic", "run resume, runtime:%s", this.f73743d.f73714a.f70470m);
        if (this.f73743d.f73717d != null) {
            this.f73743d.f73717d.E1();
        }
        if (this.f73743d.f73718e != null) {
            this.f73743d.f73718e.E1();
        }
        if (this.f73743d.f73719f != null) {
            this.f73743d.f73719f.E1();
        }
        if (this.f73743d.f73721h != null) {
            this.f73743d.f73721h.E1();
        }
        if (this.f73743d.f73720g != null) {
            this.f73743d.f73720g.E1();
        }
        if (this.f73743d.f73722i != null) {
            this.f73743d.f73722i.E1();
        }
        i iVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.w0.c(this.f73743d.f73714a);
        if (iVarC != null) {
            iVarC.E1();
        }
    }
}
