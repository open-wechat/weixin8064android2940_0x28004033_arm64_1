package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g2 f188097d;

    public t1(g2 g2Var) {
        this.f188097d = g2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g2 g2Var = this.f188097d;
        if (g2Var.f186947d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "[getChatroomMemberDetail] mChattingContext is null!", null);
            return;
        }
        com.tencent.mm.storage.e2 e2VarG0 = ((com.tencent.mm.storage.f2) nt0.n8.b().m()).G0(g2Var.f186947d.v());
        if (e2VarG0 == null || !e2VarG0.V0()) {
            return;
        }
        String strV = g2Var.f186947d.v();
        com.tencent.mm.roomsdk.model.factory.a aVarF = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(g2Var.f186947d.v()).f(g2Var.f186947d.v(), e2VarG0.K0());
        aVarF.f181769b = new s1(this, strV);
        aVarF.b();
    }
}
