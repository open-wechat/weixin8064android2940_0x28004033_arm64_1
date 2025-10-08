package com.tencent.mm.model.newabtest;

import android.database.Cursor;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import rg0.j1;
import wq4.yz2;
import wq4.zh0;
import wq4.zz2;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f66293a;

    public static void a() {
        j1.u().d().i(true);
    }

    public static void b(int i16) {
        j1.u().d().x(y2.USERINFO_ABTEST_UPDATE_TIME_INTERVAL_INT, Integer.valueOf(i16 == 0 ? 86400 : (i16 < 3600 || i16 > 129600) ? new Random().nextInt(126000) + 3600 : 0));
    }

    public static void c() {
        j1.u().d().x(y2.USERINFO_ABTEST_LAST_UPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis() / 1000));
    }

    public static void d() {
        f66293a = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yz2();
        lVar.f66575b = new zz2();
        lVar.f66576c = "/cgi-bin/mmux-bin/getabtest";
        lVar.f66577d = 1801;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        yz2 yz2Var = (yz2) oVarA.f66620a.f66594a;
        Integer num = (Integer) j1.u().d().m(y2.USERINFO_ABTEST_SERVER_TIMESTAMP_INT, null);
        yz2Var.f415658d = num == null ? 0 : num.intValue();
        com.tencent.mm.storage.e eVarDa = a0.da();
        eVarDa.getClass();
        LinkedList linkedList = new LinkedList();
        Cursor all = eVarDa.getAll();
        if (all != null && all.moveToFirst()) {
            com.tencent.mm.storage.c cVar = new com.tencent.mm.storage.c();
            do {
                cVar.convertFrom(all);
                zh0 zh0Var = new zh0();
                try {
                    zh0Var.f416016d = x8.O(cVar.field_expId, 0);
                } catch (Exception unused) {
                    m2.e("MicroMsg.ABTestStorage", "expId parse failed, %s", cVar.field_expId);
                }
                zh0Var.f416017e = cVar.field_prioritylevel;
                linkedList.add(zh0Var);
            } while (all.moveToNext());
            all.close();
        }
        yz2Var.f415659e = linkedList;
        com.tencent.mm.storage.b bVarAa = a0.aa();
        bVarAa.getClass();
        LinkedList linkedList2 = new LinkedList();
        Cursor all2 = bVarAa.getAll();
        if (all2 != null) {
            if (all2.moveToFirst()) {
                com.tencent.mm.storage.a aVar = new com.tencent.mm.storage.a();
                do {
                    aVar.convertFrom(all2);
                    zh0 zh0Var2 = new zh0();
                    try {
                        zh0Var2.f416016d = x8.O(aVar.field_expId, 0);
                    } catch (Exception unused2) {
                        m2.e("MicroMsg.ABTestInfoStorage", "expId parse failed, %s", aVar.field_expId);
                    }
                    zh0Var2.f416017e = aVar.field_prioritylevel;
                    linkedList2.add(zh0Var2);
                } while (all2.moveToNext());
                all2.close();
            } else {
                all2.close();
            }
        }
        linkedList.addAll(linkedList2);
        Object[] objArr = new Object[1];
        Iterator it = yz2Var.f415659e.iterator();
        String str = "";
        while (it.hasNext()) {
            zh0 zh0Var3 = (zh0) it.next();
            str = str + zh0Var3.f416016d + ":" + zh0Var3.f416017e + "|";
        }
        objArr[0] = str;
        m2.j("MicroMsg.ABTestUpdater", "update abtest: %s", objArr);
        c3.d(oVarA, new c(), true);
    }

    public static void e() {
        if (!j1.a()) {
            m2.j("MicroMsg.ABTestUpdater", "UpdateWithoutIntervalLimit aborted, Account not ready.", null);
        } else if (f66293a) {
            m2.j("MicroMsg.ABTestUpdater", "UpdateWithoutIntervalLimit, Already Updating", null);
        } else {
            m2.j("MicroMsg.ABTestUpdater", "UpdateWithoutIntervalLimit, before do update", null);
            d();
        }
    }
}
