package com.tencent.mm.plugin.location.ui.impl;

/* loaded from: classes13.dex */
public class h1 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f136149a;

    public h1(w1 w1Var) {
        this.f136149a = w1Var;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.LOCAION;
        w1 w1Var = this.f136149a;
        if (zBooleanValue) {
            w1Var.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            w1Var.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
