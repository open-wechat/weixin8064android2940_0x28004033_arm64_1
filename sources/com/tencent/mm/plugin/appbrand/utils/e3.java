package com.tencent.mm.plugin.appbrand.utils;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.eclipsesource.mmv8.V8ScriptFileDescriptor;
import com.eclipsesource.mmv8.V8ScriptWxaFileDescriptor;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class e3 {

    /* renamed from: a */
    public static final String[] f85182a = {"app-service.js", "common.app.js", "appservice.app.js", "game.js"};

    /* renamed from: b */
    public static String f85183b;

    public static String a() {
        if (x8.K0(f85183b)) {
            f85183b = com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir().getAbsolutePath() + "/wasae.dat";
        }
        return f85183b;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.tencent.mm.plugin.appbrand.t8 r18, com.tencent.mm.plugin.appbrand.jsruntime.t r19, java.lang.String r20, java.lang.String[] r21, com.tencent.mm.plugin.appbrand.utils.b3 r22) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            if (r0 == 0) goto Lfb
            if (r1 != 0) goto Le
            goto Lfb
        Le:
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = r18.getAppId()
            java.util.LinkedList r7 = new java.util.LinkedList
            r7.<init>()
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
            java.lang.Class<com.tencent.mm.plugin.appbrand.jsruntime.l0> r9 = com.tencent.mm.plugin.appbrand.jsruntime.l0.class
            com.tencent.mm.plugin.appbrand.jsruntime.u r1 = r1.r0(r9)
            com.tencent.mm.plugin.appbrand.jsruntime.l0 r1 = (com.tencent.mm.plugin.appbrand.jsruntime.l0) r1
            java.util.Objects.requireNonNull(r1)
            com.tencent.mm.plugin.appbrand.appcache.y3 r9 = r18.d0()
            java.util.Objects.requireNonNull(r9)
            int r10 = r3.length
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r6, r2, r10}
            java.lang.String r11 = "batchInjectUsrJsFiles start assemble requests, appId:%s, key:%s, paths.size:%d"
            java.lang.String r12 = "MicroMsg.JsValidationInjectorWC"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r11, r10)
            com.tencent.mm.plugin.appbrand.utils.i3 r10 = com.tencent.mm.plugin.appbrand.utils.i3.USR
            java.lang.String r10 = g(r0, r10)
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r11 = r18.getRuntime()
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r11 = r11.f70472o
            int r11 = r11.f72851g
            boolean r11 = com.tencent.mm.plugin.appbrand.appcache.g0.b(r11)
            int r13 = r3.length
            r14 = 0
        L56:
            if (r14 >= r13) goto Lc2
            r15 = r3[r14]
            boolean r16 = android.text.TextUtils.isEmpty(r15)
            if (r16 == 0) goto L61
            goto L70
        L61:
            com.tencent.mm.plugin.appbrand.appcache.x3 r0 = r9.openReadPartialInfo(r15)
            if (r0 != 0) goto L77
            java.lang.String r0 = "batchInjectUsrJsFiles for appId(%s) path(%s) not found"
            java.lang.Object[] r15 = new java.lang.Object[]{r6, r15}
            com.tencent.mm.sdk.platformtools.m2.e(r12, r0, r15)
        L70:
            r19 = r9
            r17 = r10
            r16 = r13
            goto Lb7
        L77:
            r19 = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r10)
            r16 = r13
            java.lang.String r13 = com.tencent.mm.plugin.appbrand.appstorage.k1.i(r15)
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            if (r11 != 0) goto Lae
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r13 = r18.getRuntime()
            java.lang.String r13 = com.tencent.mm.plugin.appbrand.ff.a(r13, r15, r10)
            boolean r17 = android.text.TextUtils.isEmpty(r13)
            if (r17 != 0) goto Lae
            r17 = r10
            com.eclipsesource.mmv8.V8ScriptEvaluateRequest r10 = new com.eclipsesource.mmv8.V8ScriptEvaluateRequest
            r10.<init>()
            r10.scriptText = r13
            r13 = 3
            r10.scriptType = r13
            r7.addLast(r10)
            goto Lb0
        Lae:
            r17 = r10
        Lb0:
            com.eclipsesource.mmv8.V8ScriptEvaluateRequest r0 = d(r15, r0, r9)
            r8.addLast(r0)
        Lb7:
            int r14 = r14 + 1
            r0 = r18
            r9 = r19
            r13 = r16
            r10 = r17
            goto L56
        Lc2:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r9 = r7.size()
            int r10 = r8.size()
            int r9 = r9 + r10
            int r9 = r9 + 1
            r0.<init>(r9)
            r0.addAll(r7)
            r0.addAll(r8)
            com.eclipsesource.mmv8.V8ScriptEvaluateRequest r7 = c()
            r0.add(r7)
            int r3 = r3.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r6, r2, r3}
            java.lang.String r6 = "batchInjectUsrJsFiles start invoke batchEvaluateJavascript, appId:%s, key:%s, paths.size:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r6, r3)
            java.lang.String r3 = a()
            com.tencent.mm.plugin.appbrand.utils.g3 r6 = new com.tencent.mm.plugin.appbrand.utils.g3
            r7 = r22
            r6.<init>(r2, r7, r4)
            r1.q0(r0, r3, r6)
        Lfb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.e3.b(com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsruntime.t, java.lang.String, java.lang.String[], com.tencent.mm.plugin.appbrand.utils.b3):void");
    }

    public static V8ScriptEvaluateRequest c() {
        V8ScriptEvaluateRequest v8ScriptEvaluateRequest = new V8ScriptEvaluateRequest();
        v8ScriptEvaluateRequest.scriptType = 3;
        v8ScriptEvaluateRequest.scriptText = String.format(Locale.ENGLISH, "\n;(function(){return %d;})();", 11111);
        return v8ScriptEvaluateRequest;
    }

    public static V8ScriptEvaluateRequest d(String str, com.tencent.mm.plugin.appbrand.appcache.x3 x3Var, String str2) {
        String str3 = com.tencent.mm.plugin.appbrand.appstorage.k1.i(x3Var.f71641f).replace('/', '_') + "_" + x3Var.f71636a;
        String str4 = x3Var.f71638c;
        V8ScriptEvaluateRequest v8ScriptEvaluateRequest = new V8ScriptEvaluateRequest();
        v8ScriptEvaluateRequest.scriptType = 2;
        V8ScriptWxaFileDescriptor v8ScriptWxaFileDescriptor = new V8ScriptWxaFileDescriptor();
        v8ScriptEvaluateRequest.scriptWxaFd = v8ScriptWxaFileDescriptor;
        v8ScriptWxaFileDescriptor.wxaPkgPath = x3Var.f71640e;
        v8ScriptWxaFileDescriptor.wxaFileName = x3Var.f71641f;
        v8ScriptEvaluateRequest.scriptName = str2;
        v8ScriptEvaluateRequest.lineNumber = 0;
        v8ScriptEvaluateRequest.cacheCategory = str3;
        v8ScriptEvaluateRequest.cacheKey = str4;
        v8ScriptEvaluateRequest.cacheType = 0;
        return v8ScriptEvaluateRequest;
    }

    public static void e(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, String str) {
        try {
            tVar.W(new URL(str + "break.js"), "breakprogram();", null);
        } catch (MalformedURLException unused) {
        }
    }

    public static void f(com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
        if (wVar == null) {
            return;
        }
        fk.a aVar = (fk.a) ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0().f230072b;
        aVar.f229936u.add(new fk.l1(new fk.q1(aVar.f229916a, aVar)));
    }

    public static String g(t8 t8Var, i3 i3Var) {
        return i3Var == i3.LIB ? t8Var.n0() : i3Var == i3.USR ? t8Var.r0() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(com.tencent.mm.plugin.appbrand.t8 r17, com.tencent.mm.plugin.appbrand.jsruntime.t r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, java.lang.String r23, com.tencent.mm.plugin.appbrand.utils.i3 r24, com.tencent.mm.plugin.appbrand.utils.b3 r25) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.e3.h(com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsruntime.t, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, com.tencent.mm.plugin.appbrand.utils.i3, com.tencent.mm.plugin.appbrand.utils.b3):void");
    }

    public static void i(t8 t8Var, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, String str, String str2, i3 i3Var, b3 b3Var) {
        if (x8.K0(str2)) {
            if (b3Var != null) {
                b3Var.b("isNullOrNil script");
                return;
            }
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
        if (wVar == null) {
            return;
        }
        String str3 = str2 + String.format(Locale.ENGLISH, "\n;(function(){return %d;})();", 11111);
        try {
            String string = new URL(g(t8Var, i3Var) + str).toString();
            fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0();
            q0VarX0.getClass();
            ((fk.a) q0VarX0.f230072b).h(new fk.a1(q0VarX0, str3, string), false);
        } catch (MalformedURLException unused) {
        }
    }

    public static void j(t8 t8Var, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, String str, String str2, String str3, int i16, AssetFileDescriptor assetFileDescriptor, i3 i3Var, b3 b3Var) {
        URL url;
        String str4;
        String string;
        ParcelFileDescriptor parcelFileDescriptor;
        if (t8Var == null || tVar == null) {
            return;
        }
        String strG = g(t8Var, i3Var);
        String strQ0 = t8Var.q0(str);
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (!TextUtils.isEmpty(strQ0) || l0Var == null) {
            h(t8Var, tVar, str, str2, str3, i16, zc1.h.f(assetFileDescriptor), i3Var, b3Var);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(2);
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(str)) {
            url = null;
        } else {
            try {
                url = new URL(strG + str);
            } catch (MalformedURLException unused) {
            }
        }
        V8ScriptEvaluateRequest v8ScriptEvaluateRequest = new V8ScriptEvaluateRequest();
        v8ScriptEvaluateRequest.scriptType = 1;
        try {
            parcelFileDescriptor = assetFileDescriptor.getParcelFileDescriptor();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsValidationInjectorWC", "createEvalRequestForAssetFd, convert scriptFd to v8Fd, get exception:%s", e16);
            v8ScriptEvaluateRequest = null;
        }
        try {
            V8ScriptFileDescriptor v8ScriptFileDescriptor = new V8ScriptFileDescriptor();
            v8ScriptEvaluateRequest.scriptFd = v8ScriptFileDescriptor;
            v8ScriptFileDescriptor.f25624fd = parcelFileDescriptor.detachFd();
            v8ScriptEvaluateRequest.scriptFd.startOffset = assetFileDescriptor.getStartOffset();
            v8ScriptEvaluateRequest.scriptFd.length = assetFileDescriptor.getLength();
            parcelFileDescriptor.close();
            if (v8ScriptEvaluateRequest == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsValidationInjectorWC", "injectWithFd, convert scriptFd to v8Fd, get null", null);
                b3Var.b("");
                return;
            }
            v8ScriptEvaluateRequest.scriptType = 1;
            if (url != null) {
                string = url.toString();
                v8ScriptEvaluateRequest.scriptName = string;
                str4 = str2;
            } else {
                str4 = str2;
                string = str;
            }
            v8ScriptEvaluateRequest.cacheCategory = str4;
            v8ScriptEvaluateRequest.cacheKey = str3;
            v8ScriptEvaluateRequest.cacheType = i16;
            arrayList.add(arrayList.size(), v8ScriptEvaluateRequest);
            arrayList.add(arrayList.size(), c());
            l0Var.q0(arrayList, a(), new h3(string, b3Var, jCurrentTimeMillis));
        } finally {
        }
    }
}
