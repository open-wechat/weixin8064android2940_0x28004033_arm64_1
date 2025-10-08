package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;

/* loaded from: classes10.dex */
public class zg implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f139103d;

    public zg(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f139103d = luckyMoneyNewYearSendUIV2;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f139103d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            int i17 = LuckyMoneyNewYearSendUIV2.E2;
            luckyMoneyNewYearSendUIV2.d7();
            return;
        }
        luckyMoneyNewYearSendUIV2.B2 = 0;
        com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
        AppCompatActivity context = luckyMoneyNewYearSendUIV2.getContext();
        String str = luckyMoneyNewYearSendUIV2.f137775x1;
        ((hz.k) e7Var).getClass();
        su1.i.b(context, 3, str);
        luckyMoneyNewYearSendUIV2.V1 = 1;
        luckyMoneyNewYearSendUIV2.S1 = new HBReportNewStruct();
        HBReportNewStruct hBReportNewStruct = luckyMoneyNewYearSendUIV2.S1;
        hBReportNewStruct.f55579d = 9L;
        hBReportNewStruct.k();
    }
}
