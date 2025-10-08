package com.tencent.mm.ui.conversation;

import android.content.res.Resources;

/* loaded from: classes9.dex */
public class u implements tw4.y8 {

    /* renamed from: a */
    public final /* synthetic */ BaseConversationUI f195232a;

    public u(BaseConversationUI baseConversationUI) {
        this.f195232a = baseConversationUI;
    }

    @Override // tw4.y8
    public void a() throws Resources.NotFoundException {
        BaseConversationUI baseConversationUI = this.f195232a;
        BaseConversationUI.access$500(baseConversationUI);
        if (baseConversationUI.mNeedChattingAnim) {
            baseConversationUI.chattingView.setOndispatchDraw(new t(this));
            baseConversationUI.mNeedChattingAnim = false;
        } else {
            BaseConversationUI.access$800(baseConversationUI);
            BaseConversationUI.access$900(baseConversationUI);
        }
        baseConversationUI.chattingFragmentView.f186090d = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "klem CHATTING ONLAYOUT ", null);
    }
}
