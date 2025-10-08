package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public LinkedList f131761b = new LinkedList();

    /* renamed from: a, reason: collision with root package name */
    public LinkedList f131760a = new LinkedList();

    public void a(Context context) {
        LinkedList linkedList = this.f131761b;
        if (linkedList == null) {
            this.f131761b = new LinkedList();
        } else {
            linkedList.clear();
        }
        LinkedList linkedList2 = this.f131760a;
        if (linkedList2 == null) {
            this.f131760a = new LinkedList();
        } else {
            linkedList2.clear();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        Cursor cursorRawQuery = qd3.p.sa().rawQuery("select * from AppInfo where appType like '%1,%'", new String[0]);
        if (cursorRawQuery == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getGameApp : cursor is null", null);
            cursorRawQuery = null;
        }
        if (cursorRawQuery == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameAppCacheService", "getInstalledGame faild: curosr is null", null);
        } else {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
                    mVar.convertFrom(cursorRawQuery);
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    if (com.tencent.mm.pluginsdk.model.app.w.p(context, mVar) && !this.f131760a.contains(mVar.field_appId)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameAppCacheService", "installed game:[%s][%s]", mVar.field_appName, mVar.field_appId);
                        this.f131761b.add(mVar);
                        this.f131760a.add(mVar.field_appId);
                    }
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        Cursor cursorRawQuery2 = gVar.f264692d.rawQuery("select * from FileDownloadInfo where status=3", new String[0]);
        if (cursorRawQuery2 != null) {
            while (cursorRawQuery2.moveToNext()) {
                gl.p3 p3Var = new gl.p3();
                p3Var.convertFrom(cursorRawQuery2);
                if (!x8.K0(p3Var.field_appId) && p3Var.field_appId.startsWith("wx") && p3Var.field_status == 3 && w6.k(p3Var.field_filePath) && !arrayList.contains(p3Var.field_appId)) {
                    arrayList.add(p3Var.field_appId);
                }
            }
            cursorRawQuery2.close();
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!x8.K0(str) && !this.f131760a.contains(str)) {
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
                    if (mVarI != null && !this.f131761b.contains(mVarI)) {
                        this.f131761b.add(mVarI);
                        this.f131760a.add(str);
                    }
                }
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameAppCacheService", "Init time: %d, %d, %d", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis));
    }
}
