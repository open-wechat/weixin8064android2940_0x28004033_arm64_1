package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public class k1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138466d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        super(false);
        this.f138466d = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138466d;
        luckyMoneyDetailUI.f137358a2 = redEnvReplyWithEmoticonClickStruct;
        redEnvReplyWithEmoticonClickStruct.f57013d = 7L;
        redEnvReplyWithEmoticonClickStruct.k();
        int iV6 = luckyMoneyDetailUI.V6();
        luckyMoneyDetailUI.f137378j2 = iV6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "click mEmojiUseType\uff1a%s", Integer.valueOf(iV6));
        if (luckyMoneyDetailUI.f137378j2 != 1) {
            luckyMoneyDetailUI.Z6("");
        } else {
            luckyMoneyDetailUI.Z6((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, ""));
        }
    }
}
