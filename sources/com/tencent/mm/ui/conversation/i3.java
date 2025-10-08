package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConversationListView f194860d;

    public i3(ConversationListView conversationListView) {
        this.f194860d = conversationListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194860d.setSelection(1);
    }
}
