package com.tencent.mm.plugin.game.model.silent_download;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gx.v1;
import java.util.ArrayList;
import vt2.s1;

/* loaded from: classes9.dex */
public class c0 {
    public c0(w wVar) {
    }

    public final void a(String str) {
        FileDownloadTaskInfo fileDownloadTaskInfoA;
        if (x8.K0(str)) {
            return;
        }
        n nVar = new n();
        nVar.field_appId = str;
        boolean zDelete = ((p1) ((s1) n0.c(s1.class))).Ca().delete(nVar, new String[0]);
        m2.j("MicroMsg.GameSilentDownloader", "remove SilentDownload DB, appid:%s, ret:%b", str, Boolean.valueOf(zDelete));
        if (!zDelete || (fileDownloadTaskInfoA = k.a(str)) == null) {
            return;
        }
        long j16 = fileDownloadTaskInfoA.f91600d;
        if (j16 > 0) {
            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
            r0.i().t(j16);
            m2.j("MicroMsg.GameSilentDownloader", "remove download task, appid:%s", fileDownloadTaskInfoA.f91605i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r13) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.silent_download.c0.b(boolean):void");
    }

    public void c() {
        v vVarCa = ((p1) ((s1) n0.c(s1.class))).Ca();
        vVarCa.getClass();
        Cursor cursorRawQuery = vVarCa.rawQuery(String.format("select * from %s", "GameSilentDownload"), new String[0]);
        ArrayList<n> arrayList = null;
        if (cursorRawQuery == null) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "cursor is null", null);
        } else if (cursorRawQuery.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                n nVar = new n();
                nVar.convertFrom(cursorRawQuery);
                arrayList2.add(nVar);
            } while (cursorRawQuery.moveToNext());
            cursorRawQuery.close();
            m2.j("MicroMsg.GameSilentDownloadStorage", "getDownloadInfoList size:%s", Integer.valueOf(arrayList2.size()));
            arrayList = arrayList2;
        } else {
            cursorRawQuery.close();
            m2.j("MicroMsg.GameSilentDownloadStorage", "getDownloadInfoList no record", null);
        }
        if (x8.L0(arrayList)) {
            return;
        }
        for (n nVar2 : arrayList) {
            if (nVar2 != null) {
                if (nVar2.field_expireTime <= x8.i1()) {
                    m2.j("MicroMsg.GameSilentDownloader", "pauseDownload, task expire time, appId:%s", nVar2.field_appId);
                    u.d(nVar2.field_appId);
                    a(nVar2.field_appId);
                } else {
                    FileDownloadTaskInfo fileDownloadTaskInfoA = k.a(nVar2.field_appId);
                    if (fileDownloadTaskInfoA != null) {
                        long j16 = fileDownloadTaskInfoA.f91600d;
                        if (j16 > 0 && fileDownloadTaskInfoA.f91602f == 1) {
                            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                            r0.i().f91769g = true;
                            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                            m2.j("MicroMsg.GameSilentDownloader", "pauseDownload, appid:%s, ret:%b", fileDownloadTaskInfoA.f91605i, Boolean.valueOf(r0.i().o(j16)));
                        }
                    }
                }
            }
        }
    }
}
