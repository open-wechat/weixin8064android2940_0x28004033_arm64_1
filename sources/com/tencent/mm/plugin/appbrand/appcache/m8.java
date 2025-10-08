package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class m8 {

    /* renamed from: a, reason: collision with root package name */
    public final i8 f71278a = new i8();

    public static com.tencent.mm.vfs.r6[] b() {
        ArrayList arrayList = new ArrayList();
        f(c(), arrayList);
        return (com.tencent.mm.vfs.r6[]) arrayList.toArray(new com.tencent.mm.vfs.r6[0]);
    }

    public static String c() {
        String strG = vj0.b.g();
        com.tencent.mm.vfs.w6.v(strG);
        return strG;
    }

    public static String d() {
        String strH = rg0.j1.u().h();
        if (!strH.endsWith("/")) {
            strH = strH.concat("/");
        }
        String str = strH + "appbrand/pkg/";
        com.tencent.mm.vfs.w6.v(str);
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(java.lang.String r6) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto Lb
            goto La2
        Lb:
            java.lang.String r0 = "@LibraryAppId"
            boolean r0 = r6.contains(r0)
            if (r0 == 0) goto L16
            r3 = r2
            goto La2
        L16:
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.i5> r0 = com.tencent.mm.plugin.appbrand.service.i5.class
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r4 = "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl"
            kotlin.jvm.internal.o.e(r0, r4)
            com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1 r0 = (com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1) r0
            java.util.List r0 = r0.aa()
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L43
            java.lang.Object r4 = r0.next()
            com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1 r4 = (com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1) r4
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r4 = r4.f71383d
            boolean r4 = r6.contains(r4)
            if (r4 == 0) goto L2b
            r0 = r2
            goto L9f
        L43:
            java.lang.Class<com.tencent.mm.plugin.appbrand.appusage.d2> r0 = com.tencent.mm.plugin.appbrand.appusage.d2.class
            java.lang.Object r0 = com.tencent.mm.plugin.appbrand.app.h9.Ma(r0)
            com.tencent.mm.plugin.appbrand.appusage.d2 r0 = (com.tencent.mm.plugin.appbrand.appusage.d2) r0
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L52
            goto L5e
        L52:
            r4 = 36
            int r4 = r6.indexOf(r4)
            if (r4 < 0) goto L5e
            java.lang.String r6 = r6.substring(r3, r4)
        L5e:
            r0.getClass()
            if (r6 != 0) goto L64
            goto L9e
        L64:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "select count(*) from AppBrandMessInfoRecord where appId = '"
            r4.<init>(r5)
            r4.append(r6)
            java.lang.String r6 = "' and (wechatPluginApp > 0 or appServiceType = 7)"
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            java.lang.String[] r4 = new java.lang.String[r3]
            android.database.Cursor r6 = r0.rawQuery(r6, r4)
            if (r6 == 0) goto L9e
            boolean r0 = r6.moveToFirst()     // Catch: java.lang.Throwable -> L97
            r4 = 0
            if (r0 == 0) goto L93
            int r0 = r6.getInt(r3)     // Catch: java.lang.Throwable -> L97
            if (r0 <= 0) goto L8e
            r0 = r2
            goto L8f
        L8e:
            r0 = r3
        L8f:
            ai5.b.a(r6, r4)
            goto L9f
        L93:
            ai5.b.a(r6, r4)
            goto L9e
        L97:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L99
        L99:
            r1 = move-exception
            ai5.b.a(r6, r0)
            throw r1
        L9e:
            r0 = r3
        L9f:
            if (r0 == 0) goto La2
            r3 = r1
        La2:
            if (r3 == r2) goto Ld8
            if (r3 == r1) goto Lbf
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = c()
            r6.append(r0)
            java.lang.String r0 = "general/"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.vfs.w6.v(r6)
            goto Lf0
        Lbf:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = c()
            r6.append(r0)
            java.lang.String r0 = "firstParty/"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.vfs.w6.v(r6)
            goto Lf0
        Ld8:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = c()
            r6.append(r0)
            java.lang.String r0 = "commLib/"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.vfs.w6.v(r6)
        Lf0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.m8.e(java.lang.String):java.lang.String");
    }

    public static void f(String str, List list) {
        com.tencent.mm.vfs.r6[] r6VarArrE;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (r6Var.m() && r6Var.w() && (r6VarArrE = r6Var.E()) != null) {
            for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrE) {
                if (r6Var2.x()) {
                    list.add(r6Var2);
                } else if (r6Var2.w()) {
                    f(r6Var2.o(), list);
                }
            }
        }
    }

    public int a(k11.b bVar) {
        String str = bVar.f179413a;
        i8 i8Var = this.f71278a;
        boolean zD = i8Var.d(str);
        String str2 = bVar.f179413a;
        if (zD) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgDownloadPerformer", "addRequestIfNotRunning, urlKey %s already in queue", str2);
            return 0;
        }
        int iG = i8Var.g(bVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgDownloadPerformer", "addRequestIfNotRunning, urlKey %s, addResult %d", str2, Integer.valueOf(iG));
        return iG;
    }
}
