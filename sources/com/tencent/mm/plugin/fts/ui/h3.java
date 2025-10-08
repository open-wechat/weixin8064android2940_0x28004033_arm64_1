package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h3 extends s2 {

    /* renamed from: s */
    public boolean f129768s;

    /* renamed from: t */
    public boolean f129769t;

    /* renamed from: u */
    public boolean f129770u;

    /* renamed from: v */
    public int f129771v;

    /* renamed from: w */
    public LinkedList f129772w;

    public h3(t0 t0Var, String str, int i16) {
        super(t0Var, str, i16);
        this.f129768s = false;
        this.f129769t = false;
        this.f129770u = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSWXPayServiceNotifyAdapter", "init adapter", null);
        ws2.c0 c0Var = new ws2.c0(t0Var.getContext(), this, i16);
        this.f129848q = c0Var;
        c0Var.f416935p = str;
    }

    @Override // com.tencent.mm.plugin.fts.ui.s2, is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSWXPayServiceNotifyAdapter", "on data ready", null);
        this.f129769t = true;
        if (z16) {
            int iJ = kVar.j(0);
            if (this.f129772w.size() > 0) {
                if (iJ > 5) {
                    this.f129771v = iJ;
                    p(6);
                    this.f129770u = true;
                } else {
                    this.f129770u = false;
                    p(iJ + 1);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSWXPayServiceNotifyAdapter", "add related", null);
            } else {
                p(iJ);
            }
        } else {
            p(0);
        }
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_wxpay_brand_search_related_function, false) || (this.f129769t && this.f129768s)) {
            c();
            notifyDataSetChanged();
            l(this.f129714g, true);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.s2, com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSWXPayServiceNotifyAdapter", "position: %s, has cgi result: %s, count: %s", Integer.valueOf(i16), Boolean.valueOf(this.f129768s), Integer.valueOf(this.f129714g));
        if (i16 != this.f129714g - 1 || !this.f129768s || this.f129772w.size() <= 0) {
            return super.d(i16);
        }
        ws2.c0 c0Var = (ws2.c0) this.f129848q;
        LinkedList linkedList = this.f129772w;
        boolean z16 = this.f129770u;
        c0Var.getClass();
        rs2.c2 c2Var = new rs2.c2(i16);
        c2Var.f283909g = -21;
        c2Var.f283911i = i16;
        c2Var.f283908f = 7;
        c2Var.f348993q = linkedList;
        c2Var.f348994r = z16;
        return c2Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.s2, com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSWXPayServiceNotifyAdapter", "do search", null);
        super.f();
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        js2.g item = getItem(i16);
        View viewC = item.i().c(h(), viewGroup, view);
        js2.e eVar = (js2.e) viewC.getTag();
        if (!item.f283905c) {
            item.a(h(), eVar, new Object[0]);
            n(h(), item);
            item.f283905c = true;
        }
        item.i().b(h(), eVar, item, new Object[0]);
        return viewC;
    }

    @Override // com.tencent.mm.plugin.fts.ui.s2, com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        return false;
    }
}
