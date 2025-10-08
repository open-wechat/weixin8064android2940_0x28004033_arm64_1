package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f80520d;

    public y2(x2 x2Var) {
        this.f80520d = x2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = new Object[2];
        x2 x2Var = this.f80520d;
        objArr[0] = x2Var.f80462r;
        objArr[1] = Boolean.valueOf(x2Var.f80451h != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "DATA_TRANSFER_STATE_OVER_THRESHOLD with appId:%s, callback!=null:%b", objArr);
        if (this.f80520d.f80451h != null) {
            ((j1) this.f80520d.f80451h).r(3);
        }
    }
}
