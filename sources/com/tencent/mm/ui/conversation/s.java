package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f195192d;

    public s(BaseConversationUI baseConversationUI) {
        this.f195192d = baseConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        rg0.j1.e().o();
        com.tencent.mm.sdk.platformtools.x3.m(0);
        BaseConversationUI baseConversationUI = this.f195192d;
        baseConversationUI.onSwipe(1.0f);
        if (baseConversationUI.chattingView != null && baseConversationUI.chattingFragmet != null) {
            baseConversationUI.chattingView.d();
        }
        baseConversationUI.chattingUIProxy.onEnterEnd();
        baseConversationUI.L6();
    }

    public String toString() {
        return super.toString() + "|chattingView_onAnimationEnd";
    }
}
