package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConversationListView f194706d;

    public c3(ConversationListView conversationListView) {
        this.f194706d = conversationListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194706d.smoothScrollToPositionFromTop(0, 0, 300);
    }
}
