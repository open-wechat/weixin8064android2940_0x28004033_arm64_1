package com.tencent.mm.plugin.game.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f132039d;

    public t(LinkedList linkedList) {
        this.f132039d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f132039d.iterator();
        while (it.hasNext()) {
            Iterator it5 = s.a(((u) it.next()).f131999a.optJSONArray("items")).iterator();
            while (it5.hasNext()) {
                b bVar = (b) it5.next();
                if (!x8.K0(bVar.field_appId)) {
                    linkedList.add(bVar.field_appId);
                }
            }
        }
        boolean z16 = aw2.f.f10092a;
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        Cursor cursorRawQuery = qd3.p.sa().rawQuery("select * from AppInfo where appType like '%1,%'", new String[0]);
        if (cursorRawQuery == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getGameApp : cursor is null", null);
            cursorRawQuery = null;
        }
        LinkedList linkedList2 = new LinkedList();
        if (cursorRawQuery == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterUtil", "getGameAppInfo failed: curosr is null", null);
        } else {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
                    mVar.convertFrom(cursorRawQuery);
                    linkedList2.add(mVar);
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
        Iterator it6 = linkedList2.iterator();
        while (it6.hasNext()) {
            com.tencent.mm.pluginsdk.model.app.m mVar2 = (com.tencent.mm.pluginsdk.model.app.m) it6.next();
            if (!linkedList.contains(mVar2.field_appId)) {
                ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
                qd3.p.sa().delete(mVar2, new String[0]);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDataSearchGameList", "delete appid : " + mVar2.field_appId, null);
            }
        }
    }
}
