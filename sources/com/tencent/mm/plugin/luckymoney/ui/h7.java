package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;

/* loaded from: classes10.dex */
public final class h7 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.u4 f138345a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138346b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f138347c;

    public h7(com.tencent.mm.plugin.luckymoney.model.u4 u4Var, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, TextView textView) {
        this.f138345a = u4Var;
        this.f138346b = luckyMoneyNewDetailUI;
        this.f138347c = textView;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        if (z16) {
            com.tencent.mm.plugin.luckymoney.model.u4 u4Var = this.f138345a;
            if (u4Var != null) {
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                com.tencent.mm.plugin.luckymoney.model.u4 u4Var2 = this.f138345a;
                String str2 = u4Var2 != null ? u4Var2.f136932n : null;
                ((o53.a) u0Var).getClass();
                u4Var.f136925d = nt0.x1.c(str2);
            }
            com.tencent.mm.plugin.luckymoney.model.u4 u4Var3 = this.f138345a;
            if (u4Var3 != null) {
                u4Var3.f136935q = false;
            }
            ((rd5.t0) rd5.t0.f344539d).D(new g7(this.f138346b, this.f138345a, this.f138347c, str));
        }
    }
}
