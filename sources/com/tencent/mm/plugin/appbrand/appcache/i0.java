package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public enum i0 {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final zc1.a0 f71195d = new zc1.a0();

    i0() {
    }

    public final void a(j0 j0Var, k11.c cVar, com.tencent.mm.pluginsdk.res.downloader.model.v vVar) {
        Set setF = this.f71195d.f(j0Var.f179413a);
        if (setF != null) {
            Iterator it = setF.iterator();
            while (it.hasNext()) {
                ((k11.d) it.next()).c(j0Var.f285563l, cVar, vVar);
            }
        }
    }

    public void b(j0 j0Var, com.tencent.mm.pluginsdk.res.downloader.model.v vVar, n5 n5Var) {
        k11.c cVar;
        if (vVar.f179430g != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Predownload.EncryptPkgDownloader", "onDownloadResult %s", vVar);
            if (vVar.f179431h instanceof tp4.a) {
                cVar = k11.c.DISK_FULL;
            } else {
                int i16 = vVar.f179432i;
                cVar = (i16 == 403 || i16 == 404) ? k11.c.SEVER_FILE_NOT_FOUND : k11.c.FAILED;
            }
            a(j0Var, cVar, vVar);
            return;
        }
        ((com.tencent.mm.plugin.appbrand.app.pa) ((j11.q0) bv4.n0.c(j11.q0.class))).getClass();
        z5 z5Var = (z5) com.tencent.mm.plugin.appbrand.app.h9.Ma(z5.class);
        k11.c cVar2 = k11.c.ENV_ERR;
        if (z5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Predownload.EncryptPkgDownloader", "onDownloadResult complete, null storage", null);
        } else {
            y5 y5VarG0 = z5Var.G0(j0Var.f285563l, j0Var.f71209q, j0Var.f285564m);
            if (y5VarG0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Predownload.EncryptPkgDownloader", "onDownloadResult complete, null record with %s", j0Var.f());
            } else {
                y5VarG0.field_pkgPath = j0Var.f179415c;
                boolean zX0 = z5.x0(y5VarG0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Predownload.EncryptPkgDownloader", "onDownloadResult complete, integrityOk %b, with %s", Boolean.valueOf(zX0), j0Var.f());
                if (zX0) {
                    z5Var.update(y5VarG0, new String[0]);
                    cVar2 = k11.c.OK;
                } else {
                    cVar2 = k11.c.PKG_INVALID;
                }
            }
        }
        a(j0Var, cVar2, vVar);
    }
}
