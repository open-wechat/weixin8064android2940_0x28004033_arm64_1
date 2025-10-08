package com.tencent.mm.plugin.appbrand.appusage;

import wq4.ii4;
import wq4.j24;
import wq4.jj3;
import wq4.kj3;

/* loaded from: classes8.dex */
public class k3 extends com.tencent.mm.modelbase.i {
    public k3(int i16, int i17, int i18, int i19, int i26, String str, ii4 ii4Var, j24 j24Var, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        jj3 jj3Var = new jj3();
        jj3Var.f402433d = i16;
        jj3Var.f402437h = i17;
        jj3Var.f402434e = i18;
        jj3Var.f402435f = i19;
        jj3Var.f402436g = i26;
        jj3Var.f402438i = str;
        if (ii4Var != null) {
            jj3Var.f402440n = ii4Var;
        }
        if (j24Var != null) {
            jj3Var.f402439m = j24Var;
        }
        jj3Var.f402441o = str2;
        lVar.f66574a = jj3Var;
        lVar.f66575b = new kj3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getwxausagerecord";
        lVar.f66577d = 1148;
        k(lVar.a());
    }
}
