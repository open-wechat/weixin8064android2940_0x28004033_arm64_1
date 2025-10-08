package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f179278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f179279e;

    public g(p pVar, String str, z zVar) {
        this.f179278d = str;
        this.f179279e = zVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        com.tencent.mm.pluginsdk.res.downloader.model.n0 n0VarE = l0Var.e(this.f179278d);
        z zVar = this.f179279e;
        if (n0VarE == null) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "queried record is null, urlKey = %s", zVar.f179355b);
        } else {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "queried record: urlKey = %s, url = %s, contentLength = %d, deleted = %b, eccSignature = %s, expireTime = %d, fileCompress = %b, fileEncrypt = %b, filePath = %s, fileUpdated = %b, fileVersion = %s, from = %s, keyVersion = %s, (encryptKey == null) = %b, maxRetryTimes = %d, retriedTimes = %d, sampleId = %s, dlStatus = %d", n0VarE.field_urlKey, n0VarE.field_url, Long.valueOf(n0VarE.field_contentLength), Boolean.valueOf(n0VarE.field_deleted), n0VarE.field_eccSignature, Long.valueOf(n0VarE.field_expireTime), Boolean.valueOf(n0VarE.field_fileCompress), Boolean.valueOf(n0VarE.field_fileEncrypt), n0VarE.field_filePath, Boolean.valueOf(n0VarE.field_fileUpdated), n0VarE.field_fileVersion, n0VarE.field_groupId2, Integer.valueOf(n0VarE.field_keyVersion), Boolean.valueOf(x8.K0(n0VarE.field_encryptKey)), Integer.valueOf(n0VarE.field_maxRetryTimes), Integer.valueOf(n0VarE.field_retryTimes), n0VarE.field_sampleId, Integer.valueOf(n0VarE.field_status));
        }
        if (n0VarE != null && n0VarE.field_deleted) {
            if (x8.O(zVar.f179356c, 0) - x8.O(n0VarE.field_fileVersion, 0) <= 0) {
                m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "deletedFile.version = %s, cacheReq.version = %s, this file should have been deleted, skip this cache-op", n0VarE.field_fileVersion, zVar.f179356c);
                return;
            }
        }
        if (n0VarE == null) {
            com.tencent.mm.pluginsdk.res.downloader.model.n0 n0VarA = zVar.a();
            n0VarA.field_fileUpdated = true;
            n0VarA.field_needRetry = true;
            if (x8.K0(n0VarA.field_encryptKey)) {
                n0VarA.field_keyVersion = -1;
            }
            n0VarA.toString();
            l0Var.g(n0VarA, true);
            p.c().i(zVar.f179341n, zVar.f179342o, 0, zVar.A);
            w.a(true, true, n0VarA, zVar);
            return;
        }
        n0VarE.field_networkType = zVar.f179357d;
        if (x8.K0(n0VarE.field_originalMd5)) {
            n0VarE.field_originalMd5 = zVar.f179346s;
        }
        String str = n0VarE.field_fileVersion;
        String str2 = zVar.f179356c;
        int iO = x8.O(str2, 0) - x8.O(str, 0);
        String str3 = zVar.f179355b;
        boolean z16 = zVar.A;
        int i16 = zVar.f179342o;
        int i17 = zVar.f179341n;
        if (iO > 0) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "new version of file, re-download", null);
            com.tencent.mm.pluginsdk.res.downloader.model.n0 n0VarA2 = zVar.a();
            int i18 = n0VarE.field_keyVersion;
            if (i18 >= zVar.f179350w) {
                n0VarA2.field_keyVersion = i18;
                n0VarA2.field_encryptKey = n0VarE.field_encryptKey;
            }
            n0VarA2.field_fileUpdated = true;
            n0VarA2.field_needRetry = true;
            n0VarA2.field_deleted = false;
            l0Var.g(n0VarA2, true);
            p.c().i(i17, i16, 0, z16);
            if (l0Var.f179387e) {
                l0Var.f179384b.a(str3);
            }
            w.a(false, true, n0VarA2, zVar);
            return;
        }
        if (x8.O(str2, 0) - x8.O(n0VarE.field_fileVersion, 0) == 0 && !n0VarE.field_needRetry) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "no need retry, resType %d, subType %d, version %s", Integer.valueOf(n0VarE.field_resType), Integer.valueOf(n0VarE.field_subType), n0VarE.field_fileVersion);
            return;
        }
        if (a0.b(n0VarE)) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "no need retry, resType %d, subType %d, version %s checksum valid", Integer.valueOf(n0VarE.field_resType), Integer.valueOf(n0VarE.field_subType), n0VarE.field_fileVersion);
            return;
        }
        int i19 = n0VarE.field_status;
        if (i19 != 2 && i19 != 1 && i19 != 0) {
            if (i19 == 4 || i19 == 3) {
                m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "file invalid, re-download %s", n0VarE.field_urlKey);
                w.a(false, true, n0VarE, zVar);
                return;
            }
            return;
        }
        long jF = up4.a.f(n0VarE.field_filePath);
        long j16 = n0VarE.field_contentLength;
        if (j16 > jF) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "content-length(%d) > fileSize(%d), resume download", Long.valueOf(j16), Long.valueOf(jF));
            if (0 != jF) {
                w.a(true, false, n0VarE, zVar);
                return;
            } else {
                p.c().i(i17, i16, 0, z16);
                w.a(false, true, n0VarE, zVar);
                return;
            }
        }
        String strQ = w6.q(c0.b(str3));
        if (strQ == null) {
            strQ = "";
        }
        if (!strQ.equals(n0VarE.field_md5)) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "file invalid, re-download", null);
            w.a(false, true, n0VarE, zVar);
            return;
        }
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "md5 check ok, file download complete, throw event to do decrypt %s", n0VarE.field_urlKey);
        n0VarE.field_status = 2;
        n0VarE.field_contentLength = up4.a.f(n0VarE.field_filePath);
        n0VarE.field_fileUpdated = false;
        n0VarE.field_reportId = zVar.f179343p;
        l0Var.g(n0VarE, true);
        e0.a(n0VarE.field_reportId, 13L);
        e0.a(n0VarE.field_reportId, 44L);
        e0.c(n0VarE.field_resType, n0VarE.field_subType, n0VarE.field_url, x8.O(n0VarE.field_fileVersion, 0), d0.FILE_LATEST, true, "NewXml".equalsIgnoreCase(n0VarE.field_groupId2), true, n0VarE.field_sampleId);
        if (!zVar.f179347t && !zVar.f179348u) {
            p.c().h(zVar.f179341n, zVar.f179342o, c0.b(str3), x8.O(str2, 0), zVar.f179346s);
        } else {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "send query and decrypt request %s", str3);
            x.a(n0VarE, false, false);
        }
    }
}
