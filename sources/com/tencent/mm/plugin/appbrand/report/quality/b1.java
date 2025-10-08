package com.tencent.mm.plugin.appbrand.report.quality;

import android.graphics.Bitmap;
import com.tencent.mm.appbrand.commonjni.CheckBitmapIsBlankResultDetails;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.zd;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes8.dex */
public final class b1 {

    /* renamed from: a */
    public final f1 f83067a;

    /* renamed from: b */
    public final boolean f83068b;

    /* renamed from: c */
    public final float f83069c;

    /* renamed from: d */
    public final long f83070d;

    /* renamed from: e */
    public final long f83071e;

    /* renamed from: f */
    public final long f83072f;

    /* renamed from: g */
    public final oh5.g f83073g;

    /* renamed from: h */
    public final oh5.g f83074h;

    /* renamed from: i */
    public final kotlinx.coroutines.x0 f83075i;

    /* renamed from: j */
    public q2 f83076j;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0052 -> B:46:0x006d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b1(com.tencent.mm.plugin.appbrand.report.quality.f1 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "contextReporter"
            kotlin.jvm.internal.o.g(r8, r0)
            r7.<init>()
            r7.f83067a = r8
            r0 = 2000(0x7d0, double:9.88E-321)
            r7.f83070d = r0
            r0 = 4000(0xfa0, double:1.9763E-320)
            r7.f83071e = r0
            r0 = 1000(0x3e8, double:4.94E-321)
            r7.f83072f = r0
            com.tencent.mm.plugin.appbrand.report.quality.y0 r0 = com.tencent.mm.plugin.appbrand.report.quality.y0.f83298d
            oh5.g r0 = oh5.h.a(r0)
            r7.f83073g = r0
            com.tencent.mm.plugin.appbrand.report.quality.a1 r0 = com.tencent.mm.plugin.appbrand.report.quality.a1.f83063d
            oh5.g r0 = oh5.h.a(r0)
            r7.f83074h = r0
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r0 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.b()
            double r0 = r0.f72804y0
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r8 = r8.f83104a
            boolean r8 = com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible.isGame(r8)
            java.lang.Class<iw1.e0> r2 = iw1.e0.class
            r3 = 1
            r4 = 0
            if (r8 == 0) goto L54
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z.f182616a     // Catch: java.lang.Exception -> L52
            bv4.m r8 = bv4.n0.c(r2)     // Catch: java.lang.Exception -> L52
            iw1.e0 r8 = (iw1.e0) r8     // Catch: java.lang.Exception -> L52
            iw1.c0 r2 = iw1.c0.clicfg_android_appbrand_white_screen_detect_switch_game     // Catch: java.lang.Exception -> L52
            oy1.e r8 = (oy1.e) r8     // Catch: java.lang.Exception -> L52
            int r8 = r8.sa(r2, r4)     // Catch: java.lang.Exception -> L52
            if (r8 != r3) goto L52
            boolean r8 = vn.w0.q()     // Catch: java.lang.Exception -> L52
            if (r8 == 0) goto L52
        L50:
            r8 = r3
            goto L6d
        L52:
            r8 = r4
            goto L6d
        L54:
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z.f182616a     // Catch: java.lang.Exception -> L52
            bv4.m r8 = bv4.n0.c(r2)     // Catch: java.lang.Exception -> L52
            iw1.e0 r8 = (iw1.e0) r8     // Catch: java.lang.Exception -> L52
            iw1.c0 r2 = iw1.c0.clicfg_android_appbrand_white_screen_detect_switch_app     // Catch: java.lang.Exception -> L52
            oy1.e r8 = (oy1.e) r8     // Catch: java.lang.Exception -> L52
            int r8 = r8.sa(r2, r4)     // Catch: java.lang.Exception -> L52
            if (r8 != r3) goto L52
            boolean r8 = vn.w0.q()     // Catch: java.lang.Exception -> L52
            if (r8 == 0) goto L52
            goto L50
        L6d:
            r5 = 0
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 <= 0) goto L7c
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 > 0) goto L7c
            if (r8 == 0) goto L7c
            goto L7d
        L7c:
            r3 = r4
        L7d:
            r7.f83068b = r3
            if (r3 == 0) goto L83
            float r8 = (float) r0
            goto L84
        L83:
            r8 = 0
        L84:
            r7.f83069c = r8
            kotlinx.coroutines.x0 r8 = kotlinx.coroutines.y0.b()
            r7.f83075i = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.quality.b1.<init>(com.tencent.mm.plugin.appbrand.report.quality.f1):void");
    }

    public static final void a(b1 b1Var, h7 h7Var, h0 scene, Bitmap bitmap, j0 j0Var) {
        i0 i0Var;
        b1Var.getClass();
        CheckBitmapIsBlankResultDetails checkBitmapIsBlankResultDetails = new CheckBitmapIsBlankResultDetails();
        try {
            if (!com.tencent.mm.plugin.appbrand.utils.f1.a(bitmap, b1Var.f83069c, checkBitmapIsBlankResultDetails)) {
                if (h0.f83117g == scene) {
                    f1.d(b1Var.f83067a, h7Var, scene, false, j0Var, null, 16, null);
                    return;
                }
                return;
            }
            j0Var.getClass();
            f1 contextReporter = b1Var.f83067a;
            kotlin.jvm.internal.o.g(contextReporter, "contextReporter");
            kotlin.jvm.internal.o.g(scene, "scene");
            StringBuilder sb6 = new StringBuilder("reportWhiteScreenError, appId:");
            h7 h7Var2 = j0Var.f83122a;
            sb6.append(h7Var2.getAppId());
            sb6.append(", page:");
            sb6.append(h7Var2.e1());
            sb6.append(", scene:");
            sb6.append(scene);
            m2.j("MicroMsg.AppBrand.PageWhiteScreenDetectSession", sb6.toString(), null);
            boolean z16 = false;
            try {
                int iOrdinal = scene.ordinal();
                if (iOrdinal == 0) {
                    j0Var.f83123b = true;
                } else if (iOrdinal == 1) {
                    j0Var.f83124c = true;
                    boolean z17 = x8.f182599a;
                    j0Var.f83126e = System.currentTimeMillis();
                    z16 = true;
                } else if (iOrdinal == 2) {
                    boolean z18 = x8.f182599a;
                    j0Var.f83126e = System.currentTimeMillis();
                    if (j0Var.f83125d) {
                        return;
                    }
                    i0Var = new i0(j0Var);
                    x3.h(i0Var);
                }
                f1.d(contextReporter, j0Var.f83122a, scene, false, j0Var, checkBitmapIsBlankResultDetails, 4, null);
                if (!z16 || j0Var.f83125d) {
                    return;
                }
                i0Var = new i0(j0Var);
                x3.h(i0Var);
            } catch (Throwable th6) {
                if (0 != 0 && !j0Var.f83125d) {
                    x3.h(new i0(j0Var));
                }
                throw th6;
            }
        } finally {
            try {
                bitmap.recycle();
            } catch (Exception unused) {
            }
        }
    }

    public final void b(h7 h7Var, h0 h0Var, long j16) {
        h7Var.getAppId();
        h7Var.e1();
        Objects.toString(h0Var);
        Bitmap bitmapZ0 = null;
        if (h0.f83117g != h0Var) {
            if (h0.f83116f != h0Var) {
                q2 q2Var = this.f83076j;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                this.f83076j = null;
            }
            q2 q2Var2 = this.f83076j;
            kotlinx.coroutines.x0 x0Var = this.f83075i;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            this.f83076j = kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new w0(q2Var2, this, h7Var, j16, h0Var, null), 2, null);
            return;
        }
        q2 q2Var3 = this.f83076j;
        if (q2Var3 != null) {
            o2.a(q2Var3, null, 1, null);
        }
        j0 j0VarK2 = h7Var.k2(true);
        Objects.requireNonNull(j0VarK2);
        j0VarK2.a();
        zd zdVarI2 = h7Var.i2();
        t0 t0Var = new t0(h7Var, this, h0Var, j0VarK2);
        zdVarI2.getClass();
        p5 p5Var = zdVarI2.f82220a;
        if (AppBrandRuntimeWCAccessible.c(p5Var)) {
            zdVarI2.c(p5Var, "WhiteScreenDetector", t0Var);
            return;
        }
        try {
            bitmapZ0 = p5Var.Z0();
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.PageSnapshotStore", "takeSnapshotSync(WhiteScreenDetector) failed " + e16, null);
        }
        t0Var.invoke(bitmapZ0);
    }

    public final boolean c(h7 h7Var) {
        k6 k6VarT1;
        return (h7Var instanceof com.tencent.mm.plugin.appbrand.headless.n) || (k6VarT1 = h7Var.T1()) == null || k6VarT1.x1();
    }
}
