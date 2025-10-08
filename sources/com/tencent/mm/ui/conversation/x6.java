package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class x6 implements o15.b {

    /* renamed from: d */
    public final /* synthetic */ MainUI f195292d;

    public x6(MainUI mainUI) {
        this.f195292d = mainUI;
    }

    @Override // o15.b
    public void onFragmentVisibilityChanged(boolean z16) {
        if (this.f195292d.f194433o != null) {
            ConvExposeHelper.f194352d.getClass();
            ConvExposeHelper.f194362q.set(z16);
            ((rd5.t0) rd5.t0.f344539d).B(new p6(this, z16));
            ConversationListView conversationListView = this.f195292d.f194433o;
            if (conversationListView.f194370J) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "onFragmentVisibilityChanged visible: %b", Boolean.valueOf(z16));
                conversationListView.w();
            }
        }
    }
}
