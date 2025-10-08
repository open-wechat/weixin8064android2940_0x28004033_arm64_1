package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public class p1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        super(false);
        this.f138655d = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        i13.j.f266223a.a(8);
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138655d;
        luckyMoneyDetailUI.f137358a2 = redEnvReplyWithEmoticonClickStruct;
        int id6 = view.getId();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (id6 == R.id.j76) {
            RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct2 = luckyMoneyDetailUI.f137358a2;
            redEnvReplyWithEmoticonClickStruct2.f57013d = 1L;
            redEnvReplyWithEmoticonClickStruct2.k();
        }
        if ((luckyMoneyDetailUI.Z1.f136492g == 0) && com.tencent.mm.sdk.platformtools.x8.C0(view.getTag(), "nodelete")) {
            LuckyMoneyDetailUI.M6(luckyMoneyDetailUI);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyDetailUI.getContext(), 1, false);
        i1Var.f198461i = new n1(this, view);
        i1Var.f198469q = new o1(this);
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct3 = luckyMoneyDetailUI.f137358a2;
        redEnvReplyWithEmoticonClickStruct3.f57013d = 2L;
        redEnvReplyWithEmoticonClickStruct3.k();
        i1Var.u();
    }
}
