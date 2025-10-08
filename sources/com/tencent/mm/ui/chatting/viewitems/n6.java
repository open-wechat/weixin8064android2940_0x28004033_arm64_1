package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public abstract class n6 {
    public static void a(com.tencent.mm.storage.i8 i8Var, a0 a0Var, nx4.c cVar, k6 k6Var, boolean z16) {
        String str;
        String str2;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (pz4.x0.c(qVarU)) {
            WxaInfo wxaInfoE = pz4.x0.e(qVarU);
            com.tencent.mm.pluginsdk.ui.chat.o8 o8Var = new com.tencent.mm.pluginsdk.ui.chat.o8();
            o8Var.f180160a = wxaInfoE;
            o8Var.f180161b = cVar.v();
            o8Var.f180162c = pz4.x0.b(i8Var);
            com.tencent.mm.ui.chatting.l5.n(cVar, k6Var.f191627f, o8Var);
            k6Var.f191627f.setVisibility(0);
            k6Var.f191628g.setText(cVar.g().getString(R.string.epp, wxaInfoE.f67121e));
            k6Var.f191629h.setImageResource(R.raw.app_brand_source_view_icon);
            return;
        }
        if (qVarU == null || (str = qVarU.f347415d) == null || str.isEmpty()) {
            k6Var.f191627f.setVisibility(8);
            return;
        }
        String str3 = qVarU.f347415d;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        int i16 = qVarU.F;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str3, i16);
        String str4 = (mVarH == null || (str2 = mVarH.field_appName) == null || str2.trim().isEmpty()) ? qVarU.G : mVarH.field_appName;
        if (!com.tencent.mm.ui.chatting.l5.t(str4)) {
            k6Var.f191627f.setVisibility(8);
            return;
        }
        k6Var.f191627f.setVisibility(0);
        k6Var.f191628g.setText(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarH, str4));
        com.tencent.mm.ui.chatting.l5.q(cVar, k6Var.f191629h, str3);
        if (mVarH == null || !mVarH.k()) {
            com.tencent.mm.ui.chatting.l5.o(cVar, k6Var.f191628g, str3);
        } else {
            com.tencent.mm.ui.chatting.l5.m(cVar, k6Var.f191628g, i8Var, qVarU, mVarH.field_packageName, i8Var.P0());
        }
    }

    public static void b(com.tencent.mm.storage.i8 i8Var, nx4.c cVar) {
        if (nt0.n8.b().F()) {
            if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppEmojClickListener", "exit in teen mode", null);
                ((l44.a0) bv4.n0.c(l44.a0.class)).b8(cVar.g());
                return;
            }
            String strV = com.tencent.mm.storage.d3.E4(i8Var.V0()) ? cVar.v() : null;
            uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
            Activity activityG = cVar.g();
            ((cu1.h) aVarAa).getClass();
            if (activityG != null) {
                com.tencent.mm.storage.c4 c4Var = new com.tencent.mm.storage.c4(i8Var.j());
                rn0.q qVarU = rn0.q.u(i8Var.j());
                if (qVarU == null) {
                    qVarU = new rn0.q();
                    qVarU.f347463p = c4Var.f183300d;
                }
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                EmojiInfo emojiInfoX1 = com.tencent.mm.storage.r4.f().c().X1(qVarU.f347463p);
                if (emojiInfoX1 == null || !emojiInfoX1.H0()) {
                    cu1.h.G(i8Var.getMsgId(), qVarU);
                } else if (i8Var.J0() == 1) {
                    cu1.h.Y(activityG, qVarU.f347463p, qVarU.f347415d, qVarU.G, i8Var.P0(), i8Var.V0(), i8Var.j(), strV);
                } else {
                    cu1.h.Y(activityG, emojiInfoX1.getMd5(), qVarU.f347415d, qVarU.G, i8Var.P0(), i8Var.V0(), i8Var.j(), strV);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiMgrImpl", "context or msg is null", null);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11592, 0);
        }
    }
}
