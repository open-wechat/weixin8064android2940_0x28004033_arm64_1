package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;

/* loaded from: classes9.dex */
public class z extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f195342d;

    public z(BaseConversationUI baseConversationUI) {
        this.f195342d = baseConversationUI;
    }

    @Override // nx4.m
    public void a() throws Resources.NotFoundException {
        BaseConversationUI baseConversationUI = this.f195342d;
        if (!baseConversationUI.mChattingClosed) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseConversationUI", "start chatting but last chatting does't be close!", null);
            baseConversationUI.closeChatting(false);
        }
        if (baseConversationUI.isFinishing() || baseConversationUI.isPaused() || !baseConversationUI.mChattingClosed) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseConversationUI", "[startChattingRunnable] pass! isPause:%s mChattingClosed:%s", Boolean.valueOf(baseConversationUI.isPaused()), Boolean.valueOf(baseConversationUI.mChattingClosed));
            return;
        }
        baseConversationUI.mChattingClosed = false;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(baseConversationUI.chattingView == null ? false : baseConversationUI.chattingView.isShown());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "ashutest::startChatting, ishow:%b", objArr);
        Intent intentPutExtra = new Intent().putExtra("Chat_User", baseConversationUI.pendingUser);
        intentPutExtra.putExtra("key_chat_unread", baseConversationUI.unreadSum);
        Bundle bundle = baseConversationUI.pendingBundle;
        if (bundle != null) {
            intentPutExtra.putExtras(bundle);
        }
        intentPutExtra.putExtra("img_gallery_enter_from_chatting_ui", true);
        BaseConversationUI.access$100(baseConversationUI, intentPutExtra, false);
        baseConversationUI.chattingFragmentView.setOnChattingLayoutChangedListener(baseConversationUI.onChattingLayoutChangedListener);
        baseConversationUI.chattingView.setTranslationX((baseConversationUI.getWindow().getDecorView().getWidth() == 0 ? baseConversationUI.getResources().getDisplayMetrics().widthPixels : baseConversationUI.getWindow().getDecorView().getWidth()) - 0.1f);
        baseConversationUI.chattingView.setVisibility(0);
        baseConversationUI.pauseMainFragment();
        if (baseConversationUI.chattingFragmet.isSupportNavigationSwipeBack()) {
            y45.p2.d(baseConversationUI);
        }
        baseConversationUI.chattingFragmet.getIdentityString();
        baseConversationUI.chattinguiResumeTime = com.tencent.mm.sdk.platformtools.x8.i1();
    }

    public String toString() {
        return super.toString() + "|startChattingRunnable";
    }
}
