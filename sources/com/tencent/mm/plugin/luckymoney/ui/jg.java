package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;

/* loaded from: classes10.dex */
public class jg implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138438d;

    public jg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138438d = luckyMoneyNewYearSendUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138438d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            int i17 = LuckyMoneyNewYearSendUI.f137692z1;
            luckyMoneyNewYearSendUI.S6();
            return;
        }
        luckyMoneyNewYearSendUI.f137716w1 = 0;
        com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
        String str = luckyMoneyNewYearSendUI.D;
        ((hz.k) e7Var).getClass();
        su1.i.b(luckyMoneyNewYearSendUI, 3, str);
        luckyMoneyNewYearSendUI.Z = 1;
        luckyMoneyNewYearSendUI.W = new HBReportNewStruct();
        HBReportNewStruct hBReportNewStruct = luckyMoneyNewYearSendUI.W;
        hBReportNewStruct.f55579d = 9L;
        hBReportNewStruct.k();
    }
}
