package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.d4;
import wq4.bm0;
import wq4.cl0;
import wq4.tl0;
import wq4.zk0;

@cv4.b
/* loaded from: classes4.dex */
public class y1 extends bv4.w implements d4 {
    public boolean aa(DoFavoriteEvent doFavoriteEvent, int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (doFavoriteEvent == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null", null);
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        zk0Var.k0(5);
        zk0Var.W = str7;
        zk0Var.N0(str3);
        zk0Var.r0(i17);
        zk0Var.R0(str);
        zk0Var.p0(str2);
        zk0Var.K0(str11);
        cl0 cl0Var = new cl0();
        cl0Var.f396535h = str;
        cl0Var.f396532e = i17;
        cl0Var.f396531d = str3;
        cl0Var.f396534g = str5;
        cl0Var.f396533f = str4;
        cl0Var.f396536i = str6;
        cl0Var.f396537m = str9;
        cl0Var.f396538n = str10;
        zk0Var.F1 = cl0Var;
        bm0Var.e(str8);
        bm0Var.j(nt0.w1.s());
        bm0Var.g(i16);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        String str12 = zk0Var.f416077d;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str12;
        d4Var.f212561e = str12;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 4;
        return true;
    }
}
