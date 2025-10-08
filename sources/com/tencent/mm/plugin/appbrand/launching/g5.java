package com.tencent.mm.plugin.appbrand.launching;

import android.util.SparseArray;

/* loaded from: classes8.dex */
public final class g5 {

    /* renamed from: a */
    public static final g5 f79741a = new g5();

    /* renamed from: b */
    public static final v55.p0 f79742b = new v55.p0(b5.f79639a);

    /* renamed from: c */
    public static final SparseArray f79743c = new SparseArray();

    public final void a(j11.w0 w0Var) {
        if (w0Var == null) {
            throw new IllegalArgumentException(new NullPointerException());
        }
        if (w0Var.X != null) {
            String string = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getString("CustomLoadingAppid", "");
            if (!wk5.i0.o(string, "", false, 2, null)) {
                w0Var.f275952b = string;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ExportWxaInstrumentation", "set appid:" + w0Var.f275952b, null);
            }
        }
        String str = w0Var.f275950a;
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            String str2 = w0Var.f275952b;
            if (str2 == null || str2.length() == 0) {
                throw new IllegalArgumentException("Both username & appId is EMPTY");
            }
        }
        String str3 = w0Var.f275950a;
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            String username = w0Var.f275950a;
            kotlin.jvm.internal.o.f(username, "username");
            if (!wk5.i0.l(username, "@app", false)) {
                throw new IllegalArgumentException("Invalid weapp username " + w0Var.f275950a);
            }
        }
        if (!com.tencent.mm.plugin.appbrand.appcache.g0.b(w0Var.f275954c) && !com.tencent.mm.plugin.appbrand.appcache.g0.a(w0Var.f275954c)) {
            throw new IllegalArgumentException("Invalid weapp versionType " + w0Var.f275954c);
        }
        if (w0Var.f275967k > 1000) {
            return;
        }
        throw new IllegalArgumentException("Invalid weapp enter scene " + w0Var.f275967k);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r4 = this;
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.e5> r0 = com.tencent.mm.plugin.appbrand.service.e5.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.service.e5 r0 = (com.tencent.mm.plugin.appbrand.service.e5) r0
            r1 = 0
            if (r0 == 0) goto L15
            com.tencent.mm.plugin.appbrand.app.n2 r0 = (com.tencent.mm.plugin.appbrand.app.n2) r0
            boolean r0 = r0.fa()
            r2 = 1
            if (r0 != r2) goto L15
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L36
            android.content.SharedPreferences r0 = com.tencent.mm.plugin.appbrand.app.PluginAppBrand.getProcessSharedPrefs()
            java.lang.String r2 = "com.tencent.mm.plugin.appbrand.launching.isForcedCloseDemoCheckForColdLaunchWxaApp"
            boolean r1 = r0.getBoolean(r2, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "isForcedCloseDemoCheckForColdLaunchWxaApp="
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrand.ExportWxaInstrumentation"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.g5.b():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r4 = this;
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.e5> r0 = com.tencent.mm.plugin.appbrand.service.e5.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.service.e5 r0 = (com.tencent.mm.plugin.appbrand.service.e5) r0
            r1 = 0
            if (r0 == 0) goto L15
            com.tencent.mm.plugin.appbrand.app.n2 r0 = (com.tencent.mm.plugin.appbrand.app.n2) r0
            boolean r0 = r0.fa()
            r2 = 1
            if (r0 != r2) goto L15
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L36
            android.content.SharedPreferences r0 = com.tencent.mm.plugin.appbrand.app.PluginAppBrand.getProcessSharedPrefs()
            java.lang.String r2 = "com.tencent.mm.plugin.appbrand.launching.isForcedCloseDemoCheckForWarmLaunchWxaApp"
            boolean r1 = r0.getBoolean(r2, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "isForcedCloseDemoCheckForWarmLaunchWxaApp="
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrand.ExportWxaInstrumentation"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.g5.c():boolean");
    }

    public final boolean d(String str) {
        boolean z16 = true;
        if (com.tencent.mm.plugin.appbrand.debugger.a.f73168a.b()) {
            return true;
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.debugger.f0 f0Var = com.tencent.mm.plugin.appbrand.debugger.g0.f73322d;
        if (com.tencent.mm.plugin.appbrand.debugger.g0.f73323e == null) {
            f0Var.a();
        }
        return com.tencent.mm.plugin.appbrand.debugger.g0.f73324f.contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e() {
        /*
            r4 = this;
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.e5> r0 = com.tencent.mm.plugin.appbrand.service.e5.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.service.e5 r0 = (com.tencent.mm.plugin.appbrand.service.e5) r0
            r1 = 0
            if (r0 == 0) goto L15
            com.tencent.mm.plugin.appbrand.app.n2 r0 = (com.tencent.mm.plugin.appbrand.app.n2) r0
            boolean r0 = r0.fa()
            r2 = 1
            if (r0 != r2) goto L15
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L36
            android.content.SharedPreferences r0 = com.tencent.mm.plugin.appbrand.app.PluginAppBrand.getProcessSharedPrefs()
            java.lang.String r2 = "com.tencent.mm.plugin.appbrand.launching.isForcedOpenWxaAppForTypedDemo"
            boolean r1 = r0.getBoolean(r2, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "isForcedOpenWxaAppForTypedDemo="
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrand.ExportWxaInstrumentation"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.g5.e():boolean");
    }

    public final j11.w0 f(int i16) {
        SparseArray sparseArray = f79743c;
        synchronized (sparseArray) {
            int iIndexOfKey = sparseArray.indexOfKey(i16);
            j11.w0 w0Var = null;
            if (iIndexOfKey < 0) {
                return null;
            }
            j11.w0 w0Var2 = (j11.w0) sparseArray.valueAt(iIndexOfKey);
            if (w0Var2 != null) {
                sparseArray.removeAt(iIndexOfKey);
                w0Var = w0Var2;
            }
            return w0Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel g(j11.w0 r18) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.g5.g(j11.w0):com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel");
    }
}
