package com.tencent.mm.plugin.appbrand.appusage;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import wq4.jj3;
import wq4.kj3;
import wq4.l07;

/* loaded from: classes8.dex */
public enum x2 {
    ;


    /* renamed from: d */
    public static Integer f72236d;

    static {
        TimeUnit.DAYS.toSeconds(1L);
    }

    public static int h() {
        Integer num = f72236d;
        return num != null ? num.intValue() : AppBrandGlobalSystemConfig.b().f72798u;
    }

    public static void i(int i16, int i17, int i18, String str, com.tencent.mm.modelbase.o oVar, Long l16) {
        if (oVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandStarListLogic[collection]", "onResp, NULL CommReqResp", null);
            return;
        }
        if ((((jj3) oVar.f66620a.f66594a).f402434e & 2) == 0) {
            return;
        }
        kj3 kj3Var = (kj3) oVar.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandStarListLogic[collection]", "onResp, errType %d, errCode %d, errMsg %s, ticket %s", Integer.valueOf(i17), Integer.valueOf(i18), str, l16);
        if (i17 == 0 && i18 == 0 && kj3Var != null) {
            if (h9.Ma(w2.class) != null) {
                ((w2) h9.Ma(w2.class)).q0(l07.class, kj3Var.f403181e, l16);
                a3.a(i16, null, kj3Var.f403181e, null);
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_USAGE_RECORD_HAS_FAVORITE_BOOLEAN, Boolean.valueOf((kj3Var.f403183g & 1) > 0));
        }
    }

    public static void j(int i16) {
        LinkedList linkedList;
        f72236d = Integer.valueOf(i16);
        w2 w2Var = (w2) h9.Ma(w2.class);
        Cursor cursorL = w2Var.f72213d.l("AppBrandStarApp", new String[]{"rowid"}, null, null, null, null, String.format(Locale.US, "%s desc limit %d offset %d", "orderSequence", Long.valueOf(Database.DictDefaultMatchValue), Integer.valueOf(h())));
        if (cursorL == null) {
            return;
        }
        if (cursorL.moveToFirst()) {
            linkedList = new LinkedList();
            do {
                linkedList.add(String.valueOf(cursorL.getLong(0)));
            } while (cursorL.moveToNext());
        } else {
            linkedList = null;
        }
        cursorL.close();
        if (x8.L0(linkedList)) {
            return;
        }
        String[] strArr = new String[1];
        long id6 = Thread.currentThread().getId();
        ht4.i0 i0Var = w2Var.f72213d;
        long jB = i0Var.b(id6);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            strArr[0] = (String) it.next();
            i0Var.delete("AppBrandStarApp", "rowid=?", strArr);
        }
        i0Var.h(jB);
        w2Var.doNotify("batch", 5, null);
    }

    public static x2 valueOf(String str) {
        s.e.a(Enum.valueOf(x2.class, str));
        return null;
    }
}
