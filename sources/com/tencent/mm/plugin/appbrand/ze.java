package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class ze extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f86945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f86946e;

    public ze(String str, k6 k6Var) {
        this.f86945d = str;
        this.f86946e = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SinglePageModeLogic", "onDestroy appid:%s", this.f86945d);
        x0.e(this.f86945d, this);
        k6 k6Var = this.f86946e;
        String str = k6Var.f70470m;
        int i16 = k6Var.i0().f258278s;
        String str2 = k6Var.i0().f258280u;
        ((rd5.t0) rd5.t0.f344539d).h(new af(str, i16, str2), "SinglePageMode#cleanData");
    }
}
