package com.tencent.mm.ui.conversation;

import android.content.Intent;
import com.tencent.mm.ui.conversation.BaseConversationUI;

/* loaded from: classes9.dex */
public class r implements nx4.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f195161d;

    public r(BaseConversationUI baseConversationUI) {
        this.f195161d = baseConversationUI;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        System.currentTimeMillis();
        BaseConversationUI baseConversationUI = this.f195161d;
        if (baseConversationUI.chattingView == null) {
            BaseConversationUI.BaseConversationFmUI baseConversationFmUI = baseConversationUI.conversationFm;
            BaseConversationUI.access$100(baseConversationUI, new Intent().putExtra("Chat_User", (baseConversationFmUI == null || com.tencent.mm.sdk.platformtools.x8.K0(baseConversationFmUI.getF194479d())) ? nt0.w1.s() : baseConversationUI.conversationFm.getF194479d()), true);
            baseConversationUI.chattingView.setVisibility(8);
            baseConversationUI.resumeMainFragment();
        }
        System.currentTimeMillis();
        return false;
    }
}
