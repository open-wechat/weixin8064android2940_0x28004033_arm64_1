package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class s8 implements com.tencent.mm.ui.q9 {

    /* renamed from: a */
    public final /* synthetic */ NewBizConversationUI f195202a;

    public s8(NewBizConversationUI newBizConversationUI) {
        this.f195202a = newBizConversationUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        NewBizConversationUI newBizConversationUI = this.f195202a;
        if (newBizConversationUI.f194454g.getCount() <= 0) {
            newBizConversationUI.f194452e.setVisibility(0);
            newBizConversationUI.f194453f.setVisibility(8);
        } else {
            newBizConversationUI.f194452e.setVisibility(8);
            newBizConversationUI.f194453f.setVisibility(0);
        }
    }
}
