package com.tencent.mm.plugin.appbrand.service;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLibInjectStruct;
import com.tencent.mm.plugin.appbrand.appcache.f6;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.stubs.logger.Log;
import java.io.IOException;
import java.net.URL;
import java.util.List;

/* loaded from: classes8.dex */
public class a extends com.tencent.luggage.sdk.jsapi.component.service.l1 {

    /* renamed from: h, reason: collision with root package name */
    public final j f83451h;

    public a(c0 c0Var, com.tencent.mm.plugin.appbrand.jsruntime.j0 j0Var) {
        super(c0Var, j0Var);
        this.f83451h = (j) c0Var.L;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void A(String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(370L, 39L, 1L, false);
        com.tencent.mm.plugin.appbrand.report.s0.i(((c0) this.f28918d).getAppId(), ((c0) this.f28918d).I0().i0().f258277r.pkgVersion, ((c0) this.f28918d).I0().i0().f258277r.f71036d, 370, 39, 1);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public com.tencent.mm.plugin.appbrand.jsruntime.r b(String str, int i16) {
        if (this.f83451h.I == null) {
            return null;
        }
        return super.b(str, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.String r27, boolean r28, com.tencent.luggage.sdk.jsapi.component.n[] r29, boolean[] r30, java.lang.Object[] r31, long r32, long r34) {
        /*
            r26 = this;
            r0 = r26
            r1 = r29
            boolean r2 = android.text.TextUtils.isEmpty(r27)
            if (r2 == 0) goto Lc
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.z.f182616a
        Lc:
            boolean r2 = android.text.TextUtils.isEmpty(r27)
            if (r2 != 0) goto Lb4
            int r2 = r1.length
            if (r2 == 0) goto Lb4
            r2 = r30
            int r2 = r2.length
            if (r2 != 0) goto L1c
            goto Lb4
        L1c:
            com.tencent.luggage.sdk.jsapi.component.service.x r2 = r0.f28918d
            com.tencent.mm.plugin.appbrand.service.c0 r2 = (com.tencent.mm.plugin.appbrand.service.c0) r2
            com.tencent.mm.plugin.appbrand.k6 r2 = r2.I0()
            int r3 = r1.length
            r5 = 1
            r6 = 0
            if (r3 != r5) goto L42
            r3 = r31[r6]
            boolean r5 = r3 instanceof fk.k1
            if (r5 == 0) goto L33
            r4 = r3
            fk.k1 r4 = (fk.k1) r4
            goto L34
        L33:
            r4 = 0
        L34:
            if (r4 == 0) goto L3a
            int r1 = r4.sourceLength
            long r5 = (long) r1
            goto L8f
        L3a:
            r1 = r1[r6]
            if (r1 == 0) goto L41
            long r5 = r1.f28884k
            goto L8f
        L41:
            return
        L42:
            r3 = r6
            r9 = r3
            r10 = r9
            r5 = 0
            r11 = 0
            r13 = 0
        L4b:
            int r15 = r1.length
            if (r3 >= r15) goto L71
            r15 = r31[r3]
            boolean r4 = r15 instanceof fk.k1
            if (r4 == 0) goto L67
            fk.k1 r15 = (fk.k1) r15
            int r4 = r15.sourceLength
            long r9 = (long) r4
            long r5 = r5 + r9
            long r9 = r15.flatJSCompileCost
            long r13 = r13 + r9
            long r9 = r15.flatJSRunCost
            long r11 = r11 + r9
            int r4 = r15.codeCacheStatus
            int r9 = r15.f230025c
            r10 = r9
            r9 = r4
            goto L6e
        L67:
            r4 = r1[r3]
            if (r4 == 0) goto L6e
            long r7 = r4.f28884k
            long r5 = r5 + r7
        L6e:
            int r3 = r3 + 1
            goto L4b
        L71:
            r3 = 0
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 <= 0) goto L94
            fk.k1 r4 = new fk.k1
            r4.<init>()
            r7 = r32
            r4.f230023a = r7
            r7 = r34
            r4.f230024b = r7
            r4.codeCacheStatus = r9
            r4.f230025c = r10
            r4.flatJSCompileCost = r13
            r4.flatJSRunCost = r11
            int r1 = (int) r5
            r4.sourceLength = r1
        L8f:
            r24 = r4
            r17 = r5
            goto L98
        L94:
            r17 = r5
            r24 = 0
        L98:
            com.tencent.luggage.sdk.jsapi.component.service.x r15 = r0.f28918d
            java.util.Objects.requireNonNull(r27)
            java.lang.String r19 = ""
            r20 = 0
            if (r2 == 0) goto La8
            int r1 = r2.hashCode()
            goto La9
        La8:
            r1 = -1
        La9:
            r23 = r1
            r16 = r27
            r21 = r32
            r25 = r28
            com.tencent.mm.plugin.appbrand.report.quality.c.e(r15, r16, r17, r19, r20, r21, r23, r24, r25)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.service.a.c(java.lang.String, boolean, com.tencent.luggage.sdk.jsapi.component.n[], boolean[], java.lang.Object[], long, long):void");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void d(com.tencent.luggage.sdk.jsapi.component.service.x xVar, com.tencent.mm.plugin.appbrand.jsruntime.r context) throws IOException {
        c0 c0Var = (c0) xVar;
        kotlin.jvm.internal.o.g(c0Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        k6 k6VarI0 = c0Var.I0();
        kotlin.jvm.internal.o.f(k6VarI0, "getRuntime(...)");
        if (k6VarI0.w2()) {
            Log.i("MicroMsg.AppBrand.WXNativeInjector", "evaluate wxNative.js start. appId:" + c0Var.getAppId() + ", contextId:" + context.o());
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            URL url = new URL("https://lib/wxNative.js");
            String strE = zc1.h.e("wxNative.js");
            kotlin.jvm.internal.o.f(strE, "getAssetAsString(...)");
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) context).W(url, strE, new t5(c0Var, context, jElapsedRealtime));
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public int e() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_common_lib_code_cache_type, 0);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public String f(com.tencent.luggage.sdk.jsapi.component.service.x xVar, String str) throws f6 {
        try {
            return super.f((c0) xVar, str);
        } catch (f6 e16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(370L, 48L, 1L, false);
            com.tencent.mm.plugin.appbrand.report.s0.i(((c0) this.f28918d).getAppId(), ((c0) this.f28918d).I0().i0().f258277r.pkgVersion, ((c0) this.f28918d).I0().i0().f258277r.f71036d, 370, 48, 1);
            throw e16;
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public Object m(int i16) {
        j jVar = this.f83451h;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = jVar.I;
        if (wxaPkgV8SnapshotInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJSContextInterfaceWC", "onAllocContextFromSnapshotStart, commLibSnapshotInfo is null", null);
            return null;
        }
        jVar.L0(new j$$c(com.tencent.mm.plugin.appbrand.v8_snapshot.t1.f85575d));
        return wxaPkgV8SnapshotInfo;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void n(int i16, Object obj) {
        if (obj == null) {
            return;
        }
        j jVar = this.f83451h;
        jVar.getClass();
        jVar.L0(new j$$b(com.tencent.mm.plugin.appbrand.v8_snapshot.t1.f85575d));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void o(boolean z16) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.e(z16, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void p() {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3 j3Var = com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a;
        com.tencent.mm.plugin.appbrand.v8_snapshot.k2.f85501a.getClass();
        if (com.tencent.mm.plugin.appbrand.v8_snapshot.k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onAllocEmptySubContextStart", null);
        }
        j3Var.d(com.tencent.mm.plugin.appbrand.v8_snapshot.g3.f85466f);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void q(String str, int i16, boolean z16) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.f(this.f83451h.H, str, z16, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void r(String str, int i16) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.g(this.f83451h.H, str);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void s(String str, int i16) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.k(this.f83451h.H, str, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void t(String str, int i16) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.l(this.f83451h.H, str);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void v(String str, String str2, String str3) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.r(this.f83451h.H, str, str2, str3);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void w(int i16, String str, List list, List list2) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.m(this.f83451h.H, str, list, list2, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void x(int i16, String str) {
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.n(this.f83451h.H, str);
        c0 c0Var = (c0) this.f28918d;
        if ((c0Var instanceof o5) && ym5.l.a(str, "WASubContext.js")) {
            String str2 = ((o5) c0Var).Z;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(i16)).evaluateJavascript(str2, null);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public boolean y() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_read_comm_lib_by_fd, 1) == 1;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void z(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj) {
        String str;
        AppBrandSysConfigWC appBrandSysConfigWCI0;
        int i16;
        String str2 = nVar.f28882i;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJSContextInterfaceWC", "reportBootstrapScriptEvaluateResult appId[%s] name[%s] succeed[%b]", ((c0) this.f28918d).getAppId(), str2, Boolean.valueOf(z16));
        if ("WASubContext.js".equals(str2)) {
            if (((c0) this.f28918d).I0() != null) {
                if (z16) {
                    com.tencent.mm.plugin.appbrand.keylogger.w.f(((c0) this.f28918d).getAppId(), KSProcessWeAppLaunch.stepInjectJSWASubContext, "WASubContext.js", j16, j17);
                } else {
                    com.tencent.mm.plugin.appbrand.keylogger.w.d(((c0) this.f28918d).getAppId(), KSProcessWeAppLaunch.stepInjectJSWASubContext, "", "WASubContext.js", j16, j17);
                }
            }
            if (z16 && (((c0) this.f28918d).a0() || ((c0) this.f28918d).isRunning())) {
                fk.k1 k1Var = obj instanceof fk.k1 ? (fk.k1) obj : null;
                WeAppQualityLibInjectStruct weAppQualityLibInjectStructG = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.g(this.f28918d);
                weAppQualityLibInjectStructG.p(str2);
                weAppQualityLibInjectStructG.f59661p = nVar.f28884k;
                weAppQualityLibInjectStructG.f59663r = (k1Var == null || (i16 = k1Var.codeCacheStatus) < 0 || i16 >= 7) ? 4L : com.tencent.mm.plugin.appbrand.jsruntime.l0.f79088v0[i16];
                weAppQualityLibInjectStructG.f59664s = 1L;
                weAppQualityLibInjectStructG.f59665t = k1Var != null ? k1Var.flatJSCompileCost : 0L;
                weAppQualityLibInjectStructG.f59667v = k1Var != null ? k1Var.f230025c : 0L;
                weAppQualityLibInjectStructG.f59656k = j16;
                weAppQualityLibInjectStructG.f59657l = j17;
                weAppQualityLibInjectStructG.f59654i = j17 - j16;
                weAppQualityLibInjectStructG.k();
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(370L, 40L, 1L, false);
            if (z16) {
                g0Var.idkeyStat(370L, 41L, 1L, false);
                return;
            }
            g0Var.idkeyStat(370L, 42L, 1L, false);
            if (nVar.f28884k <= 0) {
                g0Var.y(370, 74);
            }
            if (((c0) this.f28918d).I0() == null || (appBrandSysConfigWCI0 = ((c0) this.f28918d).I0().i0()) == null) {
                return;
            }
            com.tencent.mm.plugin.appbrand.report.s0.i(((c0) this.f28918d).getAppId(), appBrandSysConfigWCI0.f258277r.pkgVersion, appBrandSysConfigWCI0.f258277r.f71036d, 370, 42, 1);
            return;
        }
        if (str2.endsWith("app-service.js")) {
            if (((c0) this.f28918d).I0() == null) {
                str = "MicroMsg.AppBrandJSContextInterfaceWC";
            } else if (z16) {
                com.tencent.mm.plugin.appbrand.keylogger.w.f(((c0) this.f28918d).getAppId(), KSProcessWeAppLaunch.stepInjectJSAppService, str2, j16, j17);
                com.tencent.mm.plugin.appbrand.keylogger.w.e(((c0) this.f28918d).getAppId(), KSProcessWeAppLaunch.stepServiceInit);
                str = "MicroMsg.AppBrandJSContextInterfaceWC";
            } else {
                str = "MicroMsg.AppBrandJSContextInterfaceWC";
                com.tencent.mm.plugin.appbrand.keylogger.w.d(((c0) this.f28918d).getAppId(), KSProcessWeAppLaunch.stepInjectJSAppService, "", str2, j16, j17);
                com.tencent.mm.plugin.appbrand.keylogger.w.b(((c0) this.f28918d).getAppId(), KSProcessWeAppLaunch.stepServiceInit);
            }
            if (z16) {
                if (((c0) this.f28918d).a0() || ((c0) this.f28918d).isRunning()) {
                    k6 k6VarI0 = ((c0) this.f28918d).I0();
                    fk.k1 k1Var2 = obj instanceof fk.k1 ? (fk.k1) obj : null;
                    Object[] objArr = new Object[1];
                    objArr[0] = Integer.valueOf(k6VarI0 != null ? k6VarI0.hashCode() : -1);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "[QualitySystem] app-service.js runtime.hashCode = [%d]", objArr);
                    com.tencent.mm.plugin.appbrand.report.quality.c.d(this.f28918d, str2, nVar.f28884k, "", 0, j16, k6VarI0 != null ? k6VarI0.hashCode() : -1, k1Var2);
                }
                fk.r3.c(1, j17 - j16, ((c0) this.f28918d).A ? 1 : 0, ((c0) this.f28918d).getAppId(), -1, 0, ((c0) this.f28918d).z().i());
                QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(((c0) this.f28918d).getAppId(), true);
                if (qualitySessionRuntimeB != null) {
                    fk.r3.c(7, System.currentTimeMillis() - qualitySessionRuntimeB.I, ((c0) this.f28918d).A ? 1 : 0, ((c0) this.f28918d).getAppId(), -1, 0, ((c0) this.f28918d).z().i());
                }
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(370L, 44L, 1L, false);
            if (z16) {
                g0Var2.idkeyStat(370L, 45L, 1L, false);
                return;
            }
            g0Var2.idkeyStat(370L, 46L, 1L, false);
            if (((c0) this.f28918d).isRunning()) {
                com.tencent.mm.plugin.appbrand.report.s0.i(((c0) this.f28918d).getAppId(), ((c0) this.f28918d).I0().i0().f258277r.pkgVersion, ((c0) this.f28918d).I0().i0().f258277r.f71036d, 370, 46, 1);
            }
        }
    }
}
