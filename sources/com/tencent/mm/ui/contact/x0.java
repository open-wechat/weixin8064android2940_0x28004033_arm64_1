package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class x0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f194291d;

    public x0(ChatroomContactUI chatroomContactUI) {
        this.f194291d = chatroomContactUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 1) {
            return;
        }
        String str = this.f194291d.f193418q;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactUI", "userName=%s get Contact is null", str);
            return;
        }
        if (!com.tencent.mm.storage.d3.h4(str)) {
            d3VarN.s3();
            nt0.b2.e0(d3VarN, true);
            if (!com.tencent.mm.storage.d3.E4(str)) {
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(str, d3VarN);
                return;
            } else {
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).k(str);
                ((com.tencent.mm.storage.f2) nt0.n8.b().m()).x0(str);
                return;
            }
        }
        d3VarN.s3();
        r53.p3 p3Var = (r53.p3) bv4.n0.c(r53.p3.class);
        String strH1 = d3VarN.h1();
        ((lo.h) p3Var).getClass();
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.u(strH1, 2));
        ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(str, d3VarN);
    }
}
