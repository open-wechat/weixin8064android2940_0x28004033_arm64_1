package com.tencent.mm.plugin.appbrand.appusage;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import wq4.d17;
import wq4.db5;
import wq4.w20;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public class m0 extends bv4.w implements z5 {
    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        add(o0Var, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.z5
    public List m0(int i16) {
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorageExport", "query count:%d", Integer.valueOf(i16));
        l0 l0Var = (l0) h9.Ma(l0.class);
        l0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "query", null);
        Cursor cursorL = l0Var.f72095d.l("AppBrandCommonUseApp", new String[]{gl.d4.COL_USERNAME, "versionType", "commonUseInfo", gl.d4.COL_UPDATETIME, "saveIndex", "appPath"}, null, null, null, null, String.format(Locale.US, " %s asc ", "saveIndex"));
        if (cursorL == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        w20 w20VarB = j0.b();
        j0.g(w20VarB);
        if (cursorL.moveToFirst()) {
            do {
                g0 g0Var = new g0();
                g0Var.convertFrom(cursorL);
                AppBrandRecentTaskInfo appBrandRecentTaskInfoB = h21.q3.b(l0Var.G0(g0Var.field_username, g0Var.field_versionType), g0Var.field_username, g0Var.field_versionType, -1L, false, "");
                appBrandRecentTaskInfoB.f71959i = g0Var.field_appPath;
                if (g0Var.field_commonUseInfo != null) {
                    try {
                        d17 d17Var = (d17) new d17().parseFrom(g0Var.field_commonUseInfo);
                        if (x8.K0(appBrandRecentTaskInfoB.f71955e) && x8.K0(appBrandRecentTaskInfoB.f71960m) && x8.K0(appBrandRecentTaskInfoB.f71961n) && !x8.K0(d17Var.f396972g) && !x8.K0(d17Var.f396973h) && !x8.K0(d17Var.f396974i)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "reset commonUseAppInfo", null);
                            appBrandRecentTaskInfoB = l0Var.O0(g0Var, d17Var);
                            appBrandRecentTaskInfoB.f71959i = g0Var.field_appPath;
                        }
                        if (!x8.K0(d17Var.f396972g) && !x8.K0(d17Var.f396973h) && !x8.K0(d17Var.f396974i)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "wxaCommUseInfo appid:%s, app_nick_name:%s, app_icon_url:%s", d17Var.f396972g, d17Var.f396973h, d17Var.f396974i);
                        }
                        int i17 = d17Var.f396969d;
                        if (w20VarB != null) {
                            LinkedList linkedList2 = w20VarB.f413084d;
                            if (!x8.L0(linkedList2)) {
                                Iterator it = linkedList2.iterator();
                                while (it.hasNext()) {
                                    db5 db5Var = (db5) it.next();
                                    if (db5Var.f397269d == i17) {
                                        str = db5Var.f397270e;
                                        break;
                                    }
                                }
                            }
                            str = "";
                            appBrandRecentTaskInfoB.f71967t = str;
                            AppBrandCommUseInfo appBrandCommUseInfo = new AppBrandCommUseInfo();
                            appBrandCommUseInfo.f71930d = d17Var.f396969d;
                            appBrandCommUseInfo.f71931e = d17Var.f396970e;
                            appBrandCommUseInfo.f71932f = d17Var.f396971f;
                            appBrandRecentTaskInfoB.f71968u = appBrandCommUseInfo;
                        } else {
                            str = "";
                            appBrandRecentTaskInfoB.f71967t = str;
                            AppBrandCommUseInfo appBrandCommUseInfo2 = new AppBrandCommUseInfo();
                            appBrandCommUseInfo2.f71930d = d17Var.f396969d;
                            appBrandCommUseInfo2.f71931e = d17Var.f396970e;
                            appBrandCommUseInfo2.f71932f = d17Var.f396971f;
                            appBrandRecentTaskInfoB.f71968u = appBrandCommUseInfo2;
                        }
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandCommonUsedAppStorage", e16, "", new Object[0]);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "username:%s, commUseReferLabel:%s", g0Var.field_username, appBrandRecentTaskInfoB.f71967t);
                linkedList.add(appBrandRecentTaskInfoB);
            } while (cursorL.moveToNext());
        }
        cursorL.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "tmpList\uff1a%d", Integer.valueOf(linkedList.size()));
        return linkedList;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.z5
    public boolean p0(String str, int i16) {
        return ((l0) h9.Ma(l0.class)).R0(str, i16);
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var, Looper looper) {
        if (h9.Ma(l0.class) != null) {
            ((l0) h9.Ma(l0.class)).add(o0Var, looper);
        }
    }
}
