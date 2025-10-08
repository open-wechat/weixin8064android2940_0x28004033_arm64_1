package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.km0;

/* loaded from: classes7.dex */
public class c5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e5 f187160d;

    public c5(e5 e5Var) {
        this.f187160d = e5Var;
    }

    public final void a(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            this.f187160d.f186947d.p().post(new y4(this));
        }
    }

    public final void b(DoFavoriteEvent doFavoriteEvent) throws UnsupportedEncodingException {
        rn0.q qVarU;
        String strEncode;
        e5 e5Var = this.f187160d;
        List<com.tencent.mm.storage.i8> listK0 = e5Var.k0();
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            if (!com.tencent.mm.ui.chatting.q9.a((com.tencent.mm.storage.i8) it.next())) {
                tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.c96), "", e5Var.f186947d.g().getString(R.string.l_e), null);
                return;
            }
        }
        long jG = ho.c.g();
        com.tencent.mm.ui.chatting.a3 a3Var = com.tencent.mm.ui.chatting.a3.f186729a;
        if (a3Var.a(listK0, jG)) {
            tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.f47165cf1, com.tencent.mm.sdk.platformtools.x8.e0(jG)), "", e5Var.f186947d.g().getString(R.string.l_e), null);
            return;
        }
        long jI = ho.c.i();
        if (a3Var.b(listK0, jI)) {
            tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.f47166cf2, com.tencent.mm.sdk.platformtools.x8.e0(jI)), "", e5Var.f186947d.g().getString(R.string.l_e), null);
            return;
        }
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212566j = e5Var.f186947d.f315264l;
        d4Var.f212569m = 41;
        d4Var.f212572p = new t4(this);
        doFavoriteEvent.e();
        dl.e4 e4Var = doFavoriteEvent.f51438h;
        int i16 = e4Var.f212683a == 0 ? 1 : 2;
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        for (com.tencent.mm.storage.i8 i8Var : listK0) {
            if (i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 5 && !com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347439j)) {
                int i17 = i8Var.w2() ? 1 : 2;
                try {
                    strEncode = URLEncoder.encode(qVarU.f347439j, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingMoreBtnBarHelper", e16, "", new Object[0]);
                    strEncode = "";
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13378, strEncode, Long.valueOf(jI1), Integer.valueOf(i17), 2, Integer.valueOf(i16));
            }
        }
        ix4.f0.f274998a.b(listK0, "fav", e5Var.f186947d.v());
        if (e4Var.f212683a == 0) {
            dl.d4 d4Var2 = doFavoriteEvent.f51437g;
            if (14 != d4Var2.f212559c) {
                return;
            }
            km0 km0Var = d4Var2.f212558b;
            if (km0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingMoreBtnBarHelper", "want to report record fav, but type count is null", null);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11142, Integer.valueOf(km0Var.f403240d), Integer.valueOf(d4Var2.f212558b.f403241e), Integer.valueOf(d4Var2.f212558b.f403242f), Integer.valueOf(d4Var2.f212558b.f403243g), Integer.valueOf(d4Var2.f212558b.f403244h), Integer.valueOf(d4Var2.f212558b.f403245i), Integer.valueOf(d4Var2.f212558b.f403246m), Integer.valueOf(d4Var2.f212558b.f403247n), Integer.valueOf(d4Var2.f212558b.f403248o), Integer.valueOf(d4Var2.f212558b.f403249p), Integer.valueOf(d4Var2.f212558b.f403250q), Integer.valueOf(d4Var2.f212558b.f403251r), Integer.valueOf(d4Var2.f212558b.f403252s), Integer.valueOf(d4Var2.f212558b.f403253t), Integer.valueOf(d4Var2.f212558b.f403254u));
            int size = ((LinkedList) listK0).size();
            km0 km0Var2 = d4Var2.f212558b;
            ah0.v.J(null, new wy4.l(3L, size, km0Var2.f403240d + km0Var2.f403241e + km0Var2.f403242f + km0Var2.f403243g + km0Var2.f403244h + km0Var2.f403245i + km0Var2.f403246m + km0Var2.f403247n + km0Var2.f403248o + km0Var2.f403249p + km0Var2.f403250q + km0Var2.f403251r + km0Var2.f403252s + km0Var2.f403253t + km0Var2.f403254u, ((a1) ((hx4.m) e5Var.f186947d.f315255c.a(hx4.m.class))).A, ((a1) ((hx4.m) e5Var.f186947d.f315255c.a(hx4.m.class))).B, 1L));
            if (com.tencent.mm.storage.d3.G3(e5Var.f186947d.v())) {
                e5Var.getClass();
                StringBuilder sb6 = new StringBuilder();
                StringBuilder sb7 = new StringBuilder();
                StringBuilder sb8 = new StringBuilder();
                for (com.tencent.mm.storage.i8 i8Var2 : listK0) {
                    rn0.q qVarU2 = rn0.q.u(i8Var2.j());
                    int i18 = qVarU2 == null ? 0 : qVarU2.f347435i;
                    sb6.append(i8Var2.P0());
                    sb7.append(i8Var2.getType());
                    sb8.append(i18);
                    sb6.append("|");
                    sb7.append("|");
                    sb8.append("|");
                }
                int iK = e5Var.f186947d.k();
                HashMap map = new HashMap();
                map.put("msgid", sb6.toString());
                map.put("msgtype", sb7.toString());
                map.put("submsgtype", sb8.toString());
                map.put("chat_name", e5Var.f186947d.v());
                map.put("enter_sessionid", e5Var.f186947d.f315269q);
                map.put("enter_type", Integer.valueOf(bw.f0.a(iK)));
                map.put("view_id", "yuanbao_msg_collect");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0221 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0284  */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.tencent.mm.modelimage.m] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r18v3 */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r27) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.c5.onClick(android.view.View):void");
    }
}
