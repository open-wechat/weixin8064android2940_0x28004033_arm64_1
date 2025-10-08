package com.tencent.mm.plugin.appbrand.report.quality;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.ge;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes8.dex */
public final class r0 {

    /* renamed from: l */
    public static final u f83217l;

    /* renamed from: m */
    public static final Map f83218m;

    /* renamed from: n */
    public static Boolean f83219n;

    /* renamed from: a */
    public final String f83220a;

    /* renamed from: b */
    public final String f83221b;

    /* renamed from: c */
    public final String f83222c;

    /* renamed from: d */
    public final String f83223d;

    /* renamed from: e */
    public final String f83224e;

    /* renamed from: f */
    public final List f83225f;

    /* renamed from: g */
    public final Map f83226g;

    /* renamed from: h */
    public final int f83227h;

    /* renamed from: i */
    public String f83228i = "";

    /* renamed from: j */
    public final String f83229j;

    /* renamed from: k */
    public final String f83230k;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0020  */
    static {
        /*
            com.tencent.mm.plugin.appbrand.report.quality.t r0 = com.tencent.mm.plugin.appbrand.report.quality.u.f83270e
            r0.getClass()
            boolean r0 = vn.w0.q()
            if (r0 == 0) goto Le
            com.tencent.mm.plugin.appbrand.report.quality.u r0 = com.tencent.mm.plugin.appbrand.report.quality.u.f83273h
            goto L28
        Le:
            java.lang.Class<c70.h3> r0 = c70.h3.class
            bv4.m r0 = bv4.n0.c(r0)
            c70.h3 r0 = (c70.h3) r0
            if (r0 == 0) goto L20
            boolean r0 = je3.d.c()
            r1 = 1
            if (r1 != r0) goto L20
            goto L21
        L20:
            r1 = 0
        L21:
            if (r1 == 0) goto L26
            com.tencent.mm.plugin.appbrand.report.quality.u r0 = com.tencent.mm.plugin.appbrand.report.quality.u.f83271f
            goto L28
        L26:
            com.tencent.mm.plugin.appbrand.report.quality.u r0 = com.tencent.mm.plugin.appbrand.report.quality.u.f83272g
        L28:
            com.tencent.mm.plugin.appbrand.report.quality.r0.f83217l = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.tencent.mm.plugin.appbrand.report.quality.r0.f83218m = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.quality.r0.<clinit>():void");
    }

    public r0(String str, String str2, String str3, String str4, String str5, boolean z16) {
        this.f83220a = str;
        this.f83221b = str2;
        this.f83222c = str3;
        boolean z17 = x8.f182599a;
        this.f83223d = eo.r0.a(str4 == null ? "" : str4);
        this.f83224e = str5;
        this.f83227h = z16 ? 1 : 0;
        this.f83229j = com.tencent.mm.app.z.f51272c;
        if (z16) {
            this.f83230k = "";
        } else {
            this.f83230k = XWalkEnvironment.d() + "";
        }
        this.f83226g = new HashMap();
        this.f83225f = new ArrayList();
        ((rd5.t0) rd5.t0.f344539d).h(new p0(this), "QualityKVReporter_19941");
    }

    public static void b(String str, String str2, String str3, String str4, String str5, int i16, boolean z16) {
        if (!TextUtils.isEmpty(str) && d()) {
            l1 l1Var = i1.f83120a;
            boolean z17 = l1Var.f83151c;
            if (!z17 && !z17) {
                l1Var.f83151c = true;
                l1Var.f83149a = i16;
                l1Var.f83150b = new j1(l1Var, null);
                ((rd5.t0) rd5.t0.f344539d).h(l1Var.f83150b, "QualityKVReporter_19941");
                m2.j("MicroMsg.QualitySampleHelper", "startSample interval:%d", Integer.valueOf(i16));
            }
            ge geVar = ge.f81589a;
            ge.f81590b = true;
            Map map = f83218m;
            if (((HashMap) map).containsKey(str2)) {
                return;
            }
            ((HashMap) map).put(str2, new r0(str, str2, str3, str4, str5, z16));
            com.tencent.mm.plugin.appbrand.x0.a(str2, new n0(str2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r10, int r11) {
        /*
            boolean r0 = d()
            if (r0 != 0) goto L7
            return
        L7:
            int r4 = com.tencent.mm.plugin.appbrand.l.c()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.LinkedHashMap r1 = com.tencent.mm.plugin.appbrand.l.f79340b
            monitor-enter(r1)
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lbf
            java.util.Collection r2 = r1.values()     // Catch: java.lang.Throwable -> Lbc
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lbc
        L1c:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbc
            if (r3 == 0) goto L39
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lbc
            com.tencent.mm.plugin.appbrand.k6 r3 = (com.tencent.mm.plugin.appbrand.k6) r3     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = r3.f70470m     // Catch: java.lang.Throwable -> Lbc
            r0.append(r3)     // Catch: java.lang.Throwable -> Lbc
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbc
            if (r3 == 0) goto L1c
            java.lang.String r3 = "_"
            r0.append(r3)     // Catch: java.lang.Throwable -> Lbc
            goto L1c
        L39:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lbf
            com.tencent.mm.plugin.appbrand.page.ge r0 = com.tencent.mm.plugin.appbrand.page.ge.f81589a
            monitor-enter(r0)
            java.util.ArrayList r1 = com.tencent.mm.plugin.appbrand.page.ge.f81591c     // Catch: java.lang.Throwable -> Lb9
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb9
            r2 = 0
            r6 = r2
        L4a:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L62
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> Lb9
            com.tencent.mm.plugin.appbrand.page.h7 r3 = (com.tencent.mm.plugin.appbrand.page.h7) r3     // Catch: java.lang.Throwable -> Lb9
            boolean r7 = r3.m1()     // Catch: java.lang.Throwable -> Lb9
            if (r7 == 0) goto L4a
            int r3 = r3.N0()     // Catch: java.lang.Throwable -> Lb9
            int r6 = r6 + r3
            goto L4a
        L62:
            monitor-exit(r0)
            com.tencent.mm.plugin.appbrand.page.ge r0 = com.tencent.mm.plugin.appbrand.page.ge.f81589a
            monitor-enter(r0)
            java.util.ArrayList r1 = com.tencent.mm.plugin.appbrand.page.ge.f81591c     // Catch: java.lang.Throwable -> Lb6
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb6
            r7 = r2
        L6d:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb6
            if (r3 == 0) goto L82
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> Lb6
            com.tencent.mm.plugin.appbrand.page.h7 r3 = (com.tencent.mm.plugin.appbrand.page.h7) r3     // Catch: java.lang.Throwable -> Lb6
            boolean r3 = r3.m1()     // Catch: java.lang.Throwable -> Lb6
            if (r3 != 0) goto L6d
            int r7 = r7 + 1
            goto L6d
        L82:
            monitor-exit(r0)
            ke.d1 r0 = ke.d1.f288582a
            java.util.HashMap r0 = ke.d1.f288583b
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
            r8 = r2
        L90:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La4
            java.lang.Object r1 = r0.next()
            ke.b1 r1 = (ke.b1) r1
            java.util.ArrayList r1 = r1.f288568f
            int r1 = r1.size()
            int r8 = r8 + r1
            goto L90
        La4:
            rd5.u0 r0 = rd5.t0.f344539d
            com.tencent.mm.plugin.appbrand.report.quality.o0 r9 = new com.tencent.mm.plugin.appbrand.report.quality.o0
            r1 = r9
            r2 = r10
            r3 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r10 = "QualityKVReporter_19941"
            rd5.t0 r0 = (rd5.t0) r0
            r0.h(r9, r10)
            return
        Lb6:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        Lb9:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        Lbc:
            r10 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lbc
            throw r10     // Catch: java.lang.Throwable -> Lbf
        Lbf:
            r10 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lbf
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.quality.r0.c(java.lang.String, int):void");
    }

    public static boolean d() {
        Boolean bool = f83219n;
        if (bool != null) {
            return bool.booleanValue();
        }
        int iNextInt = new Random().nextInt(100);
        m2.j("MicroMsg.QualitySampleHelper", "shouldReport:%d", Integer.valueOf(iNextInt));
        boolean z16 = true;
        if (iNextInt != 1 && !vs4.c.a()) {
            z16 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        f83219n = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public final void a(int i16) {
        q0 q0Var = new q0(null);
        q0Var.f83182a = i16;
        l1 l1Var = i1.f83120a;
        l1Var.getClass();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - l1Var.f83152d > 1000) {
            l1Var.a();
            l1Var.f83152d = jCurrentTimeMillis;
        }
        q0Var.f83183b = l1Var.b(i16).f83148d;
        ((ArrayList) this.f83225f).add(q0Var);
    }
}
