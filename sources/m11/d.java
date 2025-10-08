package m11;

import com.tencent.mm.plugin.appbrand.appcache.da;
import com.tencent.mm.plugin.appbrand.appcache.i0;
import com.tencent.mm.plugin.appbrand.appcache.j0;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.sdk.platformtools.m2;
import e65.u;
import wq4.xi3;
import wq4.yi3;

/* loaded from: classes8.dex */
public class d implements a65.a {
    @Override // a65.a
    public Object call(Object obj) {
        m5 m5Var;
        h65.b bVar = (h65.b) obj;
        xi3 xi3Var = (xi3) bVar.a(0);
        yi3 yi3Var = (yi3) bVar.a(1);
        int i16 = xi3Var.f414341d;
        if (i16 == 0) {
            m5Var = new m5(xi3Var.f414342e);
        } else {
            if (i16 != 4) {
                throw new IllegalArgumentException(String.format("not support request.type %d", Integer.valueOf(xi3Var.f414341d)));
            }
            m5Var = new m5(xi3Var.f414342e, xi3Var.f414347m);
        }
        e65.b bVarB = u.b();
        bVarB.b();
        c cVar = new c(this, bVarB);
        m2.j("MicroMsg.AppBrand.Predownload.ActionGetEncryptPkg.PlainActionDownloadPkg", "%s downloadPkg, patch_url(%s), full_url(%s)", m5Var.toString(), yi3Var.f415242g, yi3Var.f415240e);
        j0 j0Var = new j0(m5Var.toString(), xi3Var.f414348n.f415441e, xi3Var.f414343f, yi3Var.f415240e);
        i0 i0Var = i0.INSTANCE;
        i0Var.getClass();
        da daVarFa = da.fa();
        k11.c cVar2 = k11.c.ENV_ERR;
        String str = j0Var.f285563l;
        if (daVarFa == null) {
            m2.e("MicroMsg.AppBrand.Predownload.EncryptPkgDownloader", "startDownload, null updater", null);
            cVar.c(str, cVar2, null);
        } else {
            int iA = daVarFa.f71117f.a(j0Var);
            m2.j("MicroMsg.AppBrand.Predownload.EncryptPkgDownloader", "startDownload, addRequest(%s) ret = %d", j0Var.f(), Integer.valueOf(iA));
            if (iA != 4) {
                i0Var.f71195d.d(j0Var.f179413a, cVar);
            } else {
                cVar.c(str, cVar2, null);
            }
        }
        return Boolean.FALSE;
    }
}
