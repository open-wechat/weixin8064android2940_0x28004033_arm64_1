package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public class o1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ p1 f138617d;

    public o1(p1 p1Var) {
        this.f138617d = p1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        p1 p1Var = this.f138617d;
        if (itemId == 1) {
            com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
            LuckyMoneyDetailUI luckyMoneyDetailUI = p1Var.f138655d;
            String str = luckyMoneyDetailUI.F1;
            ((hz.k) e7Var).getClass();
            su1.i.b(luckyMoneyDetailUI, 5, str);
            p1Var.f138655d.f137358a2 = new RedEnvReplyWithEmoticonClickStruct();
            RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = p1Var.f138655d.f137358a2;
            redEnvReplyWithEmoticonClickStruct.f57013d = 4L;
            redEnvReplyWithEmoticonClickStruct.k();
            p1Var.f138655d.f137362c2 = 1;
            return;
        }
        if (itemId == 2) {
            LuckyMoneyDetailUI.M6(p1Var.f138655d);
            return;
        }
        if (itemId != 3) {
            return;
        }
        LuckyMoneyDetailUI luckyMoneyDetailUI2 = p1Var.f138655d;
        luckyMoneyDetailUI2.T1 = null;
        luckyMoneyDetailUI2.f137358a2 = new RedEnvReplyWithEmoticonClickStruct();
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct2 = p1Var.f138655d.f137358a2;
        redEnvReplyWithEmoticonClickStruct2.f57013d = 8L;
        redEnvReplyWithEmoticonClickStruct2.k();
        p1Var.f138655d.Q6(1);
    }
}
