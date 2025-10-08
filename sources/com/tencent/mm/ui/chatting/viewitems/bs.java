package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class bs extends com.tencent.mm.ui.chatting.q5 {
    public bs(cs csVar, nx4.c cVar) {
        super(cVar);
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        boolean zF = nt0.n8.b().F();
        nx4.c cVar2 = this.f190062d;
        if (zF) {
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar2.f315255c.a(hx4.e2.class))).l0().j(gtVar.c(), gtVar.f180291a);
        } else {
            tw4.u7.k(cVar2.g(), cVar2.f315264l.getContentView());
        }
    }
}
