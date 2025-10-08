package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;

/* loaded from: classes10.dex */
public final class o8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        super(false);
        this.f138628d = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        i13.j.f266223a.a(8);
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138628d;
        luckyMoneyNewDetailUI.f137480a2 = redEnvReplyWithEmoticonClickStruct;
        int id6 = v16.getId();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (id6 == R.id.j76) {
            RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct2 = luckyMoneyNewDetailUI.f137480a2;
            if (redEnvReplyWithEmoticonClickStruct2 != null) {
                redEnvReplyWithEmoticonClickStruct2.f57013d = 1L;
            }
            if (redEnvReplyWithEmoticonClickStruct2 != null) {
                redEnvReplyWithEmoticonClickStruct2.k();
            }
        }
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = luckyMoneyNewDetailUI.Z1;
        if (com.tencent.mm.sdk.platformtools.x8.C0(luckyMoneyEmojiSwitch != null ? Integer.valueOf(luckyMoneyEmojiSwitch.f136492g) : null, 0) && com.tencent.mm.sdk.platformtools.x8.C0(v16.getTag(), "nodelete")) {
            LuckyMoneyNewDetailUI.Q6(luckyMoneyNewDetailUI);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyNewDetailUI.getContext(), 1, false);
        i1Var.f198461i = new m8(luckyMoneyNewDetailUI, v16);
        i1Var.f198469q = new n8(luckyMoneyNewDetailUI);
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct3 = luckyMoneyNewDetailUI.f137480a2;
        if (redEnvReplyWithEmoticonClickStruct3 != null) {
            redEnvReplyWithEmoticonClickStruct3.f57013d = 2L;
        }
        if (redEnvReplyWithEmoticonClickStruct3 != null) {
            redEnvReplyWithEmoticonClickStruct3.k();
        }
        i1Var.u();
    }
}
