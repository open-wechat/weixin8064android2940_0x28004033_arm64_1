package com.tencent.mm.plugin.appbrand.appusage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDiskIOException;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.w9;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.CursorWindowAllocationException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class f3 extends ht4.q0 {

    /* renamed from: g */
    public static final String[] f72024g = {ht4.l0.getCreateSQLs(c3.B, "AppBrandLauncherLayoutItem")};

    /* renamed from: d */
    public final d3 f72025d;

    /* renamed from: e */
    public final ht4.i0 f72026e;

    /* renamed from: f */
    public final e3 f72027f = new e3(this, null);

    public f3(ht4.i0 i0Var) {
        this.f72026e = i0Var;
        this.f72025d = new d3(i0Var);
    }

    public static ArrayList S0(Cursor cursor) {
        ArrayList arrayList;
        AppBrandRecentTaskInfo appBrandRecentTaskInfoB;
        try {
            if (cursor == null) {
                return new ArrayList();
            }
            try {
                if (cursor.moveToFirst()) {
                    LinkedList linkedList = new LinkedList();
                    c3 c3Var = new c3();
                    do {
                        c3Var.convertFrom(cursor);
                        if (!x8.K0(c3Var.field_brandId) && (appBrandRecentTaskInfoB = h21.q3.b(String.valueOf(c3Var.field_recordId), c3Var.field_brandId, c3Var.field_versionType, c3Var.field_updateTime, c3Var.field_usedInThirdPartyAppRecently, c3Var.field_thirdPartyAppUsingDesc)) != null) {
                            appBrandRecentTaskInfoB.f71959i = c3Var.field_appPath;
                            linkedList.add(appBrandRecentTaskInfoB);
                        }
                    } while (cursor.moveToNext());
                    arrayList = new ArrayList(linkedList.size());
                    arrayList.addAll(linkedList);
                } else {
                    arrayList = new ArrayList();
                }
                return arrayList;
            } catch (SQLiteDiskIOException | CursorWindowAllocationException | com.tencent.wcdb.database.SQLiteDiskIOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUsageStorage", "obtainHistoryList e=%s", e16);
                return new ArrayList(0);
            }
        } finally {
            cursor.close();
        }
    }

    public static int t0(String str, int i16, int i17) {
        return String.format(Locale.US, "%s|%d|%d", str, Integer.valueOf(i16), Integer.valueOf(i17)).hashCode();
    }

    public List G0(String str) {
        LinkedList linkedList = new LinkedList();
        if (!x8.K0(str)) {
            Cursor cursorL = this.f72026e.l("AppBrandLauncherLayoutItem", new String[]{"recordId"}, String.format(Locale.US, "%s=? and %s=?", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "brandId"), new String[]{String.valueOf(2), str}, null, null, null);
            if (cursorL == null) {
                return null;
            }
            if (cursorL.moveToFirst()) {
                do {
                    linkedList.add("" + cursorL.getInt(cursorL.getColumnIndex("recordId")));
                } while (cursorL.moveToNext());
            }
            cursorL.close();
        }
        return linkedList;
    }

    public boolean O0(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorA = this.f72026e.a(String.format("select count(*) from %s where %s=?", "AppBrandLauncherLayoutItem", "recordId"), new String[]{String.valueOf(t0(str, i16, 2))}, 2);
        if (cursorA == null || cursorA.isClosed()) {
            return false;
        }
        try {
            if (cursorA.moveToFirst()) {
                return cursorA.getInt(0) > 0;
            }
            return false;
        } finally {
            cursorA.close();
        }
    }

    public final boolean R0(c3 c3Var) {
        if (c3Var == null || x8.K0(c3Var.field_brandId)) {
            return false;
        }
        long jC = this.f72026e.c("AppBrandLauncherLayoutItem", "", c3Var.convertTo());
        return jC > 0 || jC == ((long) c3Var.field_recordId);
    }

    @Override // ht4.q0, ht4.j0
    public void add(ht4.o0 o0Var) {
        add("MicroMsg.AppBrandUsageStorage.WORKER", o0Var);
    }

    public boolean d1(String str, int i16) {
        return e1(str, i16, 1);
    }

    public boolean e0(String str, int i16, boolean z16, int i17, int i18, String str2, boolean z17) {
        boolean zQ0 = q0(str, i16, 2, true, z16, i17, i18, str2);
        if (zQ0) {
            r0.f(true, !z17, str2);
        }
        return zQ0;
    }

    public boolean e1(String str, int i16, int i17) {
        boolean z16;
        if (x8.K0(str)) {
            z16 = false;
        } else {
            boolean z17 = this.f72026e.delete("AppBrandLauncherLayoutItem", String.format(Locale.US, "%s=?", "recordId"), new String[]{String.valueOf(t0(str, i16, 2))}) > 0;
            if (z17) {
                h1 h1Var = (h1) h9.Ma(h1.class);
                g1 g1Var = g1.USAGE_LIST;
                h1Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLocalUsageStorage", "removeUsage, username %s, type %d, scene %s", str, Integer.valueOf(i16), g1Var);
                if (!x8.K0(str)) {
                    f1 f1Var = new f1();
                    f1Var.field_username = str;
                    f1Var.field_versionType = i16;
                    if (h1Var.delete(f1Var, false, f1.f72021r)) {
                        h1Var.doNotify("single", 5, null);
                    }
                }
            }
            z16 = z17;
        }
        if (z16) {
            new n3(1001, false, i16, 2, 2, str, i17, null).j();
            doNotify("single", 5, String.valueOf(t0(str, i16, 2)));
            ((z2) h9.Ma(z2.class)).O0(str, i16);
        }
        return z16;
    }

    public Cursor g1(String[] strArr, int i16, int i17, int i18) {
        String str;
        String[] strArr2;
        if (i18 == Integer.MAX_VALUE) {
            str = String.format(Locale.US, "%s=? order by %s desc limit %d offset %d", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, gl.d4.COL_UPDATETIME, Integer.valueOf(i16), Integer.valueOf(i17));
            strArr2 = new String[]{String.valueOf(2)};
        } else {
            str = String.format(Locale.US, "%s=? and %s=? order by %s desc limit %d offset %d", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "versionType", gl.d4.COL_UPDATETIME, Integer.valueOf(i16), Integer.valueOf(i17));
            strArr2 = new String[]{String.valueOf(2), String.valueOf(i18)};
        }
        return this.f72026e.l("AppBrandLauncherLayoutItem", strArr, str, strArr2, null, null, null);
    }

    public final boolean q0(String str, int i16, int i17, boolean z16, boolean z17, int i18, int i19, String str2) {
        boolean z18;
        boolean z19;
        int iX0;
        Cursor cursorG1;
        com.tencent.mm.plugin.appbrand.appcache.s5 s5Var;
        if (x8.K0(str) || 999 == i16) {
            return false;
        }
        Locale locale = Locale.US;
        Cursor cursorJ = this.f72026e.j(String.format(locale, "select max(%s) from %s where %s=?", gl.d4.COL_UPDATETIME, "AppBrandLauncherLayoutItem", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), new String[]{String.valueOf(i17)});
        if (cursorJ != null) {
            j = cursorJ.moveToFirst() ? cursorJ.getLong(0) : 0L;
            cursorJ.close();
        }
        long jMax = Math.max(j + 1, x8.i1());
        int iT0 = t0(str, i16, i17);
        ContentValues contentValues = new ContentValues(1);
        contentValues.put(gl.d4.COL_UPDATETIME, Long.valueOf(jMax));
        contentValues.put("usedInThirdPartyAppRecently", Boolean.FALSE);
        contentValues.put("thirdPartyAppUsingDesc", "");
        boolean z26 = this.f72026e.e("AppBrandLauncherLayoutItem", contentValues, String.format(locale, "%s=?", "recordId"), new String[]{String.valueOf(iT0)}) > 0;
        if (z26) {
            doNotify("single", 3, String.valueOf(iT0));
        }
        if (z26) {
            z18 = false;
            z19 = true;
        } else {
            c3 c3Var = new c3();
            c3Var.field_updateTime = jMax;
            c3Var.field_scene = i17;
            c3Var.field_brandId = str;
            c3Var.field_versionType = i16;
            boolean zR0 = R0(c3Var);
            if (zR0) {
                doNotify("single", 2, String.valueOf(iT0));
            }
            z19 = zR0;
            z18 = z19;
        }
        if (z19 && z16) {
            Pair pairX0 = ((q11.b) h9.Ma(q11.b.class)).x0(gl.d4.COL_USERNAME, str, 3, i18);
            if (((Boolean) pairX0.first).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUsageStorage", "addRecord, addOk TRUE, cgi blocked by username(%s), scene(%d)", str, Integer.valueOf(i18));
                o11.f.INSTANCE.b(((Integer) pairX0.second).intValue(), 165);
            } else {
                new n3(i18, z17, i16, 2, 1, str, i19, str2).j();
            }
        }
        if (z19 && !x8.K0(str)) {
            String strD = h21.q3.d(str);
            if (!x8.K0(strD) && (s5Var = (com.tencent.mm.plugin.appbrand.appcache.s5) h9.Ma(com.tencent.mm.plugin.appbrand.appcache.s5.class)) != null) {
                synchronized (com.tencent.mm.plugin.appbrand.appcache.l5.f71251a) {
                    com.tencent.mm.plugin.appbrand.appcache.r5 r5Var = new com.tencent.mm.plugin.appbrand.appcache.r5();
                    r5Var.field_appId = strD;
                    r5Var.field_type = i16;
                    String[] strArr = com.tencent.mm.plugin.appbrand.appcache.r5.f71539t;
                    if (s5Var.get(r5Var, strArr)) {
                        r5Var.field_hit++;
                        r5Var.field_hitTimeMS = System.currentTimeMillis();
                        s5Var.update(r5Var, strArr);
                    } else {
                        r5Var.field_hit = 1;
                        r5Var.field_hitTimeMS = System.currentTimeMillis();
                        s5Var.insert(r5Var);
                    }
                }
            }
        }
        if (z18 && (iX0 = x0()) > 10000 && (cursorG1 = g1(new String[]{"recordId", "brandId", "versionType"}, Integer.MAX_VALUE, 10000, Integer.MAX_VALUE)) != null) {
            LinkedList linkedList = new LinkedList();
            int i26 = iX0 - 10000;
            ArrayList arrayList = new ArrayList(i26);
            ArrayList arrayList2 = new ArrayList(i26);
            if (cursorG1.moveToFirst()) {
                do {
                    linkedList.add(String.valueOf(cursorG1.getInt(0)));
                    arrayList.add(cursorG1.getString(1));
                    arrayList2.add(Integer.valueOf(cursorG1.getInt(2)));
                } while (cursorG1.moveToNext());
            }
            cursorG1.close();
            if (!x8.L0(linkedList)) {
                long id6 = Thread.currentThread().getId();
                ht4.i0 i0Var = this.f72026e;
                long jB = i0Var.b(id6);
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    i0Var.delete("AppBrandLauncherLayoutItem", String.format(Locale.US, "%s=?", "recordId"), new String[]{(String) it.next()});
                }
                i0Var.h(jB);
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i27 = 0; i27 < arrayList.size(); i27++) {
                    String strD2 = h21.q3.d((String) arrayList.get(i27));
                    if (!x8.K0(strD2)) {
                        arrayList3.add(strD2);
                        arrayList4.add((Integer) arrayList2.get(i27));
                    }
                }
                if (h9.ga() != null) {
                    z9 z9VarGa = h9.ga();
                    z9VarGa.getClass();
                    if (arrayList3.size() > 0 && arrayList4.size() > 0 && arrayList3.size() == arrayList4.size()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "batchDeleteAppPkg, size %d", Integer.valueOf(arrayList3.size()));
                        z9VarGa.t(new w9(z9VarGa, arrayList3, arrayList4));
                    }
                }
                doNotify("batch", 5, linkedList);
            }
        }
        if (z19 && 2 == i17) {
            ((h1) h9.Ma(h1.class)).x0(str, i16, g1.USAGE_LIST);
        }
        return z19;
    }

    public boolean s0(String str, int i16) {
        boolean z16 = false;
        if (!x8.K0(str)) {
            Cursor cursorJ = this.f72026e.j(String.format(Locale.US, "select count(*) from %s where %s=? and %s=? and %s=?", "AppBrandLauncherLayoutItem", "brandId", "versionType", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), new String[]{str, String.valueOf(i16), String.valueOf(2)});
            if (cursorJ != null) {
                if (cursorJ.moveToFirst() && cursorJ.getInt(0) > 0) {
                    z16 = true;
                }
                cursorJ.close();
            }
        }
        return z16;
    }

    public int x0() {
        Cursor cursorJ = this.f72026e.j(String.format(Locale.US, "select count(*) from %s where %s=?", "AppBrandLauncherLayoutItem", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), new String[]{String.valueOf(2)});
        if (cursorJ != null) {
            i = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
            cursorJ.close();
        }
        return i;
    }
}
