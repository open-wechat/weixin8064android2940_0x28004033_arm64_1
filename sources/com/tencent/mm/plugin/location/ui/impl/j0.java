package com.tencent.mm.plugin.location.ui.impl;

/* loaded from: classes13.dex */
public class j0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f136155d;

    public j0(o0 o0Var) {
        this.f136155d = o0Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return false;
        }
        if (d16 >= 4.0d) {
            o0 o0Var = this.f136155d;
            b13.a1 a1Var = o0Var.X;
            if (!a1Var.f10965i) {
                a1Var.f10970n = false;
                a1Var.d(true);
                o0Var.T.setSelected(false);
            }
        }
        return true;
    }
}
