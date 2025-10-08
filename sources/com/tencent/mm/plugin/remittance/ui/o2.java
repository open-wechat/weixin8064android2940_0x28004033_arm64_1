package com.tencent.mm.plugin.remittance.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public final class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f3 f148544d;

    /* renamed from: e */
    public final /* synthetic */ l2 f148545e;

    public o2(f3 f3Var, l2 l2Var) {
        this.f148544d = f3Var;
        this.f148545e = l2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2 l2Var = this.f148545e;
        LinearLayout linearLayout = l2Var.f148483g;
        f3 f3Var = this.f148544d;
        f3Var.M(linearLayout, is4.a.b(f3Var.f148394d, 8) + l2Var.f148489p.getWidth());
    }
}
