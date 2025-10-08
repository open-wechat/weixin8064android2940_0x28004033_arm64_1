package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public final class l9 {
    public l9(kotlin.jvm.internal.i iVar) {
    }

    public final void a(BaseConversationUI baseConversationUI, String str, boolean z16, boolean z17, di5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "startKefuChatting username: " + str + ", needAnim: " + z16 + ", post: " + z17, null);
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuServiceConversationUI", "startKefuChatting talker is empty", null);
            return;
        }
        mx0.y yVar = (mx0.y) bv4.n0.c(mx0.y.class);
        k9 k9Var = new k9(lVar, baseConversationUI, z16, z17);
        ((ox0.t1) yVar).getClass();
        mx0.h0 h0Var = new mx0.h0(0, str, null);
        h0Var.f307444d = true;
        nx0.g1.a(h0Var, k9Var);
    }
}
