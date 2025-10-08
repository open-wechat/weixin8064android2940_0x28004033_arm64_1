package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;

/* loaded from: classes7.dex */
public class j0 implements com.tencent.mm.ui.q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI f194875a;

    public j0(ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI) {
        this.f194875a = convBoxServiceConversationFmUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI = this.f194875a;
        convBoxServiceConversationFmUI.setShowView(convBoxServiceConversationFmUI.adapter.getCount());
    }
}
