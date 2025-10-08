package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class hl implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ int f138364a;

    /* renamed from: b */
    public final /* synthetic */ String f138365b;

    /* renamed from: c */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138366c;

    public hl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, int i16, String str) {
        this.f138366c = luckyMoneyPickEnvelopeUI;
        this.f138364a = i16;
        this.f138365b = str;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[setRightTextOptionMenu] OpenLiteApp fail", null);
        ((rd5.t0) rd5.t0.f344539d).B(new gl(this));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(this.f138366c.f137877x + 1);
        Integer numValueOf2 = Integer.valueOf(this.f138366c.f137876w + 1);
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138366c;
        g0Var.c(18892, 26, numValueOf, numValueOf2, luckyMoneyPickEnvelopeUI.L, luckyMoneyPickEnvelopeUI.S6(), this.f138366c.K, Integer.valueOf(r1.f137865o.getItemCount() - 1), Integer.valueOf(this.f138366c.R6()), Integer.valueOf(this.f138364a), this.f138365b);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[setRightTextOptionMenu] OpenLiteApp success", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138366c;
        g0Var.c(18892, 25, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137877x + 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w + 1), luckyMoneyPickEnvelopeUI.L, luckyMoneyPickEnvelopeUI.S6(), luckyMoneyPickEnvelopeUI.K, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137865o.getItemCount() - 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.R6()), Integer.valueOf(this.f138364a), this.f138365b);
    }
}
