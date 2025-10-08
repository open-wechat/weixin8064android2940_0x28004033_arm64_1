package com.tencent.mm.ui.bizchat;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;

/* loaded from: classes6.dex */
public class p implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o55.r f186380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186381e;

    public p(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI, o55.r rVar) {
        this.f186381e = bizChatConversationFmUI;
        this.f186380d = rVar;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        o55.r rVar = this.f186380d;
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186381e;
        rVar.g(view, i16, j16, bizChatConversationFmUI, bizChatConversationFmUI.f186311i, bizChatConversationFmUI.f186318s, bizChatConversationFmUI.f186319t);
        return true;
    }
}
