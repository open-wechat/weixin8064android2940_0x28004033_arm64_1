package com.tencent.mm.plugin.appbrand.appstorage;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes2.dex */
public class j extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f71836e = {ht4.l0.getCreateSQLs(i.f71797p, "AppBrandIdentifierInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f71837d;

    public j(ht4.i0 i0Var) {
        super(i0Var, i.f71797p, "AppBrandIdentifierInfo", null);
        this.f71837d = i0Var;
    }

    public String G0(String str) {
        Cursor cursorL = this.f71837d.l("AppBrandIdentifierInfo", new String[]{"appId"}, "username=?", new String[]{str}, null, null, null);
        String string = (cursorL == null || !cursorL.moveToFirst()) ? "" : cursorL.getString(0);
        if (cursorL != null) {
            cursorL.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandIdentifierInfoStorage", "queryAppId: appId = [%s], userName = [%s]", string, str);
        return string;
    }

    public String O0(String str) {
        Cursor cursorL = this.f71837d.l("AppBrandIdentifierInfo", new String[]{d4.COL_USERNAME}, "appId=?", new String[]{str}, null, null, null);
        String string = (cursorL == null || !cursorL.moveToFirst()) ? "" : cursorL.getString(0);
        if (cursorL != null) {
            cursorL.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandIdentifierInfoStorage", "queryAppId: appId = [%s], userName = [%s]", str, string);
        return string;
    }

    public boolean x0(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            i iVar = new i();
            iVar.field_appId = str;
            iVar.field_username = str2;
            return insert(iVar);
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandIdentifierInfoStorage", "addIdentifierInfo: appId = [%s], userName = [%s], cost:%d", str, str2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }
}
