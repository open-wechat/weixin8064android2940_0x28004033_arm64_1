package com.tencent.mm.plugin.downloader.model;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import gl.p3;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class m0 {
    public static long a(os1.a aVar) {
        os1.b bVarF;
        if (aVar == null || (bVarF = f()) == null) {
            return -1L;
        }
        i(aVar.field_appId);
        j(aVar.field_downloadUrl);
        i(aVar.field_rawAppId);
        aVar.field_updateTime = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoDBHelper", "insert downloadinfo: " + aVar.field_downloadId + ", ret=" + bVarF.insert(aVar), null);
        return aVar.field_downloadId;
    }

    public static LinkedList b() {
        os1.b bVarF = f();
        if (bVarF == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoStorage", "getAllTasks, sql = select * from FileDownloadInfo", null);
        Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo", new String[0]);
        LinkedList linkedList = new LinkedList();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                os1.a aVar = new os1.a();
                aVar.convertFrom(cursorRawQuery);
                linkedList.add(aVar);
            }
            cursorRawQuery.close();
        }
        return linkedList;
    }

    public static os1.a c(long j16) {
        os1.b bVarF = f();
        if (bVarF == null) {
            return null;
        }
        return bVarF.O0(j16);
    }

    public static os1.a d(String str) {
        os1.b bVarF = f();
        if (bVarF == null) {
            return null;
        }
        return bVarF.G0(str);
    }

    public static os1.a e(String str) {
        os1.b bVarF = f();
        os1.a aVar = null;
        if (bVarF == null) {
            return null;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadInfoStorage", "Null or nil url", null);
        } else {
            Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo where downloadUrl=?", str);
            if (cursorRawQuery != null) {
                if (cursorRawQuery.moveToFirst()) {
                    aVar = new os1.a();
                    aVar.convertFrom(cursorRawQuery);
                }
                cursorRawQuery.close();
            }
        }
        return aVar;
    }

    public static os1.b f() {
        if (rg0.j1.b().m()) {
            rg0.j1.b();
            if (!rg0.m.s()) {
                if (bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadInfoDBHelper", "service not ready", null);
                    return null;
                }
                hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
                gVar.requireAccountInitialized();
                return gVar.f264692d;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadInfoDBHelper", "no user login", null);
        return null;
    }

    public static boolean g(String str) {
        Cursor cursorRawQuery;
        os1.b bVarF = f();
        if (bVarF == null || (cursorRawQuery = bVarF.rawQuery(String.format("select count(*) from %s where %s=?", "FileDownloadInfo", "downloadUrl"), str)) == null || !cursorRawQuery.moveToFirst()) {
            return false;
        }
        int i16 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        return i16 > 1;
    }

    public static boolean h(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoDBHelper", "removeDownloadInfo id: [%s]", Long.valueOf(j16));
        os1.b bVarF = f();
        if (bVarF == null) {
            return false;
        }
        os1.a aVar = new os1.a();
        aVar.field_downloadId = j16;
        return bVarF.delete(aVar, new String[0]);
    }

    public static boolean i(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoDBHelper", "removeDownloadInfoByAppIdIfExist id: [%s]", str);
        os1.b bVarF = f();
        if (bVarF == null) {
            return false;
        }
        if (!x8.K0(str)) {
            return bVarF.delete("FileDownloadInfo", "appId=? or rawAppId=?", new String[]{str, str}) > 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadInfoStorage", "deledonloadinfo failed, appId is null", null);
        return false;
    }

    public static boolean j(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoDBHelper", "removeDownloadInfoByURLIfExist url: [%s]", str);
        os1.b bVarF = f();
        if (bVarF == null) {
            return false;
        }
        if (!x8.K0(str)) {
            return bVarF.delete("FileDownloadInfo", "downloadUrl=?", new String[]{str}) > 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadInfoStorage", "deledonloadinfo failed, url is null", null);
        return false;
    }

    public static long k(p3 p3Var) {
        os1.b bVarF;
        if (p3Var == null || (bVarF = f()) == null) {
            return -1L;
        }
        p3Var.field_updateTime = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoDBHelper", "Update Downloadinfo, ID: %d, ret: %b, Status: %d", Long.valueOf(p3Var.field_downloadId), Boolean.valueOf(bVarF.update(p3Var, new String[0])), Integer.valueOf(p3Var.field_status));
        return p3Var.field_downloadId;
    }

    public static boolean l(String str, int i16) {
        os1.b bVarF = f();
        if (bVarF == null) {
            return false;
        }
        String str2 = String.format("update %s set %s=%d where %s=\"%s\"", "FileDownloadInfo", "status", Integer.valueOf(i16), "downloadUrl", str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(i16));
        boolean z16 = bVarF.update("FileDownloadInfo", contentValues, "downloadUrl=?", new String[]{str}) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoStorage", "updateDownloadState, sql : %s\ndownloadUrl : %s, status : %d, ret : %s", str2, str, Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }
}
