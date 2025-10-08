package com.tencent.mm.plugin.appbrand.appusage;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public final class d2 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f72007e;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f72008d;

    static {
        ht4.e0 e0Var = c2.f71997v;
        f72007e = new String[]{ht4.l0.getCreateSQLs(c2.f71997v, "AppBrandMessInfoRecord")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(ht4.i0 mDB) {
        super(mDB, c2.f71997v, "AppBrandMessInfoRecord", null);
        kotlin.jvm.internal.o.g(mDB, "mDB");
        ht4.e0 e0Var = c2.f71997v;
        this.f72008d = mDB;
    }

    public final Map G0() {
        HashMap map = new HashMap();
        String str = String.format(Locale.US, "select %s,%s from %s", Arrays.copyOf(new Object[]{"appId", "lastLaunchTime", "AppBrandMessInfoRecord"}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        String string = cursorRawQuery.getString(0);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        map.put(string, Long.valueOf(cursorRawQuery.getLong(1)));
                    } while (cursorRawQuery.moveToNext());
                }
                ai5.b.a(cursorRawQuery, null);
            } finally {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMessInfoStorage", "appbrand count " + map.size(), null);
        return map;
    }

    public final boolean O0(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (x8.K0(appId)) {
            return false;
        }
        c2 c2Var = new c2();
        c2Var.field_appId = appId;
        return super.delete(c2Var, "appId");
    }

    public final boolean x0() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        String str = String.format(Locale.US, "select attributes.appId from %s as attributes left join %s as messInfo on attributes.appId = messInfo.appId where messInfo.%s is null", Arrays.copyOf(new Object[]{"WxaAttributesTable", getTableName(), "appId"}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(0));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMessInfoStorage", "uninit app service type count " + arrayList.size(), null);
        if (arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMessInfoStorage", "nothing to update", null);
            return false;
        }
        Iterator it = arrayList.iterator();
        boolean zInsert = true;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            h21.b5 b5VarV1 = h9.Pa().v1(str2, "appInfo", "dynamicInfo");
            if (b5VarV1 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMessInfoStorage", "flush mess info for appId: " + str2 + ", but record not found in attributes", null);
            } else {
                c2 c2Var = new c2();
                c2Var.field_appId = str2;
                h21.p4 p4VarD0 = b5VarV1.D0();
                if (p4VarD0 != null) {
                    c2Var.field_wechatPluginApp = p4VarD0.f258292e;
                    c2Var.field_appServiceType = p4VarD0.f258291d;
                }
                c2Var.field_maxFileStorageSize = b5VarV1.E0().f258385a.f73000s;
                zInsert &= insert(c2Var);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMessInfoStorage", "flush app service type cost: %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zInsert;
    }
}
