package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.EnterpriseConversationUI;

/* loaded from: classes7.dex */
public class t4 implements com.tencent.mm.ui.q9 {

    /* renamed from: a */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f195222a;

    public t4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f195222a = enterpriseConversationFmUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f195222a;
        if (enterpriseConversationFmUI.f194410i.getCount() <= 0) {
            enterpriseConversationFmUI.f194408g.setVisibility(0);
            enterpriseConversationFmUI.f194409h.setVisibility(8);
        } else {
            enterpriseConversationFmUI.f194408g.setVisibility(8);
            enterpriseConversationFmUI.f194409h.setVisibility(0);
        }
    }
}
