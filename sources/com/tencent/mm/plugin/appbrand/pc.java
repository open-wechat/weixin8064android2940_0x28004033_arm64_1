package com.tencent.mm.plugin.appbrand;

import android.database.Cursor;
import com.tencent.xwebsdk.BuildConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class pc {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f82223a = new AtomicBoolean();

    public final void a(HashMap map, List list) throws InterruptedException {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.plugin.appbrand.page.lb.f81744c.c());
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.l();
            return;
        }
        com.tencent.mm.vfs.r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE != null) {
            if (!(r6VarArrE.length == 0)) {
                HashMap map2 = new HashMap();
                c();
                for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrE) {
                    String name = r6Var2.getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    String strQuote = Pattern.quote("-");
                    kotlin.jvm.internal.o.f(strQuote, "quote(...)");
                    String[] strArr = (String[]) wk5.n0.b0(name, new String[]{strQuote}, false, 0, 6, null).toArray(new String[0]);
                    if (strArr == null || strArr.length < 2) {
                        com.tencent.mm.vfs.w6.h(r6Var2.o());
                        com.tencent.mm.vfs.w6.g(r6Var2.o(), true);
                    } else {
                        c();
                        String str = strArr[0];
                        if (kotlin.jvm.internal.o.b(BuildConfig.INSTALL_TYPE, str)) {
                            str = "@LibraryAppId";
                        }
                        if (list.contains(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCalculateLogic", "calculateExpiredWebViewCodeCache, exclude appId: " + str, null);
                        } else {
                            int iO = com.tencent.mm.sdk.platformtools.x8.O(ym5.l.s(strArr[1], 1), 0);
                            int[] iArrO = (int[]) map2.get(str);
                            if (iArrO == null) {
                                iArrO = com.tencent.mm.plugin.appbrand.appcache.y6.f71673a.g(str) ? com.tencent.mm.plugin.appbrand.appcache.h7.f71173a.o(true) : com.tencent.mm.plugin.appbrand.app.h9.ga().B(str);
                                if (iArrO == null) {
                                    iArrO = new int[]{0};
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCalculateLogic", "calculateExpiredWebViewCodeCache, select_versionArray(%s), get(%s)", str, ym5.a.c(iArrO, "-1"));
                                map2.put(str, iArrO);
                            }
                            if (!ym5.a.a(iArrO, iO)) {
                                e(map, str, r6Var2.o());
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCalculateLogic", "calculateExpiredWebViewCodeCache, file(%s) deleted", r6Var2.o());
                            }
                        }
                    }
                }
                return;
            }
        }
        r6Var.l();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.HashMap r13, java.util.List r14) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.pc.b(java.util.HashMap, java.util.List):void");
    }

    public final void c() throws InterruptedException {
        if (this.f82223a.get()) {
            throw new InterruptedException();
        }
    }

    public final List d() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.plugin.appbrand.appusage.d2 d2Var = (com.tencent.mm.plugin.appbrand.appusage.d2) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
        if (d2Var != null) {
            ArrayList arrayList2 = new ArrayList();
            Cursor cursorRawQuery = d2Var.rawQuery("select appId from AppBrandMessInfoRecord where wechatPluginApp > 0 or appServiceType = 7", new String[0]);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            arrayList2.add(cursorRawQuery.getString(0));
                        } while (cursorRawQuery.moveToNext());
                    }
                    ai5.b.a(cursorRawQuery, null);
                } finally {
                }
            }
            arrayList.addAll(arrayList2);
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.appbrand.service.i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        for (com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1 c1Var : ((com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1) mVarC).aa()) {
            if (c1Var != null) {
                arrayList.add(c1Var.f71383d);
            }
        }
        return arrayList;
    }

    public final void e(HashMap map, String str, String str2) {
        ArrayList arrayList;
        if (str2 == null) {
            return;
        }
        com.tencent.mm.vfs.x1 x1VarN = com.tencent.mm.vfs.w6.n(str2);
        int i16 = x1VarN != null ? (int) x1VarN.f199920d : 0;
        if (!map.containsKey(str) || map.get(str) == null) {
            map.put(str, new sc(str, i16, ph5.c0.d(str2)));
            return;
        }
        sc scVar = (sc) map.get(str);
        if (scVar != null) {
            sc scVar2 = (sc) map.get(str);
            scVar.f83367b = scVar2 != null ? scVar2.f83367b + i16 : 0;
        }
        sc scVar3 = (sc) map.get(str);
        if (scVar3 == null || (arrayList = scVar3.f83368c) == null) {
            return;
        }
        arrayList.add(str2);
    }
}
