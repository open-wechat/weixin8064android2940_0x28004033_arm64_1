package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class j3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f194878d;

    /* renamed from: e */
    public final /* synthetic */ ConversationListView f194879e;

    public j3(ConversationListView conversationListView, int i16) {
        this.f194879e = conversationListView;
        this.f194878d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        ConversationListView conversationListView = this.f194879e;
        if (!conversationListView.f194374g || (rVar = conversationListView.f194377m) == null) {
            return;
        }
        ((com.tencent.mm.plugin.taskbar.ui.z) rVar).a(this.f194878d);
    }
}
