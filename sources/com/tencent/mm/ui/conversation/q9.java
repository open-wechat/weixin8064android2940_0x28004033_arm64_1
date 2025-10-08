package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class q9 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f195152e;

    public q9(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f195151d = openImKefuServiceConversationFmUI;
        this.f195152e = r3Var;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f195151d.f194485m;
    }

    @Override // nt0.n9
    public void c() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f195152e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
