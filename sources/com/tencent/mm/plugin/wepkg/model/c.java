package com.tencent.mm.plugin.wepkg.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f178183d;

    public c(d dVar) {
        this.f178183d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        r6[] r6VarArrE;
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        List<WepkgVersion> list = wepkgCrossProcessTask.f178129m;
        boolean zL0 = x8.L0(list);
        d dVar = this.f178183d;
        if (zL0) {
            m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "no need to clean wepkg", null);
        } else {
            m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "need to clean list.size:%s", Integer.valueOf(list.size()));
            for (WepkgVersion wepkgVersion : list) {
                if (wepkgVersion != null) {
                    dVar.f178194a.g(wepkgVersion.f178158d, 2, 8);
                }
            }
        }
        m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "start clean dirty wepkg", null);
        i iVar = dVar.f178194a;
        iVar.getClass();
        r6 r6Var = new r6(l.c());
        if (r6Var.m() && r6Var.w() && (r6VarArrE = r6Var.E()) != null && r6VarArrE.length != 0) {
            for (r6 r6Var2 : r6VarArrE) {
                if (r6Var2 != null) {
                    iVar.g(r6Var2.getName(), 3, 9);
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = dVar.f178194a.b(new r6(l.c()));
        m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "local wepkg size: %d, cost time: %d", Long.valueOf(jB), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        dm4.f fVarS0 = dm4.f.S0();
        if (fVarS0.f215009d) {
            Cursor cursorRawQuery = fVarS0.rawQuery(String.format("select %s from %s order by %s asc", "pkgId", "WepkgVersion", "accessTime"), new String[0]);
            arrayList = new ArrayList();
            if (cursorRawQuery != null) {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        String string = cursorRawQuery.getString(0);
                        if (!x8.K0(string)) {
                            arrayList.add(string);
                        }
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                }
            }
        } else {
            arrayList = null;
        }
        if (x8.L0(arrayList)) {
            return;
        }
        while (jB > 209715200 && arrayList.size() > 0) {
            String str = (String) arrayList.remove(0);
            if (!x8.K0(str)) {
                dVar.f178194a.g(str, 2, 10);
                jB = dVar.f178194a.b(new r6(l.c()));
            }
        }
        m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "clean wepkg finish!", null);
    }
}
