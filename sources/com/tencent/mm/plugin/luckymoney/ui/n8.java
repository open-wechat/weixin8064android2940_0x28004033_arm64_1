package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public final class n8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138597d;

    public n8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138597d = luckyMoneyNewDetailUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138597d;
        if (itemId == 1) {
            com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
            String str = luckyMoneyNewDetailUI.F1;
            ((hz.k) e7Var).getClass();
            su1.i.b(luckyMoneyNewDetailUI, 5, str);
            luckyMoneyNewDetailUI.f137480a2 = new RedEnvReplyWithEmoticonClickStruct();
            RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = luckyMoneyNewDetailUI.f137480a2;
            if (redEnvReplyWithEmoticonClickStruct != null) {
                redEnvReplyWithEmoticonClickStruct.f57013d = 4L;
            }
            if (redEnvReplyWithEmoticonClickStruct != null) {
                redEnvReplyWithEmoticonClickStruct.k();
            }
            luckyMoneyNewDetailUI.f137484c2 = 1;
            return;
        }
        if (itemId == 2) {
            LuckyMoneyNewDetailUI.Q6(luckyMoneyNewDetailUI);
            return;
        }
        if (itemId != 3) {
            return;
        }
        luckyMoneyNewDetailUI.T1 = null;
        luckyMoneyNewDetailUI.f137480a2 = new RedEnvReplyWithEmoticonClickStruct();
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct2 = luckyMoneyNewDetailUI.f137480a2;
        if (redEnvReplyWithEmoticonClickStruct2 != null) {
            redEnvReplyWithEmoticonClickStruct2.f57013d = 8L;
        }
        if (redEnvReplyWithEmoticonClickStruct2 != null) {
            redEnvReplyWithEmoticonClickStruct2.k();
        }
        LuckyMoneyNewDetailUI.S6(luckyMoneyNewDetailUI, 1, null, 2, null);
    }
}
