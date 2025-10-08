package com.tencent.mm.plugin.appbrand.appstorage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class n extends ht4.l0 implements p1 {

    /* renamed from: g */
    public static final String[] f71873g = {ht4.l0.getCreateSQLs(k.f71842t, "AppBrandKVData"), "DROP TABLE IF EXISTS AppBrandStorageKVData;"};

    /* renamed from: d */
    public final ht4.i0 f71874d;

    /* renamed from: e */
    public final di5.l f71875e;

    /* renamed from: f */
    public final di5.p f71876f;

    public n(ht4.i0 i0Var) {
        super(i0Var, k.f71842t, "AppBrandKVData", null);
        this.f71875e = new l(this);
        this.f71876f = new m(this);
        this.f71874d = i0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public int A(String str) {
        int iE1 = 0;
        for (int i16 : z1.f(str, this.f71875e, this.f71876f)) {
            iE1 += e1(i16, str);
        }
        return iE1;
    }

    public final int R0(int i16, String str, int i17) {
        int iMax = Math.max(0, e1(i16, str) + i17);
        k kVar = new k();
        kVar.field_key = S0(i16, str, "@@@TOTAL@DATA@SIZE@@@");
        kVar.field_data = iMax + "";
        super.replace(kVar);
        return iMax;
    }

    public final String S0(int i16, String appId, String key) {
        int i17 = z1.f71927a;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(key, "key");
        return z1.e(i16, appId, key, "++");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public void b(int i16, String str) {
        String str2;
        if (i16 == 0) {
            str2 = str + "__";
        } else {
            str2 = i16 + "__" + str + "__";
        }
        z1.h(str, i16, this.f71875e, this.f71876f);
        this.f71874d.delete("AppBrandKVData", String.format("%s like ? escape ? OR %s=?", "key", "key"), new String[]{str2.replace("_", "\\_") + "%", "\\", S0(i16, str, "@@@TOTAL@DATA@SIZE@@@")});
    }

    public final int d1(String str) {
        Cursor cursorK = this.f71874d.k("AppBrandKVData", new String[]{"size"}, "key = ?", new String[]{str}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            return 0;
        }
        int i16 = cursorK.getInt(0);
        cursorK.close();
        return i16;
    }

    public final int e1(int i16, String str) {
        k kVar = new k();
        kVar.field_key = S0(i16, str, "@@@TOTAL@DATA@SIZE@@@");
        if (super.get(kVar, new String[0])) {
            return x8.O(kVar.field_data, 0);
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 l(int i16, String str, String str2, String str3, String str4) {
        di5.p pVar = this.f71876f;
        di5.l lVar = this.f71875e;
        int iB = z1.b(str2, str3);
        n1 n1Var = n1.NONE;
        n1 n1Var2 = n1.UNKNOWN;
        if (x8.K0(str) || x8.K0(str2)) {
            return n1.MISSING_PARAMS;
        }
        String strE = z1.e(i16, str, str2, "__");
        int iD1 = iB - d1(strE);
        if (e1(i16, str) + iD1 >= z1.g(i16, str)) {
            return n1.QUOTA_REACHED;
        }
        k kVar = new k();
        kVar.field_key = strE;
        kVar.field_data = str3;
        kVar.field_dataType = str4;
        kVar.field_size = iB;
        try {
        } catch (SQLiteException e16) {
            String message = e16.getMessage();
            if (message == null) {
                message = "";
            }
            if (!message.contains("no such table")) {
                throw e16;
            }
            com.tencent.mm.sdk.platformtools.m2.e("AppBrandKVStorage", "set storageId[%d] appId[%s] key[%s], get exception[%s] try create table", Integer.valueOf(i16), str, str2, e16);
            try {
                ht4.e0 e0Var = k.f71842t;
                String tableName = getTableName();
                String tableName2 = getTableName();
                ht4.i0 i0Var = this.f71874d;
                Iterator<String> it = ht4.l0.getUpdateSQLs(e0Var, tableName2, i0Var).iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!i0Var.i(tableName, next)) {
                        com.tencent.mm.sdk.platformtools.m2.e("AppBrandKVStorage", "updateColumnSQLs table failed %s, sql %s", tableName, next);
                        it = it;
                    }
                }
                if (super.replace(kVar)) {
                    z1.a(str, i16, lVar, pVar);
                    R0(i16, str, iD1);
                }
            } catch (SQLiteException e17) {
                String str5 = String.format(Locale.ENGLISH, "set storageId[%d] appId[%s] key[%s], get exception[%s] after retry", Integer.valueOf(i16), str, str2, e16);
                com.tencent.mm.sdk.platformtools.m2.e("AppBrandKVStorage", str5, null);
                throw new SQLiteException(str5, e17);
            }
        }
        if (super.replace(kVar)) {
            z1.a(str, i16, lVar, pVar);
            R0(i16, str, iD1);
        } else {
            n1Var = n1Var2;
        }
        return n1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public Object[] n(int i16, String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return new Object[]{n1.MISSING_PARAMS};
        }
        k kVar = new k();
        kVar.field_key = z1.e(i16, str, str2, "__");
        try {
            return super.get(kVar, new String[0]) ? new Object[]{n1.NONE, kVar.field_data, kVar.field_dataType} : z1.f71928b;
        } catch (SQLiteException e16) {
            String message = e16.getMessage();
            if (message == null) {
                message = "";
            }
            if (message.contains("no such table")) {
                com.tencent.mm.sdk.platformtools.m2.e("AppBrandKVStorage", "get storageId[%d] appId[%s] key[%s], no such table, return RET_GET_NO_SUCH_KEY", Integer.valueOf(i16), str, str2);
                return z1.f71928b;
            }
            if (e16.getClass().getName().endsWith("CursorWindowAllocationException")) {
                return new Object[]{n1.MEMORY_ISSUE};
            }
            throw e16;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 o(int i16, String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return n1.MISSING_PARAMS;
        }
        String strE = z1.e(i16, str, str2, "__");
        int iR0 = R0(i16, str, -d1(strE));
        k kVar = new k();
        kVar.field_key = strE;
        super.delete(kVar, new String[0]);
        if (iR0 <= 0) {
            z1.h(str, i16, this.f71875e, this.f71876f);
        }
        return n1.NONE;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public Object[] p(int i16, String str) {
        String str2;
        if (i16 == 0) {
            str2 = str + "__";
        } else {
            str2 = i16 + "__" + str + "__";
        }
        Cursor cursorK = this.f71874d.k("AppBrandKVData", new String[]{"key"}, "key like ? escape ?", new String[]{str2.replace("_", "\\_") + "%", "\\"}, null, null, null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorK.moveToNext()) {
            arrayList.add(cursorK.getString(0).replace(str2, ""));
        }
        cursorK.close();
        return new Object[]{arrayList, Integer.valueOf(e1(i16, str)), Integer.valueOf(z1.g(i16, str))};
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 r(int i16, String str, List list) {
        return n1.UNKNOWN;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public List x(int i16, String str, List list) {
        return new ArrayList();
    }
}
