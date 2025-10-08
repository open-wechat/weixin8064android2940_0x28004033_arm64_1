package com.tencent.mm.ui.bizchat;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;

/* loaded from: classes7.dex */
public class i implements cu0.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186373a;

    public i(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186373a = bizChatConversationFmUI;
    }

    @Override // cu0.l
    public void a(cu0.k kVar) {
        cu0.h hVar;
        if (kVar == null || (hVar = kVar.f206054c) == null) {
            return;
        }
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186373a;
        if (bizChatConversationFmUI.f186312m.equals(hVar.field_brandUserName)) {
            m2.j("MicroMsg.BizChatConversationFmUI", "bizChatExtension bizChat change", null);
            bizChatConversationFmUI.f186310h.u(kVar.f206053b);
            if (bizChatConversationFmUI.f186315p) {
                bizChatConversationFmUI.f186310h.q();
            }
        }
    }
}
