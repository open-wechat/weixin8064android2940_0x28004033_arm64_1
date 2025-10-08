package com.tencent.mm.plugin.downloader.model;

import android.database.Cursor;
import android.os.Environment;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gl.d4;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class u0 {
    public static boolean a(long j16) {
        return eo.i.c((long) (j16 * 1.3f));
    }

    public static os1.a b(t0 t0Var) {
        os1.a aVar = new os1.a();
        String str = t0Var.f91787a;
        aVar.field_downloadUrl = str;
        aVar.field_secondaryUrl = t0Var.f91788b;
        aVar.field_fileSize = t0Var.f91789c;
        aVar.field_downloadUrlHashCode = str.hashCode();
        aVar.field_fileName = t0Var.f91790d;
        aVar.field_fileType = t0Var.f91792f;
        aVar.field_md5 = t0Var.f91791e;
        aVar.field_appId = t0Var.f91793g;
        aVar.field_autoInstall = t0Var.f91795i;
        aVar.field_showNotification = t0Var.f91796j;
        aVar.field_packageName = t0Var.f91794h;
        aVar.field_autoDownload = t0Var.f91797k;
        int i16 = t0Var.f91798l;
        aVar.field_scene = i16;
        boolean z16 = t0Var.f91800n;
        aVar.field_downloadInWifi = z16;
        aVar.field_fromWeApp = t0Var.f91801o;
        aVar.field_extInfo = t0Var.f91803q;
        aVar.field_isSecondDownload = t0Var.f91802p;
        aVar.field_fromDownloadApp = t0Var.f91804r;
        aVar.field_reserveInWifi = z16;
        aVar.field_downloadType = t0Var.f91808v;
        aVar.field_uiarea = t0Var.f91807u;
        aVar.field_noticeId = t0Var.f91806t;
        aVar.field_ssid = t0Var.f91805s;
        aVar.field_startScene = i16;
        aVar.field_enableBrotli = t0Var.D;
        LinkedList linkedList = t0Var.f91809w;
        if (!x8.L0(linkedList)) {
            ks1.q qVar = new ks1.q();
            qVar.f293946d = linkedList;
            try {
                aVar.field_sectionMd5Byte = qVar.toByteArray();
            } catch (IOException unused) {
            }
        }
        aVar.field_rawAppId = t0Var.f91810x;
        aVar.field_notificationTitle = t0Var.A;
        return aVar;
    }

    public static boolean c(long j16) {
        if (a(j16)) {
            return true;
        }
        os1.b bVarF = m0.f();
        LinkedList linkedList = null;
        if (bVarF != null) {
            String str = String.format("select * from %s where %s<%d order by %s desc", "FileDownloadInfo", d4.COL_UPDATETIME, Long.valueOf(System.currentTimeMillis() - 604800000), d4.COL_UPDATETIME);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadInfoStorage", "getUpdateTimeBiggerThanTimeInterval, sql = " + str, null);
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
        if (x8.L0(linkedList)) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            os1.a aVar2 = (os1.a) it.next();
            int i16 = aVar2.field_status;
            if (i16 != 3 && i16 != 6 && i16 != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadUtil", "delete appId : %s, path : %s", aVar2.field_appId, aVar2.field_filePath);
                m0.h(aVar2.field_downloadId);
                w6.h(aVar2.field_filePath);
                ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
                String str2 = aVar2.field_appId;
                ((ss1.q) sVar).getClass();
                com.tencent.mm.plugin.downloader_app.model.r0.e(str2);
                if (Environment.getExternalStorageDirectory().getFreeSpace() >= j16) {
                    return true;
                }
            }
        }
        return false;
    }
}
