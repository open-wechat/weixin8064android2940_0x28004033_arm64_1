package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class dg implements kq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138189a;

    public dg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138189a = luckyMoneyNewYearSendUI;
    }

    @Override // kq.a
    public void a(long j16, boolean z16, String str) {
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138189a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onResult() mTimeEnter:%s  timeEnter:%s  success:%s  md5:%s", Long.valueOf(luckyMoneyNewYearSendUI.f137704q1), Long.valueOf(j16), Boolean.valueOf(z16), str);
        if (com.tencent.mm.sdk.platformtools.x8.B0(luckyMoneyNewYearSendUI.f137704q1, j16)) {
            if (z16) {
                luckyMoneyNewYearSendUI.R6(str);
            } else {
                if (luckyMoneyNewYearSendUI.f137716w1 == 0) {
                    if (((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).ga(luckyMoneyNewYearSendUI.f137704q1)) {
                        luckyMoneyNewYearSendUI.f137716w1++;
                        luckyMoneyNewYearSendUI.P6(3);
                        return;
                    }
                }
                luckyMoneyNewYearSendUI.P6(5);
            }
            luckyMoneyNewYearSendUI.T6(true);
            kq.e.f293510a.b(luckyMoneyNewYearSendUI.f137704q1, luckyMoneyNewYearSendUI.f137719x1);
        }
    }
}
