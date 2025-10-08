package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.chatting.ChatFooterCustom;

@ym.c(exportInterface = hx4.i0.class)
/* loaded from: classes7.dex */
public class k8 extends a implements hx4.i0 {

    /* renamed from: e */
    public boolean f187650e = false;

    /* renamed from: f */
    public long[] f187651f = null;

    /* renamed from: g */
    public com.tencent.mm.ui.chatting.c4 f187652g = null;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        com.tencent.mm.ui.chatting.c4 c4Var = this.f187652g;
        if (c4Var != null) {
            nx4.c cVar = c4Var.f186878a;
            hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
            com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
            ((tg) ((hx4.l1) iVar.a(hx4.l1.class))).k0();
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
            kVar.T = true;
            kVar.f186784s1 = null;
            kVar.f186786u1 = null;
            kVar.f186788w1 = null;
            kVar.f186792y1 = null;
            kVar.A1 = null;
            kVar.U.clear();
            ChatFooter chatFooter = ((n8) ((hx4.k0) iVar.a(hx4.k0.class))).f187816e;
            if (chatFooter != null) {
                chatFooter.setVisibility(8);
            }
            ChatFooterCustom chatFooterCustom = ((n8) ((hx4.k0) iVar.a(hx4.k0.class))).f187818g;
            if (chatFooterCustom != null) {
                chatFooterCustom.setVisibility(8);
            }
            ((l7) ((hx4.e0) iVar.a(hx4.e0.class))).i0();
            cVar.w();
            ((vk) ((hx4.e2) iVar.a(hx4.e2.class))).v0();
            cVar.T(2, true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f187650e = this.f186947d.f315264l.getBooleanExtra("expose_edit_mode", false).booleanValue();
        this.f187651f = this.f186947d.f315264l.getArguments().getLongArray("expose_selected_ids");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (this.f187650e && this.f187652g == null) {
            this.f187652g = new com.tencent.mm.ui.chatting.c4(this.f186947d, this.f187651f);
        }
    }
}
