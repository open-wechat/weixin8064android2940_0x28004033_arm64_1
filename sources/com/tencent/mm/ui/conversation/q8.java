package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class q8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f195150d;

    public q8(NewBizConversationUI newBizConversationUI) {
        this.f195150d = newBizConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var;
        NewBizConversationUI newBizConversationUI = this.f195150d;
        if (newBizConversationUI.activityHasDestroyed() || newBizConversationUI.isFinishing() || (t8Var = newBizConversationUI.f194454g) == null || newBizConversationUI.f194453f == null || t8Var.getCount() <= 0) {
            return;
        }
        newBizConversationUI.f194453f.setSelection(0);
    }
}
