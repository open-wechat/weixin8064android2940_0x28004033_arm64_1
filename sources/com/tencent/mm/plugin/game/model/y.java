package com.tencent.mm.plugin.game.model;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f132097d;

    public y(long j16) {
        this.f132097d = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ApplicationInfo applicationInfo;
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        long j16 = this.f132097d;
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDownloadEventBus", "fInfo is null", null);
            return;
        }
        if (aVarC.field_status == 3) {
            if (w6.k(aVarC.field_filePath)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadEventBus", "onInstallFinish, delete file: %s", aVarC.field_filePath);
                w6.h(aVarC.field_filePath);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadEventBus", "removeDownloadInfo, appId=" + aVarC.field_appId, null);
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.h(j16);
            hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
            String str = aVarC.field_appId;
            ((gx.p1) q1Var).getClass();
            com.tencent.mm.plugin.downloader.model.m0.i(str);
            hx.q1 q1Var2 = (hx.q1) bv4.n0.c(hx.q1.class);
            String str2 = aVarC.field_downloadUrl;
            ((gx.p1) q1Var2).getClass();
            com.tencent.mm.plugin.downloader.model.m0.j(str2);
            PackageInfo packageInfoA = zc1.b.a(com.tencent.mm.sdk.platformtools.a3.f181960a, aVarC.field_packageName);
            if (packageInfoA != null && (applicationInfo = packageInfoA.applicationInfo) != null) {
                r6 r6Var = new r6(applicationInfo.sourceDir);
                ((gx.a2) ((hx.y1) bv4.n0.c(hx.y1.class))).getClass();
                String strA = ls1.k.a(r6Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadEventBus", "gamelog.download , onInstallFinish, channelId =" + strA, null);
                aVarC.field_channelId = strA;
            }
            ns1.c cVar = new ns1.c();
            cVar.a(aVarC);
            ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
            ns1.b.c(5, cVar);
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            String str3 = aVarC.field_appId;
            ((gx.r1) t1Var).getClass();
            ns1.b.d(str3, 8L, 1L);
            a0 a0Var = (a0) b0.f131796c.get(aVarC.field_downloadUrl);
            if (a0Var == null) {
                hx.t1 t1Var2 = (hx.t1) bv4.n0.c(hx.t1.class);
                String str4 = aVarC.field_appId;
                int i16 = aVarC.field_scene;
                String str5 = aVarC.field_md5;
                String str6 = aVarC.field_downloadUrl;
                String str7 = aVarC.field_extInfo;
                ((gx.r1) t1Var2).getClass();
                ns1.b.b(str4, i16, 5, str5, str6, "", str7);
                return;
            }
            hx.t1 t1Var3 = (hx.t1) bv4.n0.c(hx.t1.class);
            String str8 = a0Var.f131764c;
            int i17 = a0Var.f131763b;
            String str9 = a0Var.f131762a;
            String str10 = aVarC.field_downloadUrl;
            String str11 = a0Var.f131765d;
            String str12 = a0Var.f131766e;
            ((gx.r1) t1Var3).getClass();
            ns1.b.b(str8, i17, 5, str9, str10, str11, str12);
            hx.f1 f1Var = (hx.f1) bv4.n0.c(hx.f1.class);
            String str13 = aVarC.field_packageName;
            ((gx.a) f1Var).getClass();
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("install_begin_time", 0);
            if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong(str13, 0L) : 0L) <= 600000) {
                ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
                ns1.b.c(17, cVar);
            }
        }
    }
}
