package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.File;

/* loaded from: classes9.dex */
public class o0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f91731d;

    public o0(p0 p0Var) {
        this.f91731d = p0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        n1Var.setHasCallbackToQueue(true);
        p0 p0Var = this.f91731d;
        if (i16 == 0 && i17 == 0) {
            String string = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "yyb_pkg_sig_prefs", 4)).getString(p0Var.f91743d.field_packageName, "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "summertoken onMD5CheckSucceeded sig[%s]", string);
            if (x8.K0(string)) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(322L, 26L, 1L, false);
                os1.a aVar = p0Var.f91743d;
                g0Var.c(11098, 4026, String.format("%s,%s", aVar.field_packageName, aVar.field_filePath));
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    String strJ = r0.j(p0Var.f91743d.field_filePath);
                    if (!p0Var.f91745f.getPackageName().equalsIgnoreCase(strJ) || qy1.d.g().j("clicfg_appcompat_pkg_sig", "0", false, true).equals("1")) {
                        yj.f.d(new File(w6.i(p0Var.f91743d.field_filePath, true)), string);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "Skip writing apkSig for v2 signing, pkg = " + strJ, null);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "summertoken onMD5CheckSucceeded writeSecurityCode done", null);
                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var2.idkeyStat(322L, 25L, 1L, false);
                    os1.a aVar2 = p0Var.f91743d;
                    g0Var2.c(11098, 4025, String.format("%s,%s,%s", aVar2.field_packageName, aVar2.field_filePath, string));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FileDownloadManager", "summertoken onMD5CheckSucceeded writeSecurityCode e: " + e16.getMessage(), null);
                    com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var3.idkeyStat(322L, 27L, 1L, false);
                    os1.a aVar3 = p0Var.f91743d;
                    g0Var3.c(11098, 4027, String.format("%s,%s,%s", aVar3.field_packageName, aVar3.field_filePath, e16.getMessage()));
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FileDownloadManager", "summertoken onMD5CheckSucceeded get pkg sig error", null);
            com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var4.idkeyStat(322L, 28L, 1L, false);
            os1.a aVar4 = p0Var.f91743d;
            g0Var4.c(11098, 4028, String.format("%s,%s,%d,%d", aVar4.field_packageName, aVar4.field_filePath, Integer.valueOf(i16), Integer.valueOf(i17)));
            if (!x8.K0(p0Var.f91743d.field_appId) && com.tencent.mm.pluginsdk.model.app.w.s(p0Var.f91743d.field_appId)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "onSceneEnd, fail, appId: %s", p0Var.f91743d.field_appId);
                g0Var4.idkeyStat(710L, 24L, 1L, false);
            }
        }
        r0 r0Var = p0Var.f91747h;
        os1.a aVar5 = p0Var.f91743d;
        boolean z16 = p0Var.f91746g;
        r0Var.getClass();
        x3.h(new q0(r0Var, aVar5, z16));
    }
}
