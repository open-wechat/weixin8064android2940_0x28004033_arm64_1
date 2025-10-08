package com.tencent.mm.plugin.location.ui.impl;

/* loaded from: classes13.dex */
public class f0 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f136139a;

    public f0(o0 o0Var) {
        this.f136139a = o0Var;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.LOCAION;
        o0 o0Var = this.f136139a;
        if (zBooleanValue) {
            o0Var.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            o0Var.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
