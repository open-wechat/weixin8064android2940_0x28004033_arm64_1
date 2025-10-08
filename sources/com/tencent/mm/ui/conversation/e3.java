package com.tencent.mm.ui.conversation;

import android.view.View;

/* loaded from: classes9.dex */
public class e3 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ ConversationListView f194755d;

    public e3(ConversationListView conversationListView) {
        this.f194755d = conversationListView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "ActionBarView layout changed, call setupActionBarView()", null);
        int i36 = ConversationListView.f194369x0;
        this.f194755d.w();
    }
}
