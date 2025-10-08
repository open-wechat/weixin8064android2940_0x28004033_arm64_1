package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class wg implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138990d;

    public wg(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138990d = luckyMoneyNewYearSendUIV2;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138990d;
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "click startPlay", null);
            LuckyMoneyNewYearSendUIV2.M6(luckyMoneyNewYearSendUIV2, true);
            return;
        }
        if (menuItem.getItemId() != 2) {
            if (menuItem.getItemId() == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "click stopPlay", null);
                int i17 = LuckyMoneyNewYearSendUIV2.E2;
                luckyMoneyNewYearSendUIV2.f7(true);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "delete voice", null);
        int i18 = LuckyMoneyNewYearSendUIV2.E2;
        luckyMoneyNewYearSendUIV2.f7(true);
        luckyMoneyNewYearSendUIV2.f137760s2 = 1;
        luckyMoneyNewYearSendUIV2.f137739k2 = 1;
        luckyMoneyNewYearSendUIV2.h7();
        luckyMoneyNewYearSendUIV2.Y6(15);
    }
}
