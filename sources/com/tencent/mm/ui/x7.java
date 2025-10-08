package com.tencent.mm.ui;

import com.tencent.mm.ui.conversation.ConversationListView;
import com.tencent.mm.ui.conversation.MainUI;

/* loaded from: classes9.dex */
public class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LauncherUI f199161d;

    public x7(LauncherUI launcherUI) {
        this.f199161d = launcherUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMFragment mMFragmentH = this.f199161d.getHomeUI().f185171t.h(0);
        if (mMFragmentH instanceof MainUI) {
            ConversationListView conversationListView = ((MainUI) mMFragmentH).f194433o;
            int firstHeaderVisible = conversationListView.getFirstHeaderVisible() + 16;
            if (conversationListView.getFirstVisiblePosition() > firstHeaderVisible) {
                conversationListView.setSelection(firstHeaderVisible);
            }
            conversationListView.post(new com.tencent.mm.ui.conversation.c3(conversationListView));
        }
    }
}
