package com.tencent.mm.ui.chatting;

import android.view.MenuItem;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class t4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f190174d;

    /* renamed from: e */
    public final /* synthetic */ p4 f190175e;

    public t4(p4 p4Var, String str) {
        this.f190175e = p4Var;
        this.f190174d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        p4 p4Var = this.f190175e;
        if (itemId != 0) {
            if (itemId != 1) {
                if (itemId != 2) {
                    return;
                }
                d4.s(p4Var.f189835a);
                return;
            } else {
                ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Pa(p4Var.f189835a.f188446j.g(), p4Var.f189835a.E());
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(22385, 2, Long.valueOf(System.currentTimeMillis()));
                g0Var.c(28838, 0, 1, 0, 0, 4);
                return;
            }
        }
        d4 d4Var = p4Var.f189835a;
        String str = this.f190174d;
        d4.r(d4Var, str);
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.c(18890, 5, 0, str, "", "");
        g0Var2.c(28838, 0, 1, 0, 0, 2);
        d4.K(4, 0, p4Var.f189835a.f188448l);
        boolean zFa = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).fa();
        d4.q(p4Var.f189835a, "view_clk", zFa);
        if (zFa) {
            g0Var2.y(182, 218);
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(56);
    }
}
