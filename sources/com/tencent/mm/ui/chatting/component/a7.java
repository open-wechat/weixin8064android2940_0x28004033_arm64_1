package com.tencent.mm.ui.chatting.component;

@ym.c
/* loaded from: classes4.dex */
public final class a7 extends a implements ym.e {

    /* renamed from: e */
    public final String f186975e = "MicroMsg.ChattingVoipComponent";

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        String strV = this.f186947d.v();
        com.tencent.mm.sdk.platformtools.m2.j(this.f186975e, "onChattingExitAnimEnd, talker:".concat(strV), null);
        if (strV.length() == 0) {
            return;
        }
        ah0.v.J(null, new z6(this, strV));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f186975e, "onChattingPause, talker:".concat(this.f186947d.v()), null);
    }
}
