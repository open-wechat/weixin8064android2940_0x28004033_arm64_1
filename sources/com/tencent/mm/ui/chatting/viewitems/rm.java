package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public class rm extends com.tencent.mm.ui.chatting.q5 {
    public rm(nx4.c cVar, int i16, com.tencent.mm.storage.i8 i8Var) {
        super(cVar);
        if (i16 == 1) {
            b(new gt(i8Var, cVar.B(), com.tencent.mm.ui.chatting.adapter.p.f186801a, cVar.r(), false));
        }
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        b((gt) view.getTag());
    }

    public final void b(gt gtVar) {
        if (nt0.n8.b().F()) {
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(gtVar.f180291a.V0(), 1);
            int iDe = ((l44.a0) bv4.n0.c(l44.a0.class)).De();
            nx4.c cVar = this.f190062d;
            if (iDe != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiClickListener", "exit in teen mode", null);
                ((l44.a0) bv4.n0.c(l44.a0.class)).b8(cVar.g());
                return;
            }
            EmojiInfo emojiInfoM = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).M(gtVar.f180291a);
            if (emojiInfoM == null || emojiInfoM.k()) {
                return;
            }
            String strI0 = gtVar.f180291a.I0();
            if (strI0 == null) {
                strI0 = "";
            }
            hu1.d dVar = new hu1.d(strI0, emojiInfoM);
            String strV0 = gtVar.f180291a.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            dVar.f383007h = strV0;
            dVar.f383008i = gtVar.f180291a.P0();
            String strJ = gtVar.f180291a.j();
            dVar.f383009j = strJ != null ? strJ : "";
            dVar.f383010k = cVar.v();
            dVar.f383171b = true;
            dVar.f383170a = 9;
            hu1.r.f265228a.a(cVar.g(), dVar);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11592, 0);
        }
    }
}
