package com.tencent.mm.plugin.finder.view;

import android.app.Activity;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Activity f125041d;

    /* renamed from: e */
    public final /* synthetic */ u0 f125042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Activity activity, u0 u0Var) {
        super(0);
        this.f125041d = activity;
        this.f125042e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this.f125041d);
        z3Var.f197543b = new s0(this.f125042e);
        return z3Var;
    }
}
