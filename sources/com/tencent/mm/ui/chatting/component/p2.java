package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class p2 extends a implements ym.e {

    /* renamed from: e */
    public final String f187916e = "MicroMsg.ChattingBlockNotifyComponent";

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f187916e, "[onChattingEnterAnimEnd] setInterruptTouch false", null);
        ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).H1 = false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f187916e, "[onChattingResume]", null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f187916e, "[onChattingEnterAnimStart] setInterruptTouch true", null);
        ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).H1 = true;
    }
}
