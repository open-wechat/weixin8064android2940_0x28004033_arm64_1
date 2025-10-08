package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes9.dex */
public class l3 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ConversationListView f194941d;

    public l3(ConversationListView conversationListView) {
        this.f194941d = conversationListView;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        ConversationListView conversationListView = this.f194941d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "onItemLongClick isCanClose: %b", Boolean.valueOf(conversationListView.U));
        AdapterView.OnItemLongClickListener onItemLongClickListener = conversationListView.W;
        if (onItemLongClickListener == null || conversationListView.U) {
            return false;
        }
        return onItemLongClickListener.onItemLongClick(adapterView, view, i16, j16);
    }
}
