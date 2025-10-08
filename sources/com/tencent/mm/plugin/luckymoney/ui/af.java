package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class af implements qf4.p {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.y5 f138043a;

    /* renamed from: b */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138044b;

    public af(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, com.tencent.mm.plugin.luckymoney.model.y5 y5Var) {
        this.f138044b = luckyMoneyNewYearReceiveUIV2;
        this.f138043a = y5Var;
    }

    @Override // qf4.p
    public boolean run(int i16, int i17, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "showDisclaimerDialog resultCode=" + i16 + ";errCode=" + i17 + ";errMsg=" + str + ";hadAgree = " + z16, null);
        if (i16 == 1) {
            this.f138044b.finish();
        } else {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var = this.f138043a;
            if (i16 == 2) {
                LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138044b;
                int i18 = y5Var.f137004h;
                int i19 = y5Var.f137005i;
                String str2 = y5Var.f137006m;
                String str3 = y5Var.f137007n;
                String str4 = y5Var.P;
                int i26 = LuckyMoneyNewYearReceiveUIV2.S1;
                luckyMoneyNewYearReceiveUIV2.P6(i18, i19, str2, str3, str4);
            } else if (i16 == 0 && z16) {
                LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV22 = this.f138044b;
                int i27 = y5Var.f137004h;
                int i28 = y5Var.f137005i;
                String str5 = y5Var.f137006m;
                String str6 = y5Var.f137007n;
                String str7 = y5Var.P;
                int i29 = LuckyMoneyNewYearReceiveUIV2.S1;
                luckyMoneyNewYearReceiveUIV22.P6(i27, i28, str5, str6, str7);
            }
        }
        return true;
    }
}
