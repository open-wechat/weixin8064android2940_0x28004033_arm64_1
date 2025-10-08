package com.tencent.mm.ui.bizchat;

import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import com.tencent.mm.ui.q9;
import nt0.x1;
import p53.u0;

/* loaded from: classes7.dex */
public class r implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186383a;

    public r(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186383a = bizChatConversationFmUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        u0 u0Var = (u0) n0.c(u0.class);
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186383a;
        String str = bizChatConversationFmUI.f186312m;
        ((o53.a) u0Var).getClass();
        bizChatConversationFmUI.setMMTitle(x1.c(str));
        if (bizChatConversationFmUI.f186310h.getCount() <= 0) {
            bizChatConversationFmUI.f186306d.setVisibility(0);
            bizChatConversationFmUI.f186308f.setVisibility(8);
            return;
        }
        bizChatConversationFmUI.f186306d.setVisibility(8);
        ListView listView = bizChatConversationFmUI.f186308f;
        if (listView != null) {
            listView.setVisibility(0);
        }
    }
}
