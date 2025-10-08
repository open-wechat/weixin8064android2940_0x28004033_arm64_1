package com.tencent.mm.ui.bizchat;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;

/* loaded from: classes7.dex */
public class h implements cu0.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186372d;

    public h(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186372d = bizChatConversationFmUI;
    }

    @Override // cu0.f
    public void a(cu0.e eVar) {
        cu0.b bVar;
        if (eVar == null || (bVar = eVar.f206025b) == null) {
            return;
        }
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186372d;
        if (bizChatConversationFmUI.f186312m.equals(bVar.field_brandUserName)) {
            m2.j("MicroMsg.BizChatConversationFmUI", "bizChatExtension bizChatConv change", null);
            bizChatConversationFmUI.f186310h.u(eVar.f206024a);
            if (bizChatConversationFmUI.f186315p) {
                bizChatConversationFmUI.f186310h.q();
            }
        }
    }
}
