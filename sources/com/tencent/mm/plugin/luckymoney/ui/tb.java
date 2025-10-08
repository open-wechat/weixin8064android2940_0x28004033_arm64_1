package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public final class tb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138834d;

    public tb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138834d = luckyMoneyNewPrepareUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        int i17 = LuckyMoneyNewPrepareUI.f137556z2;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138834d;
        if (itemId == i17) {
            luckyMoneyNewPrepareUI.J1 = 1;
            com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
            String str2 = luckyMoneyNewPrepareUI.f137603y1;
            ((hz.k) e7Var).getClass();
            su1.i.b(luckyMoneyNewPrepareUI, 4, str2);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            luckyMoneyNewPrepareUI.F1 = redEnvSendWithEmoticonClickStruct;
            redEnvSendWithEmoticonClickStruct.f57017d = 4L;
            redEnvSendWithEmoticonClickStruct.k();
            return;
        }
        if (itemId == LuckyMoneyNewPrepareUI.A2) {
            luckyMoneyNewPrepareUI.J1 = 2;
            LuckyMoneyNewPrepareUI.N6(luckyMoneyNewPrepareUI);
            return;
        }
        if (itemId == LuckyMoneyNewPrepareUI.B2) {
            luckyMoneyNewPrepareUI.I1 = 1;
            LuckyMoneyTextInputView luckyMoneyTextInputView = luckyMoneyNewPrepareUI.f137573m;
            if (luckyMoneyTextInputView != null) {
                luckyMoneyTextInputView.f138019f.setTag("");
                luckyMoneyTextInputView.f138020g.setVisibility(0);
                luckyMoneyTextInputView.f138021h.setVisibility(8);
            }
            luckyMoneyNewPrepareUI.E1 = null;
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct2 = new RedEnvSendWithEmoticonClickStruct();
            luckyMoneyNewPrepareUI.F1 = redEnvSendWithEmoticonClickStruct2;
            redEnvSendWithEmoticonClickStruct2.f57017d = 5L;
            redEnvSendWithEmoticonClickStruct2.k();
        }
    }
}
