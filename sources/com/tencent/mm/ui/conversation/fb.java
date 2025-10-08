package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes9.dex */
public class fb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f194798d;

    public fb(gb gbVar) {
        this.f194798d = gbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        gb gbVar = this.f194798d;
        LauncherUI launcherUI = (LauncherUI) gbVar.f194819d;
        if (launcherUI == null || launcherUI.V6().f185352e == 0) {
            ConversationListView conversationListView = gbVar.f194821f;
            int firstHeaderVisible = conversationListView.getFirstHeaderVisible() + 16;
            if (conversationListView.getFirstVisiblePosition() > firstHeaderVisible) {
                conversationListView.setSelection(firstHeaderVisible);
            }
            conversationListView.post(new c3(conversationListView));
        }
    }
}
