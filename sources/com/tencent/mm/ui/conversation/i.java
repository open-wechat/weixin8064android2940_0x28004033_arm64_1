package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;

/* loaded from: classes7.dex */
public class i implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194855d;

    public i(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194855d = appBrandServiceConversationFmUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI = this.f194855d;
        appBrandServiceConversationFmUI.conversation = (com.tencent.mm.storage.p3) appBrandServiceConversationFmUI.adapter.getItem(i16);
        appBrandServiceConversationFmUI.talker = appBrandServiceConversationFmUI.conversation.l1();
        com.tencent.mm.ui.tools.m5 m5Var = appBrandServiceConversationFmUI.contextMenuHelper;
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI2 = this.f194855d;
        m5Var.b(view, i16, j16, appBrandServiceConversationFmUI2, appBrandServiceConversationFmUI2);
        return true;
    }
}
