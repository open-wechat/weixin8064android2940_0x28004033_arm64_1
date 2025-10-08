package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.MMIntentService;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import gl.d4;
import java.io.IOException;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class FileDownloadService extends MMIntentService {

    /* renamed from: m */
    public static final String f91595m = "FileDownloadService_extra_" + d4.COL_ID;

    /* renamed from: n */
    public static final String f91596n = "FileDownloadService_extra_action_type";

    /* renamed from: o */
    public static final String f91597o = "FileDownloadService_extra_file_path";

    /* renamed from: p */
    public static final String f91598p = "FileDownloadService_extra_md5";

    /* renamed from: q */
    public static final String f91599q = "FileDownloadService_extra_change_url";

    public FileDownloadService() {
        super("FileDownloadService");
    }

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.FileDownloadService";
    }

    @Override // com.tencent.mm.service.MMIntentService
    public void j(Intent intent) throws Throwable {
        os1.a aVarC;
        String strA;
        String str;
        boolean zB;
        long jC;
        os1.a aVarD;
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra(f91596n, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "handle intent type : %d", Integer.valueOf(intExtra));
        if (intExtra != 1) {
            String str2 = f91597o;
            if (intExtra == 3) {
                String stringExtra = intent.getStringExtra(str2);
                long longExtra = intent.getLongExtra("downloadId", -1L);
                if (x8.K0(stringExtra) || !w6.k(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "Invalid file path, ignored", null);
                    return;
                }
                os1.a aVarC2 = m0.c(longExtra);
                if (aVarC2 != null) {
                    rs1.l.a(aVarC2.field_downloadId, false, null);
                    return;
                }
                if (x8.K0(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadAppUtil", "installApk, path is null", null);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadAppUtil", "installApk, path = " + stringExtra, null);
                if (w6.k(stringExtra)) {
                    com.tencent.mm.pluginsdk.model.app.o1.d(a3.f181960a, stringExtra, null, true);
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadAppUtil", "installApk, path not exists", null);
                    return;
                }
            }
            if (intExtra == 4 && rg0.j1.b().m()) {
                rg0.j1.b();
                if (rg0.m.s()) {
                    return;
                }
                long longExtra2 = intent.getLongExtra("downloadId", -1L);
                os1.a aVarC3 = m0.c(longExtra2);
                if (aVarC3 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "can not find info:, id = " + longExtra2, null);
                    return;
                }
                String stringExtra2 = intent.getStringExtra(str2);
                if (x8.K0(stringExtra2) || !w6.k(stringExtra2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "Invalid file path, ignored", null);
                    return;
                }
                try {
                    String strOptString = new JSONObject(aVarC3.field_extInfo).optString("appId", "");
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275967k = 1378;
                    w0Var.f275952b = strOptString;
                    ((oc) ((b5) bv4.n0.c(b5.class))).Ia(a3.f181960a, w0Var);
                    return;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FileDownloadService", e16, "JSONException:can not get appid", new Object[0]);
                    return;
                }
            }
            return;
        }
        long longExtra3 = intent.getLongExtra(f91595m, -1L);
        long j16 = 0;
        if (longExtra3 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadService", "Invalid id", null);
            return;
        }
        if (rg0.j1.b().m()) {
            rg0.j1.b();
            if (rg0.m.s() || (aVarC = m0.c(longExtra3)) == null) {
                return;
            }
            boolean z16 = intent.getBooleanExtra(f91599q, false) || aVarC.field_isSecondDownload;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "filePath = " + aVarC.field_filePath, null);
            if (x8.K0(aVarC.field_filePath) || !w6.k(aVarC.field_filePath)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 5L, 1L, false);
                aVarC.field_status = 4;
                aVarC.field_errCode = 806;
                m0.k(aVarC);
                r0 r0VarI = r0.i();
                r0VarI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "onDownloadFailed, id = %d, errCode = %d", Long.valueOf(longExtra3), 806);
                l0 l0Var = r0VarI.f91768f;
                if (l0Var != null) {
                    l0Var.c(longExtra3, 806, z16);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "file not exists, appid = " + aVarC.field_appId, null);
                return;
            }
            if (x8.K0(aVarC.field_md5)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "Invalid original md5, abort checking", null);
                aVarC.field_status = 3;
                m0.k(aVarC);
                r0.i().n(longExtra3, z16);
                return;
            }
            if (x8.K0(aVarC.field_appId)) {
                strA = "";
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    strA = ls1.k.a(new r6(aVarC.field_filePath));
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadService", "readChannelId exception : " + e17.getMessage(), null);
                    strA = "";
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                j16 = 0 + jCurrentTimeMillis2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "readChannelId, channelId:%s, cost time: %d", strA, Long.valueOf(jCurrentTimeMillis2));
            }
            String str3 = aVarC.field_appId;
            ns1.c cVar = new ns1.c(str3, aVarC.field_downloadId, strA, j16, aVarC.field_reserveInWifi ? 1 : 0);
            Set set = n0.f91725a;
            if (aVarC.field_sectionMd5Byte == null) {
                String str4 = aVarC.field_filePath;
                String str5 = aVarC.field_md5;
                r6 r6Var = new r6(z7.a(str4));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadMD5Manager", "MD5 Check: %s, File Exists: %b", str4, Boolean.valueOf(r6Var.m()));
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                String strQ = w6.q(r6Var.t());
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadMD5Manager", "MD5 Check Time: %d", Long.valueOf(jCurrentTimeMillis4));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadMD5Manager", "Original MD5: %s, Calculated MD5: %s", str5, strQ);
                if (x8.K0(str3) || (aVarD = m0.d(str3)) == null) {
                    str = "";
                } else {
                    str = "";
                    ns1.b.c(111, new ns1.c(str3, aVarD.field_downloadId, "", jCurrentTimeMillis4, aVarD.field_reserveInWifi ? 1 : 0));
                }
                if (x8.K0(str5)) {
                    zB = r6Var.m();
                } else if (x8.K0(strQ)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadMD5Manager", "check from file failed, may caused by low memory while checking md5", null);
                    zB = r6Var.m();
                } else {
                    zB = str5.trim().equalsIgnoreCase(strQ.trim());
                }
            } else {
                str = "";
                zB = n0.b(aVarC);
            }
            if (z16) {
                if (zB) {
                    ns1.b.d(aVarC.field_appId, 21L, 1L);
                    ns1.b.c(108, cVar);
                } else {
                    ns1.b.d(aVarC.field_appId, 22L, 1L);
                    ns1.b.c(109, cVar);
                }
            }
            if (!zB) {
                if (aVarC.field_downloadUrl.startsWith("https")) {
                    ns1.b.d(aVarC.field_appId, 32L, 1L);
                } else {
                    ns1.b.d(aVarC.field_appId, 31L, 1L);
                }
            }
            if (zB) {
                aVarC.field_status = 3;
                aVarC.field_channelId = strA;
                m0.k(aVarC);
                m0.l(aVarC.field_downloadUrl, 3);
                r0.i().n(longExtra3, z16);
                return;
            }
            if (aVarC.field_downloaderType == 3) {
                if (aVarC.field_downloadUrl.startsWith("https")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 10L, 1L, false);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 9L, 1L, false);
                }
            } else if (aVarC.field_downloadUrl.startsWith("https")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 7L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 6L, 1L, false);
            }
            aVarC.field_status = 4;
            aVarC.field_channelId = strA;
            aVarC.field_errCode = 802;
            aVarC.field_downloadedSize = w6.l(aVarC.field_filePath);
            m0.k(aVarC);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "ChannelId = %s, receivedSize = %d, fileSize = %d", strA, Long.valueOf(aVarC.field_downloadedSize), Long.valueOf(w6.l(aVarC.field_filePath)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "delete file: %s", aVarC.field_filePath);
            w6.h(aVarC.field_filePath);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "checkMd5, isWifi: %b, hasChangeUrl: %b, hasHttpsUrl: %b", Boolean.valueOf(w4.y(a3.f181960a)), Boolean.valueOf(z16), Boolean.valueOf(!x8.K0(aVarC.field_secondaryUrl)));
            if (!((!w4.y(a3.f181960a) || z16 || x8.K0(aVarC.field_secondaryUrl)) ? false : true)) {
                r0 r0VarI2 = r0.i();
                r0VarI2.getClass();
                os1.a aVarC4 = m0.c(longExtra3);
                if (aVarC4 == null) {
                    return;
                }
                Context context = a3.f181960a;
                if (aVarC4.field_showNotification && !x8.K0(aVarC4.field_notificationTitle)) {
                    r0VarI2.y(aVarC4.field_appId, aVarC4.field_notificationTitle, context.getString(R.string.cel), null);
                } else if (aVarC4.field_showNotification && x8.K0(aVarC4.field_fileName)) {
                    r0VarI2.y(aVarC4.field_appId, context.getString(R.string.cel), str, null);
                } else if (aVarC4.field_showNotification && !x8.K0(aVarC4.field_fileName)) {
                    r0VarI2.y(aVarC4.field_appId, aVarC4.field_fileName, context.getString(R.string.cel), null);
                }
                r0VarI2.f91768f.c(longExtra3, 802, z16);
                return;
            }
            t0 t0Var = new t0(null);
            t0Var.f91787a = aVarC.field_secondaryUrl;
            t0Var.f91789c = aVarC.field_fileSize;
            t0Var.f91790d = aVarC.field_fileName;
            t0Var.A = aVarC.field_notificationTitle;
            t0Var.f91793g = aVarC.field_appId;
            t0Var.f91791e = aVarC.field_md5;
            t0Var.f91798l = aVarC.field_scene;
            t0Var.f91803q = aVarC.field_extInfo;
            t0Var.f91799m = true;
            t0Var.f91795i = true;
            t0Var.f91792f = 1;
            t0Var.f91794h = aVarC.field_packageName;
            t0Var.f91802p = true;
            if (aVarC.field_sectionMd5Byte != null) {
                ks1.q qVar = new ks1.q();
                try {
                    qVar.parseFrom(aVarC.field_sectionMd5Byte);
                    t0Var.f91809w = qVar.f293946d;
                } catch (IOException unused) {
                }
            }
            if (aVarC.field_downloaderType != 3) {
                jC = r0.i().b(t0Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 8L, 1L, false);
            } else {
                jC = r0.i().c(t0Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 11L, 1L, false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadService", "MD5 check failed, restart download, id = " + jC, null);
            ns1.b.c(110, cVar);
            ns1.b.d(aVarC.field_appId, 30L, 1L);
        }
    }
}
