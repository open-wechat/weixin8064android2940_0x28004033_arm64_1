package com.tencent.mm.plugin.appbrand.appusage;

import wq4.fg6;
import wq4.gg6;

/* loaded from: classes8.dex */
public class n3 extends com.tencent.mm.modelbase.i {

    /* renamed from: m */
    public final fg6 f72117m;

    public n3(int i16, boolean z16, int i17, int i18, int i19, String str, int i26, String str2) {
        this(i16, z16, i17, i18, i19, str, i26, str2, 0);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        gg6 gg6Var = (gg6) fVar;
        fg6 fg6Var = this.f72117m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CgiUpdateWxaUsageRecord", "onCgiBack, req [scene %d, background %b, versionType %d, recordType %d, op %d, username %s]resp [errType %d, errCode %d, errMsg %s, resp %s]", Integer.valueOf(fg6Var.f399063d), Integer.valueOf(fg6Var.f399064e), Integer.valueOf(fg6Var.f399065f), Integer.valueOf(fg6Var.f399066g), Integer.valueOf(fg6Var.f399067h), fg6Var.f399068i, Integer.valueOf(i16), Integer.valueOf(i17), str, gg6Var);
    }

    public n3(int i16, boolean z16, int i17, int i18, int i19, String str, int i26, String str2, int i27) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        fg6 fg6Var = new fg6();
        fg6Var.f399063d = i16 == 0 ? 1000 : i16;
        fg6Var.f399064e = z16 ? 1 : 0;
        fg6Var.f399065f = i17;
        fg6Var.f399066g = i18;
        fg6Var.f399067h = i19;
        fg6Var.f399068i = str;
        fg6Var.f399069m = i26;
        fg6Var.f399070n = str2;
        fg6Var.f399071o = i27;
        this.f72117m = fg6Var;
        lVar.f66574a = fg6Var;
        lVar.f66575b = new gg6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/updatewxausagerecord";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.finder.c0.CTRL_INDEX;
        k(lVar.a());
    }
}
