package com.tencent.mm.ui.brandservice;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.conversation.o2;
import com.tencent.mm.ui.q9;
import java.util.HashMap;
import lq1.v;
import nt0.n8;
import r53.i3;
import rd5.t0;
import rg0.j1;
import rn0.k0;
import rn0.q0;

/* loaded from: classes7.dex */
public class l extends o2 {

    /* renamed from: J */
    public final HashMap f186436J;
    public final String K;

    public l(Context context, String str, q9 q9Var) {
        super(context, q9Var);
        this.K = str;
        this.f186436J = new HashMap();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s(((q3) n8.b().s()).s(1, null, this.K, -1));
        q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void x(final p3 p3Var, boolean z16, final int i16, final boolean z17, final View view) {
        if (p3Var == null) {
            return;
        }
        ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.ui.brandservice.l$$a
            @Override // java.lang.Runnable
            public final void run() {
                View view2 = view;
                if (view2 == null) {
                    return;
                }
                int i17 = z17 ? 8 : 32;
                p3 p3Var2 = p3Var;
                int i18 = p3Var2.g1() > 0 ? 1 : 0;
                HashMap map = new HashMap();
                map.put("raw_user_name", p3Var2.l1());
                map.put("element_type", "biz_bar_page");
                map.put("element", 6);
                map.put("if_red_dot", Integer.valueOf(i18));
                map.put("pos", Integer.valueOf(i16));
                kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
                aVar.pe(view2, "brand_service_session_view");
                aVar.Xd(view2, map);
                aVar.xd(view2, i17, 12, false);
            }
        });
        m mVar = (m) this.f186436J.get(p3Var.l1());
        if (mVar == null) {
            mVar = new m();
            this.f186436J.put(p3Var.l1(), mVar);
        }
        if (mVar.f186442p > 0) {
            return;
        }
        mVar.f398993g = z16;
        mVar.f398997n = mVar.f398997n || p3Var.g1() > 0;
        int i17 = i16 + 1;
        mVar.f398996m = i17;
        if (z17) {
            mVar.f186442p = i17;
        }
        mVar.f398995i = (int) (System.currentTimeMillis() / 1000);
        if (p3Var.V0() == mVar.f186441o) {
            return;
        }
        mVar.f186441o = p3Var.V0();
        i8 i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(p3Var.l1());
        if (i8VarB6 == null || !i8VarB6.w2()) {
            return;
        }
        k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) n0.c(ui1.l.class))).ga(i8VarB6.getMsgId(), i8VarB6.j());
        if (x8.L0(k0VarGa.f347349i) || x8.K0(((q0) k0VarGa.f347349i.get(0)).f347509e)) {
            return;
        }
        try {
            Uri uri = Uri.parse(((q0) k0VarGa.f347349i.get(0)).f347509e);
            mVar.f398991e = x8.U(uri.getQueryParameter("mid"), 0L);
            mVar.f398992f = x8.O(uri.getQueryParameter("idx"), 0);
        } catch (UnsupportedOperationException e16) {
            m2.s("MicroMsg.ConversationAdapter", "exposeLog exp %s", e16.getMessage());
        } catch (Exception e17) {
            m2.s("MicroMsg.ConversationAdapter", "exposeLog exp %s", e17.getMessage());
        }
    }
}
