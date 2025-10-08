package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class lb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifyConversationUI f194950d;

    public lb(ServiceNotifyConversationUI serviceNotifyConversationUI) {
        this.f194950d = serviceNotifyConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        pb pbVar;
        ServiceNotifyConversationUI serviceNotifyConversationUI = this.f194950d;
        if (serviceNotifyConversationUI.activityHasDestroyed() || serviceNotifyConversationUI.isFinishing() || (pbVar = serviceNotifyConversationUI.f194496g) == null || serviceNotifyConversationUI.f194495f == null || pbVar.getCount() <= 0) {
            return;
        }
        serviceNotifyConversationUI.f194495f.setSelection(0);
    }
}
