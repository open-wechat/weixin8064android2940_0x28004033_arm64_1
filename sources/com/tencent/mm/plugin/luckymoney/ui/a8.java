package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public final class a8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        super(false);
        this.f138037d = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138037d;
        luckyMoneyNewDetailUI.f137480a2 = redEnvReplyWithEmoticonClickStruct;
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct2 = luckyMoneyNewDetailUI.f137480a2;
        if (redEnvReplyWithEmoticonClickStruct2 != null) {
            redEnvReplyWithEmoticonClickStruct2.f57013d = 7L;
        }
        if (redEnvReplyWithEmoticonClickStruct2 != null) {
            redEnvReplyWithEmoticonClickStruct2.k();
        }
        luckyMoneyNewDetailUI.f137500j2 = luckyMoneyNewDetailUI.X6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "click mEmojiUseType\uff1a%s", Integer.valueOf(luckyMoneyNewDetailUI.f137500j2));
        int i16 = luckyMoneyNewDetailUI.f137500j2;
        if (i16 == 1) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
            String str = objM instanceof String ? (String) objM : null;
            luckyMoneyNewDetailUI.c7(str != null ? str : "");
        } else if (i16 != 2) {
            LuckyMoneyNewDetailUI.d7(luckyMoneyNewDetailUI, null, 1, null);
        } else {
            LuckyMoneyNewDetailUI.d7(luckyMoneyNewDetailUI, null, 1, null);
        }
    }
}
