package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.EnterpriseConversationUI;

/* loaded from: classes7.dex */
public class n4 implements bu0.p {

    /* renamed from: a */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f194997a;

    public n4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f194997a = enterpriseConversationFmUI;
    }

    @Override // bu0.p
    public void a(bu0.o oVar) {
        if (oVar == null || com.tencent.mm.sdk.platformtools.x8.K0(oVar.f17905a)) {
            return;
        }
        String str = oVar.f17905a;
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f194997a;
        if (str.equals(enterpriseConversationFmUI.f194412n)) {
            int i16 = enterpriseConversationFmUI.f194413o;
            enterpriseConversationFmUI.f194413o = com.tencent.mm.ui.z3.a(enterpriseConversationFmUI.getContext(), enterpriseConversationFmUI.f194412n);
            if (enterpriseConversationFmUI.f194413o != i16) {
                enterpriseConversationFmUI.P();
            }
        }
    }
}
