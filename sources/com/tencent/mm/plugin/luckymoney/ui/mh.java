package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class mh implements kq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138577a;

    public mh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138577a = luckyMoneyNewYearSendUIV2;
    }

    @Override // kq.a
    public void a(long j16, boolean z16, String str) {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138577a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onResult() mTimeEnter:%s  timeEnter:%s  success:%s  md5:%s", Long.valueOf(luckyMoneyNewYearSendUIV2.f137728b2), Long.valueOf(j16), Boolean.valueOf(z16), str);
        if (com.tencent.mm.sdk.platformtools.x8.B0(luckyMoneyNewYearSendUIV2.f137728b2, j16)) {
            if (z16) {
                luckyMoneyNewYearSendUIV2.c7(str);
            } else {
                if (luckyMoneyNewYearSendUIV2.B2 == 0) {
                    if (((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).ga(luckyMoneyNewYearSendUIV2.f137728b2)) {
                        luckyMoneyNewYearSendUIV2.B2++;
                        luckyMoneyNewYearSendUIV2.U6(2);
                        return;
                    }
                }
                luckyMoneyNewYearSendUIV2.U6(4);
            }
            luckyMoneyNewYearSendUIV2.g7(true);
            kq.e.f293510a.b(luckyMoneyNewYearSendUIV2.f137728b2, luckyMoneyNewYearSendUIV2.C2);
        }
    }
}
