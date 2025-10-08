package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public class hh implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138357a;

    public hh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138357a = luckyMoneyNewYearSendUIV2;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.l
    public void a() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138357a;
        int i16 = luckyMoneyNewYearSendUIV2.f137760s2;
        if ((i16 == 1 || i16 == 0) && luckyMoneyNewYearSendUIV2.f137730d2) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            fh fhVar = new fh(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(fhVar, 350L, false);
        }
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV22 = this.f138357a;
        if (luckyMoneyNewYearSendUIV22.H1) {
            AppCompatActivity context = luckyMoneyNewYearSendUIV22.getContext();
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV23 = this.f138357a;
            com.tencent.mm.plugin.luckymoney.model.z4.E(context, luckyMoneyNewYearSendUIV23.H, luckyMoneyNewYearSendUIV23.E1);
            com.tencent.mm.plugin.luckymoney.model.r4.j(this.f138357a.E, 0);
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV24 = this.f138357a;
            if (luckyMoneyNewYearSendUIV24.f137730d2) {
                com.tencent.mm.plugin.luckymoney.model.r4.j(luckyMoneyNewYearSendUIV24.f137726J, 0);
            } else {
                com.tencent.mm.plugin.luckymoney.model.r4.j(luckyMoneyNewYearSendUIV24.I, 0);
            }
            this.f138357a.H1 = false;
        } else {
            com.tencent.mm.plugin.luckymoney.model.r4.j(luckyMoneyNewYearSendUIV22.E, 0);
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV25 = this.f138357a;
            if (luckyMoneyNewYearSendUIV25.f137730d2) {
                luckyMoneyNewYearSendUIV25.f137726J.setVisibility(0);
            } else {
                luckyMoneyNewYearSendUIV25.I.setVisibility(0);
            }
            AppCompatActivity context2 = this.f138357a.getContext();
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV26 = this.f138357a;
            com.tencent.mm.plugin.luckymoney.model.z4.E(context2, luckyMoneyNewYearSendUIV26.H, luckyMoneyNewYearSendUIV26.E1);
            this.f138357a.E.invalidate();
        }
        this.f138357a.g7(true);
        this.f138357a.G.setFocusable(true);
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        gh ghVar = new gh(this);
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        t0Var2.z(ghVar, 300L, false);
        this.f138357a.G.setContentDescription("" + (this.f138357a.G1 / 100.0d));
    }
}
