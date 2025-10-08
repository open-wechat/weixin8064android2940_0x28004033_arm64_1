package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Set;

/* loaded from: classes8.dex */
public final class l8 implements com.tencent.mm.pluginsdk.res.downloader.model.g {

    /* renamed from: a */
    public final com.tencent.mm.sdk.platformtools.q3 f71255a = new com.tencent.mm.sdk.platformtools.q3("WxaPkgDownloadPerformerEventDispatchThread");

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.g
    public void a(String str, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.g
    public void b(com.tencent.mm.pluginsdk.res.downloader.model.i iVar, com.tencent.mm.pluginsdk.res.downloader.model.v vVar) {
        this.f71255a.post(new k8(this, vVar, iVar));
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.g
    public void c(String str, long j16) {
    }

    public void d(String str, WxaPkgLoadProgress wxaPkgLoadProgress) {
        da daVarFa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgUpdater", "hy: urlkey: %s, onProgressUpdate %s", str, wxaPkgLoadProgress);
        Set<ea> setC = (com.tencent.mm.sdk.platformtools.x8.K0(str) || (daVarFa = da.fa()) == null) ? null : daVarFa.f71116e.c(str);
        if (setC != null) {
            for (ea eaVar : setC) {
                if (eaVar != null) {
                    eaVar.a(wxaPkgLoadProgress);
                }
            }
        }
    }

    public final void e(j8 j8Var, com.tencent.mm.pluginsdk.res.downloader.model.v vVar) {
        com.tencent.mm.vfs.w6.h(vVar.f179426c);
        com.tencent.mm.pluginsdk.res.downloader.model.k kVar = j8Var.f179389d;
        boolean z16 = ((k11.b) kVar) instanceof j0;
        n5 n5Var = j8Var.f71217m;
        if (z16) {
            i0.INSTANCE.b((j0) ((k11.b) kVar), vVar, n5Var);
            return;
        }
        boolean z17 = ((k11.b) kVar) instanceof y7;
        k11.c cVar = k11.c.ENV_ERR;
        k11.c cVar2 = k11.c.FAILED;
        if (z17) {
            y7 y7Var = (y7) ((k11.b) kVar);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.IncrementalPkgLogic[incremental]", "onIncrementalPkgDownloadFail, request(%s %d->%d)", y7Var.f285563l, Integer.valueOf(y7Var.f71675q), Integer.valueOf(y7Var.f71676r));
            ((x4) n5Var).c(vVar);
            ((com.tencent.mm.plugin.appbrand.app.pa) ((j11.q0) bv4.n0.c(j11.q0.class))).getClass();
            z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
            String str = y7Var.f285563l;
            String str2 = y7Var.f179413a;
            if (z9VarGa != null) {
                da.aa(str2, str, cVar2, null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.IncrementalPkgLogic[incremental]", "onIncrementalPkgDownloadFail, before fallback full_pkg, nil storage", null);
                da.aa(str2, str, cVar, null);
                return;
            }
        }
        if (!(((k11.b) kVar) instanceof ob)) {
            String str3 = ((k11.b) kVar).f285563l;
            if (vVar.f179431h instanceof tp4.a) {
                cVar2 = k11.c.DISK_FULL;
            } else {
                int i16 = vVar.f179432i;
                if (i16 == 403 || i16 == 404) {
                    cVar2 = k11.c.SEVER_FILE_NOT_FOUND;
                }
            }
            if (da.fa() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgUpdater", "onDownloadFail, get instance null !!!", null);
                return;
            } else {
                da.aa(vVar.f179424a, str3, cVar2, null);
                return;
            }
        }
        ob obVar = (ob) ((k11.b) kVar);
        int i17 = pb.f71328a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ZstdLogic", "onZstdPkgDownloadFail, request(%s %d)", obVar.f285563l, Integer.valueOf(obVar.f71313q));
        ((x4) n5Var).c(vVar);
        ((com.tencent.mm.plugin.appbrand.app.pa) ((j11.q0) bv4.n0.c(j11.q0.class))).getClass();
        z9 z9VarGa2 = com.tencent.mm.plugin.appbrand.app.h9.ga();
        String str4 = obVar.f285563l;
        String str5 = obVar.f179413a;
        if (z9VarGa2 != null) {
            da.aa(str5, str4, cVar2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ZstdLogic", "onZstdPkgDownloadFail, before fallback full_pkg, nil storage", null);
            da.aa(str5, str4, cVar, null);
        }
    }
}
