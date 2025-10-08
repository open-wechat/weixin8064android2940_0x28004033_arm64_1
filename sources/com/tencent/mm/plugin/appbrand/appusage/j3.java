package com.tencent.mm.plugin.appbrand.appusage;

import wq4.aj3;
import wq4.e17;
import wq4.zi3;

/* loaded from: classes8.dex */
public class j3 extends com.tencent.mm.modelbase.i {
    public j3(int i16, String str, e17 e17Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiGetWxaCommUseApp", "scene:%d", Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zi3 zi3Var = new zi3();
        zi3Var.f416037d = i16;
        zi3Var.f416038e = str;
        zi3Var.f416039f = e17Var;
        lVar.f66574a = zi3Var;
        lVar.f66575b = new aj3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getwxacommuseapp";
        lVar.f66577d = 4767;
        k(lVar.a());
    }
}
