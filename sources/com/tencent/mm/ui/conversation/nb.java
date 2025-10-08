package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class nb implements com.tencent.mm.ui.q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifyConversationUI f195016a;

    public nb(ServiceNotifyConversationUI serviceNotifyConversationUI) {
        this.f195016a = serviceNotifyConversationUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        ServiceNotifyConversationUI serviceNotifyConversationUI = this.f195016a;
        if (serviceNotifyConversationUI.f194496g.getCount() <= 0) {
            serviceNotifyConversationUI.f194494e.setVisibility(0);
            serviceNotifyConversationUI.f194495f.setVisibility(8);
        } else {
            serviceNotifyConversationUI.f194494e.setVisibility(8);
            serviceNotifyConversationUI.f194495f.setVisibility(0);
        }
    }
}
