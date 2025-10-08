package com.tencent.mm.plugin.luckymoney.ui;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonDataStruct;
import dl.mt;

/* loaded from: classes10.dex */
public final class b9 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138104a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f138105b;

    public b9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, String str) {
        this.f138104a = luckyMoneyNewDetailUI;
        this.f138105b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138104a;
        luckyMoneyNewDetailUI.hideVKB();
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        luckyMoneyNewDetailUI.f137480a2 = redEnvReplyWithEmoticonClickStruct;
        if (z16) {
            redEnvReplyWithEmoticonClickStruct.f57013d = 5L;
            RedEnvReplyWithEmoticonDataStruct redEnvReplyWithEmoticonDataStruct = new RedEnvReplyWithEmoticonDataStruct();
            luckyMoneyNewDetailUI.f137482b2 = redEnvReplyWithEmoticonDataStruct;
            int i17 = luckyMoneyNewDetailUI.f137484c2;
            redEnvReplyWithEmoticonDataStruct.f57014d = (i17 == 0 || i17 == 2) ? 2 : i17 == 1 ? 1 : 0;
            String str2 = this.f138105b;
            redEnvReplyWithEmoticonDataStruct.f57015e = redEnvReplyWithEmoticonDataStruct.b("emoticonMd5", str2, true);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                RedEnvReplyWithEmoticonDataStruct redEnvReplyWithEmoticonDataStruct2 = luckyMoneyNewDetailUI.f137482b2;
                if (redEnvReplyWithEmoticonDataStruct2 != null) {
                    redEnvReplyWithEmoticonDataStruct2.f57016f = 1L;
                }
            } else {
                RedEnvReplyWithEmoticonDataStruct redEnvReplyWithEmoticonDataStruct3 = luckyMoneyNewDetailUI.f137482b2;
                if (redEnvReplyWithEmoticonDataStruct3 != null) {
                    redEnvReplyWithEmoticonDataStruct3.f57016f = 2L;
                }
            }
            RedEnvReplyWithEmoticonDataStruct redEnvReplyWithEmoticonDataStruct4 = luckyMoneyNewDetailUI.f137482b2;
            if (redEnvReplyWithEmoticonDataStruct4 != null) {
                redEnvReplyWithEmoticonDataStruct4.k();
            }
            String str3 = luckyMoneyNewDetailUI.F1;
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            objArr[1] = Boolean.valueOf(str == null);
            objArr[2] = str2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "doTransmitEmojiToFriend() toUser:%s customTex:%s emojiMd5:%s", objArr);
            if (TextUtils.isEmpty(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI", "doTransmitEmojiToFriend() failed!", null);
            } else {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                if (mtVar != null) {
                    mtVar.f213611a = str3;
                }
                if (mtVar != null) {
                    mtVar.f213612b = str2;
                }
                if (mtVar != null) {
                    mtVar.f213613c = nt0.b2.A(str3);
                }
                if (mtVar != null) {
                    mtVar.f213614d = 0;
                }
                sendMsgEvent.e();
                if (!TextUtils.isEmpty(str)) {
                    SendMsgEvent sendMsgEvent2 = new SendMsgEvent();
                    mt mtVar2 = sendMsgEvent2.f52094g;
                    if (mtVar2 != null) {
                        mtVar2.f213611a = str3;
                    }
                    if (mtVar2 != null) {
                        mtVar2.f213612b = str;
                    }
                    if (mtVar2 != null) {
                        mtVar2.f213613c = nt0.b2.A(str3);
                    }
                    if (mtVar2 != null) {
                        mtVar2.f213614d = 0;
                    }
                    sendMsgEvent2.e();
                }
            }
            luckyMoneyNewDetailUI.R6(3, str2);
            tw4.h7.d(null, luckyMoneyNewDetailUI.getContext().getResources().getString(R.string.fw6), luckyMoneyNewDetailUI.getContext(), 0, null);
            com.tencent.mm.sdk.platformtools.x3.i(new a9(luckyMoneyNewDetailUI), 500L);
        } else {
            redEnvReplyWithEmoticonClickStruct.f57013d = 6L;
        }
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct2 = luckyMoneyNewDetailUI.f137480a2;
        if (redEnvReplyWithEmoticonClickStruct2 != null) {
            redEnvReplyWithEmoticonClickStruct2.k();
        }
    }
}
