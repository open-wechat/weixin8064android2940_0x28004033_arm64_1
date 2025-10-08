package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes9.dex */
public class a3 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ConversationListView f194515d;

    public a3(ConversationListView conversationListView) {
        this.f194515d = conversationListView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ConversationListView conversationListView = this.f194515d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "onItemClick isCanClose: %b", Boolean.valueOf(conversationListView.U));
        AdapterView.OnItemClickListener onItemClickListener = conversationListView.f194381p0;
        if (onItemClickListener == null || conversationListView.U) {
            return;
        }
        onItemClickListener.onItemClick(adapterView, view, i16, j16);
    }
}
