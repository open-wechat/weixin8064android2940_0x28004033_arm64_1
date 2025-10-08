package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;

/* loaded from: classes10.dex */
public class p3 implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.u4 f138657a;

    /* renamed from: b */
    public final /* synthetic */ TextView f138658b;

    /* renamed from: c */
    public final /* synthetic */ q3 f138659c;

    public p3(q3 q3Var, com.tencent.mm.plugin.luckymoney.model.u4 u4Var, TextView textView) {
        this.f138659c = q3Var;
        this.f138657a = u4Var;
        this.f138658b = textView;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            com.tencent.mm.plugin.luckymoney.model.u4 u4Var = this.f138657a;
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = this.f138657a.f136932n;
            ((o53.a) u0Var).getClass();
            u4Var.f136925d = nt0.x1.c(str2);
            this.f138657a.f136935q = false;
            ((rd5.t0) rd5.t0.f344539d).D(new o3(this, str));
        }
    }
}
