package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes9.dex */
public class b implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatCustomTabActionBar f132799d;

    public b(ChatCustomTabActionBar chatCustomTabActionBar) {
        this.f132799d = chatCustomTabActionBar;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i iVar) {
        if (iVar.f219939e == 0) {
            if (iVar.f219940f == null) {
                return;
            }
            com.tencent.mm.plugin.game.model.i1 i1VarDa = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da();
            com.tencent.mm.plugin.game.model.e1 e1VarI = i1VarDa.i();
            if (e1VarI != null && e1VarI.field_showType == 1) {
                i1VarDa.e();
            }
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().J2(1);
            zc1.k0.b(new a(this, iVar, ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).fa(2)));
        }
        int i16 = ChatCustomTabActionBar.f132651g;
        this.f132799d.b(iVar, 1);
        af0.c.b("MicroMsg.ChatCustomTabActionBar", "gamelog.chat, chatRoomTab, click, switch tab to %s", iVar.f219937c);
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        int i16 = ChatCustomTabActionBar.f132651g;
        this.f132799d.b(iVar, 0);
    }
}
