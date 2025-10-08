package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public final class r2 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final /* synthetic */ v2 f86380d;

    public r2(v2 v2Var) {
        this.f86380d = v2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public final void onDestroy() {
        v2 v2Var = this.f86380d;
        com.tencent.mm.sdk.platformtools.m2.j(v2Var.f86433o, "onDestroy", null);
        nt0.k2.d().e(v2Var.f86434p);
    }
}
