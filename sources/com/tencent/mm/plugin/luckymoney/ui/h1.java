package com.tencent.mm.plugin.luckymoney.ui;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonDataStruct;
import dl.mt;

/* loaded from: classes10.dex */
public class h1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f138339a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138340b;

    public h1(LuckyMoneyDetailUI luckyMoneyDetailUI, String str) {
        this.f138340b = luckyMoneyDetailUI;
        this.f138339a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138340b;
        luckyMoneyDetailUI.hideVKB();
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        luckyMoneyDetailUI.f137358a2 = redEnvReplyWithEmoticonClickStruct;
        if (z16) {
            redEnvReplyWithEmoticonClickStruct.f57013d = 5L;
            RedEnvReplyWithEmoticonDataStruct redEnvReplyWithEmoticonDataStruct = new RedEnvReplyWithEmoticonDataStruct();
            luckyMoneyDetailUI.f137360b2 = redEnvReplyWithEmoticonDataStruct;
            int i17 = luckyMoneyDetailUI.f137362c2;
            redEnvReplyWithEmoticonDataStruct.f57014d = (i17 == 0 || i17 == 2) ? 2 : i17 == 1 ? 1 : 0;
            String str2 = this.f138339a;
            redEnvReplyWithEmoticonDataStruct.f57015e = redEnvReplyWithEmoticonDataStruct.b("emoticonMd5", str2, true);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                luckyMoneyDetailUI.f137360b2.f57016f = 1L;
            } else {
                luckyMoneyDetailUI.f137360b2.f57016f = 2L;
            }
            luckyMoneyDetailUI.f137360b2.k();
            String str3 = luckyMoneyDetailUI.F1;
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            objArr[1] = Boolean.valueOf(str == null);
            objArr[2] = str2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "doTransmitEmojiToFriend() toUser:%s customTex:%s emojiMd5:%s", objArr);
            if (TextUtils.isEmpty(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "doTransmitEmojiToFriend() failed!", null);
            } else {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = str3;
                mtVar.f213612b = str2;
                mtVar.f213613c = nt0.b2.A(str3);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
                if (!TextUtils.isEmpty(str)) {
                    SendMsgEvent sendMsgEvent2 = new SendMsgEvent();
                    mt mtVar2 = sendMsgEvent2.f52094g;
                    mtVar2.f213611a = str3;
                    mtVar2.f213612b = str;
                    mtVar2.f213613c = nt0.b2.A(str3);
                    mtVar2.f213614d = 0;
                    sendMsgEvent2.e();
                }
            }
            luckyMoneyDetailUI.R6(3, str2);
            tw4.h7.d(null, luckyMoneyDetailUI.getContext().getResources().getString(R.string.fw6), luckyMoneyDetailUI.getContext(), 0, null);
            com.tencent.mm.sdk.platformtools.x3.i(new g1(this), 500L);
        } else {
            redEnvReplyWithEmoticonClickStruct.f57013d = 6L;
        }
        luckyMoneyDetailUI.f137358a2.k();
    }
}
