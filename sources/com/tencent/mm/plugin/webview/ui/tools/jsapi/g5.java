package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class g5 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f175020a;

    public g5(y0 y0Var) {
        this.f175020a = y0Var;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        y0 y0Var = this.f175020a;
        if (zBooleanValue) {
            y0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onBusinessPermissionGranted!", null);
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).cb(yt4.g0.R);
            y0Var.F5();
            return;
        }
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onBusinessPermissionDenied", null);
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).cb(yt4.g0.R);
        y0Var.j5(y0Var.f175433e, "geo_location:fail_business_permission", null);
    }
}
