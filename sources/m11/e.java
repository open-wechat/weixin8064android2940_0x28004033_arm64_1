package m11;

import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.sdk.platformtools.x8;
import e65.u;
import wq4.xi3;
import wq4.yr4;

/* loaded from: classes8.dex */
public class e implements a65.a {
    @Override // a65.a
    public Object call(Object obj) {
        q11.c cVar = (q11.c) obj;
        String str = cVar.field_appId;
        int i16 = cVar.field_version;
        String str2 = cVar.field_pkgMd5;
        m5.a("");
        boolean z16 = cVar.field_retriedCount > 0;
        int i17 = cVar.field_reportId;
        e65.b bVarB = u.b();
        bVarB.b();
        xi3 xi3Var = new xi3();
        xi3Var.f414342e = str;
        xi3Var.f414343f = i16;
        xi3Var.f414345h = 0;
        xi3Var.f414344g = str2;
        if (x8.K0("")) {
            xi3Var.f414345h = 0;
        } else {
            xi3Var.f414347m = "";
            xi3Var.f414345h = 4;
        }
        yr4 yr4Var = new yr4();
        xi3Var.f414348n = yr4Var;
        yr4Var.f415440d = 0;
        yr4Var.f415441e = 1;
        o11.f.INSTANCE.b(i17, z16 ? 51 : 46);
        ma5.g gVarJ = new com.tencent.mm.plugin.appbrand.appcache.u(xi3Var).j();
        gVarJ.H(new b(this, bVarB, z16, i17));
        gVarJ.K(new d());
        gVarJ.K(new a(this, z16, i17, bVarB));
        return Boolean.TRUE;
    }
}
