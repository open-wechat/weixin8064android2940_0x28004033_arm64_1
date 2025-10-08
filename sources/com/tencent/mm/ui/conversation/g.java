package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;

/* loaded from: classes7.dex */
public class g implements com.tencent.mm.ui.q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194799a;

    public g(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194799a = appBrandServiceConversationFmUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI = this.f194799a;
        appBrandServiceConversationFmUI.setShowView(appBrandServiceConversationFmUI.adapter.getCount());
    }
}
