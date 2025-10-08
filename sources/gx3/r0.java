package gx3;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class r0 {

    /* renamed from: b */
    public static final boolean f256901b;

    /* renamed from: c */
    public static final boolean f256902c;

    /* renamed from: a */
    public static final r0 f256900a = new r0();

    /* renamed from: d */
    public static final ConcurrentLinkedDeque f256903d = new ConcurrentLinkedDeque();

    /* renamed from: e */
    public static final Object f256904e = new Object();

    /* renamed from: f */
    public static final Object f256905f = new Object();

    /* renamed from: g */
    public static String f256906g = "";

    /* renamed from: h */
    public static int f256907h = -1;

    static {
        oy1.e eVar = (oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class));
        f256901b = eVar.Na(iw1.d0.clicfg_sns_image_report_normal, false);
        f256902c = eVar.Na(iw1.d0.clicfg_sns_image_report_control, true);
    }

    public static final void a(r0 r0Var, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("access$checkFlushReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        r0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkFlushReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        ConcurrentLinkedDeque concurrentLinkedDeque = f256903d;
        if (concurrentLinkedDeque.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("checkFlushReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iMax = Math.max(50, concurrentLinkedDeque.size());
            m2.j("MicroMsg.Image.SnsImageLoadReporter", "checkFlushReport, size:" + concurrentLinkedDeque.size() + ", limit:" + iMax, null);
            if (concurrentLinkedDeque.size() > iMax) {
                SnsMethodCalculate.markEndTimeMs("checkFlushReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            } else {
                do {
                    a aVar = (a) ph5.n0.W(concurrentLinkedDeque);
                    concurrentLinkedDeque.removeFirst();
                    if (aVar != null) {
                        if (z16) {
                            r0Var.q(aVar, j.f256864p);
                        }
                        r0Var.n(aVar);
                    }
                } while (concurrentLinkedDeque.size() > 0);
                m2.j("MicroMsg.Image.SnsImageLoadReporter", "checkFlushReport cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                SnsMethodCalculate.markEndTimeMs("checkFlushReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$checkFlushReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0063 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final gx3.a b(gx3.r0 r11, java.lang.String r12) {
        /*
            java.lang.String r0 = "access$checkReportData"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r11.getClass()
            java.lang.String r11 = "checkReportData"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r0)
            java.lang.Object r11 = gx3.r0.f256904e
            monitor-enter(r11)
            gx3.r0 r0 = gx3.r0.f256900a     // Catch: java.lang.Throwable -> L7d
            boolean r1 = r0.i()     // Catch: java.lang.Throwable -> L7d
            r2 = 0
            if (r1 != 0) goto L26
            monitor-exit(r11)
            java.lang.String r11 = "checkReportData"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            goto L75
        L26:
            gx3.a r1 = r0.l(r12)     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L6c
            java.lang.String r1 = "_"
            r3 = 2
            r4 = 0
            boolean r1 = wk5.n0.A(r12, r1, r4, r3, r2)     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L63
            r1 = 1
            java.lang.String[] r6 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = "_"
            r6[r4] = r1     // Catch: java.lang.Throwable -> L7d
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r12
            java.util.List r12 = wk5.n0.b0(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L7d
            boolean r1 = r12.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L63
            java.lang.Object r12 = r12.next()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> L7d
            gx3.a r2 = r0.l(r12)     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r11)
            java.lang.String r11 = "checkReportData"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            goto L75
        L63:
            monitor-exit(r11)
            java.lang.String r11 = "checkReportData"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            goto L75
        L6c:
            monitor-exit(r11)
            java.lang.String r11 = "checkReportData"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            r2 = r1
        L75:
            java.lang.String r11 = "access$checkReportData"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            return r2
        L7d:
            r12 = move-exception
            monitor-exit(r11)
            java.lang.String r11 = "checkReportData"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: gx3.r0.b(gx3.r0, java.lang.String):gx3.a");
    }

    public static final void c(r0 r0Var) {
        SnsMethodCalculate.markStartTimeMs("access$endSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        r0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("endSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        synchronized (f256905f) {
            try {
                m2.j("MicroMsg.Image.SnsImageLoadReporter", "endSession:" + f256906g, null);
                f256906g = "";
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("endSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("endSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        SnsMethodCalculate.markEndTimeMs("access$endSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final /* synthetic */ Object d() {
        SnsMethodCalculate.markStartTimeMs("access$getDataListLock$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        Object obj = f256904e;
        SnsMethodCalculate.markEndTimeMs("access$getDataListLock$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        return obj;
    }

    public static final /* synthetic */ ConcurrentLinkedDeque e() {
        SnsMethodCalculate.markStartTimeMs("access$getReportDataList$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        ConcurrentLinkedDeque concurrentLinkedDeque = f256903d;
        SnsMethodCalculate.markEndTimeMs("access$getReportDataList$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        return concurrentLinkedDeque;
    }

    public static final /* synthetic */ void f(r0 r0Var, a aVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("access$reportData", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        r0Var.n(aVar);
        SnsMethodCalculate.markEndTimeMs("access$reportData", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final /* synthetic */ void g(r0 r0Var, a aVar, j jVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("access$updateStageCost", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        r0Var.q(aVar, jVar);
        SnsMethodCalculate.markEndTimeMs("access$updateStageCost", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final void h(String mediaId, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("callbackToUI", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.N("SnsImageLoadReporter", new u(mediaId, i16, i17));
        SnsMethodCalculate.markEndTimeMs("callbackToUI", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final void j(String mediaId, int i16) {
        SnsMethodCalculate.markStartTimeMs("downloadFinished", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.N("SnsImageLoadReporter", new z(mediaId, i16));
        SnsMethodCalculate.markEndTimeMs("downloadFinished", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final void m(String mediaId) {
        SnsMethodCalculate.markStartTimeMs("loadHitCache", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.N("SnsImageLoadReporter", new d0(mediaId));
        SnsMethodCalculate.markEndTimeMs("loadHitCache", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final void o(String mediaId) {
        SnsMethodCalculate.markStartTimeMs("showBitmapSuccess", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.Image.SnsImageLoadReporter", "showBitmapSuccess media:".concat(mediaId), null);
        ah0.v.N("SnsImageLoadReporter", new m0(mediaId));
        SnsMethodCalculate.markEndTimeMs("showBitmapSuccess", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public static final void p(String str, String mediaId, int i16, String fromScene, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("startLoad", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        ah0.v.N("SnsImageLoadReporter", new p0(mediaId, i16, fromScene, z16, str, z17));
        SnsMethodCalculate.markEndTimeMs("startLoad", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }

    public final boolean i() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        synchronized (f256905f) {
            try {
                z16 = f256906g.length() > 0;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        return z16;
    }

    public final String k(String str) {
        SnsMethodCalculate.markStartTimeMs("encryptContent", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        if (str == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("encryptContent", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            return "";
        }
        if (str.length() <= 2) {
            SnsMethodCalculate.markEndTimeMs("encryptContent", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(wk5.p0.u0(str));
        sb6.append('*');
        sb6.append(str.length());
        sb6.append('*');
        sb6.append(wk5.p0.x0(str));
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("encryptContent", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        return string;
    }

    public final a l(String str) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        Iterator it = f256903d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((a) next).a(), str)) {
                break;
            }
        }
        a aVar = (a) next;
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0058, code lost:
    
        if (r5 == 0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(gx3.a r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gx3.r0.n(gx3.a):void");
    }

    public final void q(a aVar, j jVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("updateStageCost", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        if (aVar.b() != jVar) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            SnsMethodCalculate.markStartTimeMs("getStartLoadTick", "com.tencent.mm.plugin.sns.report.Data");
            long j16 = aVar.f256830o;
            SnsMethodCalculate.markEndTimeMs("getStartLoadTick", "com.tencent.mm.plugin.sns.report.Data");
            long j17 = jElapsedRealtime - j16;
            SnsMethodCalculate.markStartTimeMs("setStage", "com.tencent.mm.plugin.sns.report.Data");
            kotlin.jvm.internal.o.g(jVar, "<set-?>");
            aVar.f256820e = jVar;
            SnsMethodCalculate.markEndTimeMs("setStage", "com.tencent.mm.plugin.sns.report.Data");
            SnsMethodCalculate.markStartTimeMs("getStageCost", "com.tencent.mm.plugin.sns.report.Data");
            JSONObject jSONObject = aVar.f256823h;
            SnsMethodCalculate.markEndTimeMs("getStageCost", "com.tencent.mm.plugin.sns.report.Data");
            jSONObject.put(jVar.toString(), j17);
            m2.j("MicroMsg.Image.SnsImageLoadReporter", "media:" + aVar.a() + " updateStageCost:" + jVar, null);
        }
        SnsMethodCalculate.markEndTimeMs("updateStageCost", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
    }
}
