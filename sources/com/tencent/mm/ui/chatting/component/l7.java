package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

@ym.c(exportInterface = hx4.e0.class)
/* loaded from: classes7.dex */
public class l7 extends a implements hx4.e0 {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        i0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        j0();
    }

    public void i0() {
        if (this.f186947d.o() != null) {
            this.f186947d.o().setOnDragListener(null);
        }
        ChatFooter chatFooter = ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e;
        if (chatFooter != null) {
            chatFooter.setOnDragListener(null);
            chatFooter.setEditTextOnDragListener(null);
        }
    }

    public void j0() {
        boolean z16 = ((tg) ((hx4.l1) this.f186947d.f315255c.a(hx4.l1.class))).f188143f;
        ((hx4.l1) this.f186947d.f315255c.a(hx4.l1.class)).getClass();
        if (z16) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new k7(this));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
    }
}
