package com.tencent.mm.ui.bizchat;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import com.tencent.mm.ui.z3;

/* loaded from: classes7.dex */
public class k implements bu0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186375a;

    public k(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186375a = bizChatConversationFmUI;
    }

    @Override // bu0.p
    public void a(bu0.o oVar) {
        int i16 = BizChatConversationUI.BizChatConversationFmUI.f186305y;
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186375a;
        String strO = bizChatConversationFmUI.O();
        if (oVar == null || x8.K0(oVar.f17905a) || !oVar.f17905a.equals(strO)) {
            return;
        }
        int i17 = bizChatConversationFmUI.f186317r;
        bizChatConversationFmUI.f186317r = z3.a(bizChatConversationFmUI.getContext(), strO);
        if (bizChatConversationFmUI.f186317r != i17) {
            bizChatConversationFmUI.S();
        }
    }
}
