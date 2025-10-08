package com.tencent.mm.plugin.downloader.model;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.GameSilentDownloadEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.tmassistantsdk.storage.TMAssistantFile;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Vector;

/* loaded from: classes9.dex */
public final class r0 implements hx.s1 {

    /* renamed from: h */
    public static final Map f91760h = new HashMap();

    /* renamed from: i */
    public static int f91761i = 2;

    /* renamed from: j */
    public static r0 f91762j;

    /* renamed from: a */
    public h1 f91763a;

    /* renamed from: b */
    public h1 f91764b;

    /* renamed from: c */
    public h1 f91765c;

    /* renamed from: d */
    public ps1.h f91766d;

    /* renamed from: e */
    public h1 f91767e;

    /* renamed from: f */
    public l0 f91768f;

    /* renamed from: g */
    public boolean f91769g = false;

    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r0() {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader.model.r0.<init>():void");
    }

    public static r0 i() {
        if (f91762j == null) {
            f91762j = new r0();
        }
        return f91762j;
    }

    public static String j(String str) {
        if (x8.K0(str)) {
            return "";
        }
        String strA = com.tencent.mm.pluginsdk.model.app.o1.a(str);
        return x8.K0(strA) ? com.tencent.mm.pluginsdk.model.app.o1.a(rj.w.a(str, false)) : strA;
    }

    public void a(g1 g1Var) {
        this.f91768f.getClass();
        if (g1Var != null) {
            Vector vector = l0.f91715a;
            if (vector.contains(g1Var)) {
                return;
            }
            vector.add(g1Var);
        }
    }

    public long b(t0 t0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "addDownloadTask, filetype:%d, appId = %s", Integer.valueOf(t0Var.f91792f), t0Var.f91793g);
        int i16 = t0Var.f91792f;
        if (i16 == 2 || i16 == 4) {
            if (this.f91767e == null) {
                this.f91767e = new f1(this.f91768f);
            }
            return ((f1) this.f91767e).b(t0Var);
        }
        v(t0Var.f91793g, t0Var);
        if (rg0.j1.b().m()) {
            rg0.j1.b();
            if (!rg0.m.s()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "account ok, getDownloader", null);
                return h().b(t0Var);
            }
        }
        long jB = k().b(t0Var);
        if (jB < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "add download task to system downloader failed, use browser to download it", null);
            if (this.f91764b == null) {
                this.f91764b = new a1(this.f91768f);
            }
            ((a1) this.f91764b).b(t0Var);
            return jB;
        }
        ((HashMap) f91760h).put(Long.valueOf(jB), 0L);
        a3.f181960a.getSharedPreferences("off_line_download_ids", 0).edit().putLong(jB + "", 0L).commit();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "Add id: %d to offline ids", Long.valueOf(jB));
        return jB;
    }

    public long c(t0 t0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "addDownloadTaskByCDNDownloader, appId = %s", t0Var.f91793g);
        v(t0Var.f91793g, t0Var);
        if (rg0.j1.b().m()) {
            rg0.j1.b();
            if (!rg0.m.s()) {
                return g().b(t0Var);
            }
        }
        long jB = k().b(t0Var);
        if (jB < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "add download task to system downloader failed, use browser to download it", null);
            if (this.f91764b == null) {
                this.f91764b = new a1(this.f91768f);
            }
            ((a1) this.f91764b).b(t0Var);
            return jB;
        }
        ((HashMap) f91760h).put(Long.valueOf(jB), 0L);
        a3.f181960a.getSharedPreferences("off_line_download_ids", 0).edit().putLong(jB + "", 0L).commit();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "Add id: %d to offline ids", Long.valueOf(jB));
        return jB;
    }

    public boolean d(long j16) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || aVarC.field_downloaderType != 3) {
            ps1.h hVarL = l();
            hVarL.getClass();
            os1.a aVarC2 = m0.c(j16);
            if (aVarC2 != null) {
                aVarC2.field_downloadType = 2;
                m0.k(aVarC2);
            }
            ns1.b.e(j16, 13);
            return hVarL.c(j16);
        }
        b0 b0VarG = g();
        b0VarG.getClass();
        os1.a aVarC3 = m0.c(j16);
        if (aVarC3 != null) {
            aVarC3.field_downloadType = 2;
            m0.k(aVarC3);
        }
        ns1.b.e(j16, 13);
        b0VarG.c(j16);
        return true;
    }

    public LinkedList e(LinkedList linkedList) {
        os1.b bVarF = m0.f();
        LinkedList linkedList2 = null;
        if (bVarF != null && !x8.L0(linkedList)) {
            int size = linkedList.size();
            StringBuilder sb6 = new StringBuilder("(");
            for (int i16 = 0; i16 < size - 1; i16++) {
                sb6.append("?,");
            }
            sb6.append("?)");
            String string = sb6.toString();
            String str = String.format("select * from %s where %s in %s or %s in %s", "FileDownloadInfo", "appId", string, "rawAppId", string);
            LinkedList linkedList3 = new LinkedList();
            linkedList3.addAll(linkedList);
            linkedList3.addAll(linkedList);
            Cursor cursorRawQuery = bVarF.rawQuery(str, (String[]) linkedList3.toArray(new String[0]));
            if (cursorRawQuery != null) {
                linkedList2 = new LinkedList();
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        os1.a aVar = new os1.a();
                        aVar.convertFrom(cursorRawQuery);
                        linkedList2.add(aVar);
                    } while (cursorRawQuery.moveToNext());
                }
                cursorRawQuery.close();
            }
        }
        LinkedList linkedList4 = new LinkedList();
        if (linkedList2 != null && linkedList2.size() > 0) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                os1.a aVar2 = (os1.a) it.next();
                FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
                if (aVar2.field_status != 3 || w6.k(aVar2.field_filePath)) {
                    fileDownloadTaskInfo.f91602f = aVar2.field_status;
                } else {
                    fileDownloadTaskInfo.f91602f = 0;
                }
                fileDownloadTaskInfo.f91605i = aVar2.field_appId;
                fileDownloadTaskInfo.f91600d = aVar2.field_downloadId;
                fileDownloadTaskInfo.f91601e = aVar2.field_downloadUrl;
                fileDownloadTaskInfo.f91603g = aVar2.field_filePath;
                fileDownloadTaskInfo.f91604h = aVar2.field_md5;
                fileDownloadTaskInfo.f91606m = aVar2.field_downloadedSize;
                fileDownloadTaskInfo.f91607n = aVar2.field_totalSize;
                fileDownloadTaskInfo.f91608o = aVar2.field_autoDownload;
                fileDownloadTaskInfo.f91609p = aVar2.field_downloaderType;
                fileDownloadTaskInfo.f91610q = aVar2.field_downloadInWifi;
                fileDownloadTaskInfo.f91611r = aVar2.field_reserveInWifi;
                linkedList4.add(fileDownloadTaskInfo);
            }
        }
        return linkedList4;
    }

    public void f(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "deleteTempApkFile, url is " + str, null);
        if (x8.K0(str)) {
            return;
        }
        try {
            String strGenerateFileNameFromURL = DownloadHelper.generateFileNameFromURL(str, "resource/tm.android.unknown");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "deleteTempApkFile, path is " + strGenerateFileNameFromURL, null);
            new TMAssistantFile(strGenerateFileNameFromURL, strGenerateFileNameFromURL).deleteTempFile();
        } catch (Throwable th6) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 94);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadManager", "exp is " + th6, null);
        }
    }

    public final b0 g() {
        gx.m mVar = (gx.m) bv4.n0.c(gx.m.class);
        l0 l0Var = this.f91768f;
        b0[] b0VarArr = mVar.f256714d;
        if (b0VarArr[0] == null) {
            synchronized (b0VarArr) {
                b0[] b0VarArr2 = mVar.f256714d;
                if (b0VarArr2[0] == null) {
                    b0VarArr2[0] = new b0(l0Var);
                }
            }
        }
        return mVar.f256714d[0];
    }

    public final h1 h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "mDownloaderType = " + f91761i, null);
        h1 h1Var = this.f91763a;
        if (h1Var != null) {
            return h1Var;
        }
        if (f91761i == 1) {
            this.f91763a = k();
        } else {
            this.f91763a = l();
        }
        return this.f91763a;
    }

    public final h1 k() {
        if (this.f91765c == null) {
            this.f91765c = new y0(this.f91768f);
        }
        return this.f91765c;
    }

    public final ps1.h l() {
        if (this.f91766d == null) {
            this.f91766d = new ps1.h(this.f91768f);
        }
        return this.f91766d;
    }

    public boolean m(long j16) {
        return ((HashMap) f91760h).containsKey(Long.valueOf(j16));
    }

    public void n(long j16, boolean z16) {
        int i16;
        boolean z17 = x8.f182599a;
        Context context = a3.f181960a;
        if (m(j16)) {
            this.f91768f.d(j16, p(j16).f91603g, z16);
            return;
        }
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return;
        }
        if (x8.K0(aVarC.field_packageName)) {
            String strJ = j(aVarC.field_filePath);
            if (!x8.K0(strJ)) {
                aVarC.field_packageName = strJ;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "get package name from file : %s, %s", aVarC.field_filePath, strJ);
                m0.k(aVarC);
            }
        }
        String str = aVarC.field_filePath;
        if (x8.K0(str)) {
            i16 = 0;
        } else {
            int iB = com.tencent.mm.pluginsdk.model.app.o1.b(str);
            if (iB == 0) {
                iB = com.tencent.mm.pluginsdk.model.app.o1.b(rj.w.a(str, false));
            }
            i16 = iB;
        }
        rg0.j1.e().j(new p0(this, aVarC, i16, context, z16));
    }

    public boolean o(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "pauseDownloadTask, id = " + j16, null);
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            this.f91769g = false;
        } else {
            v(aVarC.field_appId, null);
        }
        if (m(j16)) {
            return k().c(j16);
        }
        os1.a aVarC2 = m0.c(j16);
        if (aVarC2 != null && (aVarC2.field_downloadInWifi || aVarC2.field_reserveInWifi)) {
            aVarC2.field_downloadInWifi = false;
            aVarC2.field_reserveInWifi = false;
            m0.k(aVarC2);
        }
        if (aVarC2 == null || aVarC2.field_downloaderType != 3) {
            return h().c(j16);
        }
        g().c(j16);
        return true;
    }

    public FileDownloadTaskInfo p(long j16) {
        FileDownloadTaskInfo fileDownloadTaskInfoD;
        if (m(j16)) {
            return k().d(j16);
        }
        os1.a aVarC = m0.c(j16);
        if (aVarC != null && aVarC.field_status == 3 && w6.k(aVarC.field_filePath)) {
            fileDownloadTaskInfoD = new FileDownloadTaskInfo();
            fileDownloadTaskInfoD.f91600d = j16;
            fileDownloadTaskInfoD.f91601e = aVarC.field_downloadUrl;
            fileDownloadTaskInfoD.f91602f = 3;
            fileDownloadTaskInfoD.f91603g = aVarC.field_filePath;
            fileDownloadTaskInfoD.f91604h = aVarC.field_md5;
            fileDownloadTaskInfoD.f91606m = aVarC.field_downloadedSize;
            fileDownloadTaskInfoD.f91607n = aVarC.field_totalSize;
            fileDownloadTaskInfoD.f91608o = aVarC.field_autoDownload;
            fileDownloadTaskInfoD.f91609p = aVarC.field_downloaderType;
            fileDownloadTaskInfoD.f91612s = aVarC.field_userSessionId;
        } else if (aVarC == null || aVarC.field_downloaderType != 3) {
            fileDownloadTaskInfoD = h().d(j16);
            if (aVarC != null) {
                fileDownloadTaskInfoD.f91608o = aVarC.field_autoDownload;
                fileDownloadTaskInfoD.f91609p = aVarC.field_downloaderType;
            }
        } else {
            fileDownloadTaskInfoD = g().d(j16);
        }
        if (fileDownloadTaskInfoD == null) {
            fileDownloadTaskInfoD = new FileDownloadTaskInfo();
        }
        int i16 = fileDownloadTaskInfoD.f91602f;
        if (i16 == 3 || i16 == 6) {
            if (!w6.k(fileDownloadTaskInfoD.f91603g)) {
                fileDownloadTaskInfoD.f91602f = 0;
            } else if (fileDownloadTaskInfoD.f91602f == 6) {
                fileDownloadTaskInfoD.f91602f = 1;
            }
        }
        if (aVarC != null) {
            fileDownloadTaskInfoD.f91610q = aVarC.field_downloadInWifi;
            fileDownloadTaskInfoD.f91605i = aVarC.field_appId;
            fileDownloadTaskInfoD.f91611r = aVarC.field_reserveInWifi;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "getDownloadTaskInfo: id: %d, url: %s, status: %d, path: %s, md5: %s, totalsize: %d, autodownload: %b, downloaderType: %d", Long.valueOf(fileDownloadTaskInfoD.f91600d), fileDownloadTaskInfoD.f91601e, Integer.valueOf(fileDownloadTaskInfoD.f91602f), fileDownloadTaskInfoD.f91603g, fileDownloadTaskInfoD.f91604h, Long.valueOf(fileDownloadTaskInfoD.f91607n), Boolean.valueOf(fileDownloadTaskInfoD.f91608o), Integer.valueOf(fileDownloadTaskInfoD.f91609p));
        return fileDownloadTaskInfoD;
    }

    public FileDownloadTaskInfo q(String str) {
        os1.a aVarD = m0.d(str);
        return aVarD != null ? p(aVarD.field_downloadId) : new FileDownloadTaskInfo();
    }

    public FileDownloadTaskInfo r(String str) {
        os1.a aVarE = m0.e(str);
        return aVarE != null ? p(aVarE.field_downloadId) : new FileDownloadTaskInfo();
    }

    public void s(g1 g1Var) {
        this.f91768f.getClass();
        if (g1Var != null) {
            l0.f91715a.remove(g1Var);
        }
    }

    public int t(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "removeDownloadTask, id = " + j16, null);
        if (m(j16)) {
            return k().removeDownloadTask(j16);
        }
        os1.a aVarC = m0.c(j16);
        if (aVarC != null && (aVarC.field_downloadInWifi || aVarC.field_reserveInWifi)) {
            aVarC.field_downloadInWifi = false;
            aVarC.field_reserveInWifi = false;
            m0.k(aVarC);
        }
        if (aVarC == null || aVarC.field_downloaderType != 3) {
            return h().removeDownloadTask(j16);
        }
        g().removeDownloadTask(j16);
        return 1;
    }

    public void u() {
        vv2.w0 w0Var;
        boolean z16;
        LinkedList linkedList = null;
        if (com.tencent.mm.plugin.game.commlib.i.e() != null) {
            w0Var = com.tencent.mm.plugin.game.commlib.i.f130976a.DownloadStrategy;
        } else {
            com.tencent.mm.plugin.game.commlib.i.s();
            w0Var = null;
        }
        if (w0Var != null && w0Var.f386852d) {
            long jI1 = x8.i1();
            rg0.j1.i();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_GAME_DOWNLOAD_REPORT_LAST_TIME_SEC_LONG;
            if (jI1 - r2VarD.t(y2Var, 0L) > 86400) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Long.valueOf(jI1));
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "gamelog.download, report, status when restart", null);
                os1.b bVarF = m0.f();
                if (bVarF != null) {
                    String str = String.format("select * from FileDownloadInfo where LENGTH(appId) > 0 and status <> 5 and fileType = %d", 1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoStorage", "getUnfinishedGameTask, sql = " + str, null);
                    Cursor cursorRawQuery = bVarF.rawQuery(str, new String[0]);
                    linkedList = new LinkedList();
                    if (cursorRawQuery != null) {
                        while (cursorRawQuery.moveToNext()) {
                            os1.a aVar = new os1.a();
                            aVar.convertFrom(cursorRawQuery);
                            linkedList.add(aVar);
                        }
                        cursorRawQuery.close();
                    }
                }
                if (linkedList == null || linkedList.size() == 0) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    os1.a aVar2 = (os1.a) it.next();
                    ns1.c cVar = new ns1.c();
                    cVar.a(aVar2);
                    int i16 = aVar2.field_status;
                    int i17 = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? 0 : 30 : 29 : 28 : 27;
                    if (i17 != 0) {
                        ns1.b.c(i17, cVar);
                    }
                }
            }
        }
    }

    public final void v(String str, t0 t0Var) {
        os1.a aVarD;
        if (!this.f91769g && (aVarD = m0.d(str)) != null && aVarD.field_autoDownload) {
            GameSilentDownloadEvent gameSilentDownloadEvent = new GameSilentDownloadEvent();
            gameSilentDownloadEvent.f51715g.f214466a = str;
            gameSilentDownloadEvent.e();
            if (t0Var != null) {
                aVarD.field_autoInstall = t0Var.f91795i;
                aVarD.field_showNotification = t0Var.f91796j;
                aVarD.field_autoDownload = t0Var.f91797k;
            } else {
                aVarD.field_autoInstall = true;
                aVarD.field_showNotification = true;
                aVarD.field_autoDownload = false;
            }
            m0.k(aVarD);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "remove silentDownload, appId:%s", str);
        }
        this.f91769g = false;
    }

    public boolean w(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "resumeDownloadTask, id = " + j16, null);
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            this.f91769g = false;
        } else {
            v(aVarC.field_appId, null);
        }
        if (m(j16)) {
            return k().a(j16);
        }
        os1.a aVarC2 = m0.c(j16);
        if (aVarC2 != null && !aVarC2.field_reserveInWifi && aVarC2.field_downloadInWifi) {
            aVarC2.field_downloadInWifi = false;
            m0.k(aVarC2);
        }
        return (aVarC2 == null || aVarC2.field_downloaderType != 3) ? h().a(j16) : g().i(j16, true);
    }

    public boolean x(os1.a aVar) {
        return (aVar == null || aVar.field_downloaderType != 3) ? l().k(aVar.field_downloadId, true) : g().i(aVar.field_downloadId, true);
    }

    public final void y(String str, String str2, String str3, PendingIntent pendingIntent) {
        s3.j0 j0Var = new s3.j0(a3.f181960a, "reminder_channel_id");
        if (TextUtils.isEmpty(str2)) {
            com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
            if (mVarI == null || x8.K0(mVarI.field_appName)) {
                j0Var.g("");
            } else {
                j0Var.g(mVarI.field_appName);
            }
        } else {
            j0Var.g(str2);
        }
        j0Var.f(str3);
        j0Var.B.icon = R.drawable.stat_sys_download_done;
        j0Var.e(true);
        if (pendingIntent != null) {
            j0Var.f351597g = pendingIntent;
        } else {
            j0Var.f351597g = PendingIntent.getActivity(a3.f181960a, 0, new Intent(), eo.g0.a(0));
        }
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).l(j0Var.c(), true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "show notification", null);
    }
}
