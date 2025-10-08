package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes6.dex */
public final class t1 implements tw4.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84993a;

    public t1(AppBrandDebugUI appBrandDebugUI) {
        this.f84993a = appBrandDebugUI;
    }

    @Override // tw4.a1
    public final boolean onFinish(CharSequence charSequence) {
        String strValueOf = String.valueOf(charSequence != null ? wk5.n0.q0(charSequence) : null);
        if (strValueOf.length() == 0) {
            return false;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275967k = 1001;
        if (wk5.i0.l(strValueOf, "@app", false)) {
            w0Var.f275950a = strValueOf;
        } else {
            w0Var.f275952b = strValueOf;
        }
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f84993a, w0Var);
        return true;
    }
}
