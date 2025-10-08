package com.tencent.mm.plugin.remittance.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public final class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f148633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f148634e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l2 f148635f;

    public s2(f3 f3Var, l2 l2Var, l2 l2Var2) {
        this.f148633d = f3Var;
        this.f148634e = l2Var;
        this.f148635f = l2Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout = this.f148634e.f148483g;
        f3 f3Var = this.f148633d;
        f3Var.M(linearLayout, is4.a.b(f3Var.f148394d, 8) + this.f148635f.f148489p.getWidth());
    }
}
