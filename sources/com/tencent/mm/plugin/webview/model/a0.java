package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.bm0;
import wq4.lm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class a0 {
    public static boolean a(DoFavoriteEvent doFavoriteEvent, z zVar) {
        if (doFavoriteEvent == null || zVar == null || !(!x8.K0(zVar.f173149a))) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or wrapper is invalid", null);
            if (doFavoriteEvent == null) {
                return false;
            }
            doFavoriteEvent.f51437g.f212568l = R.string.cac;
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        if (zVar.f173156h) {
            bm0Var.i(zVar.f173154f);
        }
        zk0Var.N0(zVar.f173149a);
        zk0Var.R0(zVar.f173150b);
        zk0Var.p0(zVar.f173151c);
        zk0Var.s0(zVar.f173152d);
        zk0Var.K0(zVar.f173157i);
        zk0Var.A0(true);
        zk0Var.B0(true);
        zk0Var.k0(5);
        lm0 lm0Var = new lm0();
        lm0Var.p(zVar.f173152d);
        lm0Var.r(zVar.f173150b);
        lm0Var.j(zVar.f173151c);
        if (zVar.f173156h) {
            lm0Var.f404236y = zVar.f173155g;
            lm0Var.f404237z = true;
        }
        tl0Var.s(lm0Var);
        tl0Var.j(zVar.f173158j);
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(3);
        bm0Var.c(System.currentTimeMillis());
        bm0Var.b(zVar.f173153e);
        bm0Var.f(zVar.f173149a);
        String str = zk0Var.f416077d;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 5;
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        return true;
    }
}
