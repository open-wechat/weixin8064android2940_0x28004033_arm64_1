package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes10.dex */
public class a0 implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ PickPoi f136077a;

    public a0(PickPoi pickPoi) {
        this.f136077a = pickPoi;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        addr.toString();
        PickPoi pickPoi = this.f136077a;
        d0 d0Var = pickPoi.f136036h;
        if (d0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PickPoi", "error, empty poi!", null);
            return;
        }
        if (!d0Var.a(addr) || pickPoi.f136038m == null) {
            return;
        }
        u1 u1Var = pickPoi.f136040o;
        if (u1Var != null) {
            d0 d0Var2 = pickPoi.f136036h;
            w1 w1Var = ((q1) u1Var).f136213a;
            w1Var.f136248n.setOnCurPoiGet(null);
            if (d0Var2 != null) {
                Addr addr2 = d0Var2.f136113j;
                d0 d0Var3 = w1Var.C1;
                d0Var3.a(addr2);
                c0 c0Var = w1Var.f136257s;
                if (c0Var != null) {
                    String str = d0Var3.f136109f;
                    String str2 = d0Var3.f136110g;
                    c0Var.f136100r = str;
                    c0Var.f136101s = str2;
                    c0 c0Var2 = w1Var.f136259t;
                    c0Var2.f136100r = str;
                    c0Var2.f136101s = str2;
                }
            }
        }
        pickPoi.f136038m.notifyDataSetChanged();
    }
}
