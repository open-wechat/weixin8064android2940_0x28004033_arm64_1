package com.tencent.mm.plugin.appbrand.appusage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDiskIOException;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.CursorWindowAllocationException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes4.dex */
public class z2 extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f72257e = {ht4.l0.getCreateSQLs(gl.h0.f249788r, "AppBrandTaskRecentApp")};

    /* renamed from: d */
    public final ht4.i0 f72258d;

    public z2(ht4.i0 i0Var) {
        super(i0Var, gl.h0.f249788r, "AppBrandTaskRecentApp", gl.h0.f249782i);
        this.f72258d = i0Var;
    }

    public ArrayList G0(int i16, int i17, int i18) {
        String str;
        String[] strArr;
        ArrayList arrayList;
        LocalUsageInfo localUsageInfoX0;
        if (i18 != Integer.MAX_VALUE) {
            String str2 = String.format(Locale.US, "%s=?", "versionType");
            strArr = new String[]{String.valueOf(i18)};
            str = str2;
        } else {
            str = null;
            strArr = null;
        }
        Cursor cursorL = this.f72258d.l("AppBrandTaskRecentApp", new String[]{gl.d4.COL_USERNAME, "versionType", gl.d4.COL_UPDATETIME}, str, strArr, null, null, String.format(Locale.US, " %s desc limit %d offset %d", gl.d4.COL_UPDATETIME, Integer.valueOf(i16), Integer.valueOf(i17)));
        try {
            if (cursorL == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskRecentAppStorage", "task is empty", null);
                return new ArrayList();
            }
            try {
                if (cursorL.moveToFirst()) {
                    LinkedList linkedList = new LinkedList();
                    y2 y2Var = new y2();
                    do {
                        y2Var.convertFrom(cursorL);
                        if (!x8.K0(y2Var.field_username) && (localUsageInfoX0 = x0(y2Var)) != null) {
                            linkedList.add(localUsageInfoX0);
                        }
                    } while (cursorL.moveToNext());
                    ArrayList arrayList2 = new ArrayList(linkedList.size());
                    arrayList2.addAll(linkedList);
                    arrayList = arrayList2;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskRecentAppStorage", "empty cursor", null);
                    arrayList = new ArrayList();
                }
                cursorL.close();
                return arrayList;
            } catch (SQLiteDiskIOException | CursorWindowAllocationException | com.tencent.wcdb.database.SQLiteDiskIOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandTaskRecentAppStorage", "convertToTaskList e=%s", e16);
                return new ArrayList(0);
            }
        } finally {
            cursorL.close();
        }
    }

    public boolean O0(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskRecentAppStorage", "remove username:%s, versionType:%d", str, Integer.valueOf(i16));
        if (x8.K0(str)) {
            return false;
        }
        y2 y2Var = new y2();
        y2Var.field_recordId = String.format(Locale.US, "%s_%d", str, Integer.valueOf(i16)).hashCode();
        y2Var.field_username = str;
        y2Var.field_versionType = i16;
        if (!delete((ht4.f0) y2Var, false, new String[0])) {
            return true;
        }
        boolean z16 = super.get(y2Var, new String[0]);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskRecentAppStorage", "do delete recent task Record cgi, listCount:%d", Integer.valueOf(getCount()));
            doNotify("single", 5, null);
        }
        return !z16;
    }

    public final LocalUsageInfo x0(y2 y2Var) {
        long j16;
        long j17;
        h21.s3 s3VarPa = h9.Pa();
        if (s3VarPa == null || !s3VarPa.O0()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandTaskRecentAppStorage", "convertLocalUsageInfo invalid storage with username(%s)", y2Var.field_username);
            return null;
        }
        h21.b5 b5VarG1 = s3VarPa.G1(y2Var.field_username, "appId", "nickname", "shortNickname", "smallHeadURL", "appInfo", "versionInfo", "dynamicInfo");
        if (b5VarG1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskRecentAppStorage", "field_nickname:%s, field_shortNickname:%s, updateTime:%d", b5VarG1.field_nickname, b5VarG1.field_shortNickname, Long.valueOf(y2Var.field_updateTime));
        }
        int i16 = 0;
        if (b5VarG1 != null) {
            try {
                i16 = b5VarG1.F0().f73023d;
            } catch (NullPointerException unused) {
            }
        }
        int i17 = i16;
        long j18 = 0;
        if (b5VarG1 == null) {
            j17 = 0;
        } else {
            try {
                j17 = b5VarG1.D0().f258288a;
            } catch (NullPointerException unused2) {
                j16 = 0;
            }
        }
        j16 = j17;
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(y2Var.field_versionType) && b5VarG1 != null) {
            try {
                j18 = b5VarG1.D0().f258289b;
            } catch (NullPointerException unused3) {
            }
        }
        return new LocalUsageInfo(y2Var.field_username, b5VarG1 == null ? "" : b5VarG1.field_appId, y2Var.field_versionType, i17, b5VarG1 == null ? "" : b5VarG1.field_nickname, b5VarG1 == null ? "" : b5VarG1.field_shortNickname, b5VarG1 == null ? "" : b5VarG1.field_smallHeadURL, false, j16, j18, false, "");
    }
}
