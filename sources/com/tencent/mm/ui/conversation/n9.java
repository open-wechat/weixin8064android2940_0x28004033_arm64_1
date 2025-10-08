package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class n9 implements hx4.t {

    /* renamed from: a */
    public boolean f195005a;

    /* renamed from: b */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment f195006b;

    public n9(OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment) {
        this.f195006b = openImKefuChattingUIFragment;
    }

    @Override // hx4.t
    public void a(boolean z16) {
        if (this.f195005a) {
            return;
        }
        OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment = this.f195006b;
        qw4.i0 i0Var = openImKefuChattingUIFragment.N;
        kotlin.jvm.internal.o.d(i0Var);
        tw4.d5 d5Var = i0Var.f340740g;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        qw4.i0 i0Var2 = openImKefuChattingUIFragment.N;
        kotlin.jvm.internal.o.d(i0Var2);
        rg0.j1.e().j(new qw4.g0(i0Var2));
        this.f195005a = true;
    }
}
