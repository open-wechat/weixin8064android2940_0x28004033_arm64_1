package com.tencent.mm.plugin.scanner.model;

import android.graphics.RectF;
import com.tencent.mm.plugin.scanner.api.ScanImagePHashInfo;
import com.tencent.mm.protocal.protobuf.GoodsObject;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes13.dex */
public final class h1 {

    /* renamed from: a */
    public static final h1 f149559a;

    /* renamed from: b */
    public static boolean f149560b = true;

    /* renamed from: c */
    public static int f149561c = 0;

    /* renamed from: d */
    public static int f149562d = 12;

    /* renamed from: e */
    public static int f149563e = -1;

    /* renamed from: f */
    public static transient boolean f149564f;

    /* renamed from: g */
    public static boolean f149565g;

    /* renamed from: h */
    public static boolean f149566h;

    /* renamed from: i */
    public static r4 f149567i;

    /* renamed from: j */
    public static final ScanFastFocusEngineNative f149568j;

    /* renamed from: k */
    public static b1 f149569k;

    /* renamed from: l */
    public static int f149570l;

    /* renamed from: m */
    public static String f149571m;

    /* renamed from: n */
    public static boolean f149572n;

    /* renamed from: o */
    public static boolean f149573o;

    /* renamed from: p */
    public static final x1 f149574p;

    /* renamed from: q */
    public static int f149575q;

    /* renamed from: r */
    public static int f149576r;

    /* renamed from: s */
    public static long f149577s;

    /* renamed from: t */
    public static yn3.b f149578t;

    /* renamed from: u */
    public static long f149579u;

    /* renamed from: v */
    public static final oh5.g f149580v;

    /* renamed from: w */
    public static boolean f149581w;

    /* renamed from: x */
    public static boolean f149582x;

    /* renamed from: y */
    public static String f149583y;

    /* renamed from: z */
    public static String f149584z;

    static {
        h1 h1Var = new h1();
        f149559a = h1Var;
        f149568j = new ScanFastFocusEngineNative();
        f149569k = b1.f149490d;
        f149570l = -1;
        f149574p = new x1();
        f149579u = -1L;
        f149580v = oh5.h.a(c1.f149504d);
        h1Var.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x000b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Integer a(com.tencent.mm.plugin.scanner.model.h1 r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r7.getClass()
            java.util.regex.Pattern r7 = java.util.regex.Pattern.compile(r9)
            java.util.regex.Matcher r7 = r7.matcher(r8)
        Lb:
            boolean r8 = r7.find()
            r9 = 0
            if (r8 == 0) goto La7
            int r8 = r7.groupCount()
            if (r8 <= 0) goto Lb
            java.lang.String r0 = r7.group()
            java.lang.String r8 = "group(...)"
            kotlin.jvm.internal.o.f(r0, r8)
            java.lang.String r8 = "="
            java.lang.String[] r1 = new java.lang.String[]{r8}
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            java.util.List r8 = wk5.n0.b0(r0, r1, r2, r3, r4, r5)
            int r0 = r8.size()
            r1 = 2
            if (r0 < r1) goto Lb
            r0 = 0
            java.lang.Object r1 = ph5.n0.Y(r8, r0)
            java.lang.String r1 = (java.lang.String) r1
            r2 = 1
            java.lang.Object r8 = ph5.n0.Y(r8, r2)
            java.lang.String r8 = (java.lang.String) r8
            if (r1 == 0) goto L81
            if (r10 == 0) goto L4d
            boolean r1 = r1.contentEquals(r10)
            goto L7e
        L4d:
            boolean r3 = r10 instanceof java.lang.String
            if (r3 == 0) goto L56
            boolean r1 = kotlin.jvm.internal.o.b(r1, r10)
            goto L7e
        L56:
            if (r1 != r10) goto L59
            goto L7b
        L59:
            if (r10 == 0) goto L7d
            int r3 = r1.length()
            int r4 = r10.length()
            if (r3 == r4) goto L66
            goto L7d
        L66:
            int r3 = r1.length()
            r4 = r0
        L6b:
            if (r4 >= r3) goto L7b
            char r5 = r1.charAt(r4)
            char r6 = r10.charAt(r4)
            if (r5 == r6) goto L78
            goto L7d
        L78:
            int r4 = r4 + 1
            goto L6b
        L7b:
            r1 = r2
            goto L7e
        L7d:
            r1 = r0
        L7e:
            if (r1 != r2) goto L81
            goto L82
        L81:
            r2 = r0
        L82:
            if (r2 == 0) goto Lb
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "getScanProductServerConfigByKey key: "
            r7.<init>(r1)
            r7.append(r10)
            java.lang.String r10 = ", value: "
            r7.append(r10)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r10 = "MicroMsg.ScanFastFocusEngineManager"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r7, r9)
            int r7 = com.tencent.mm.sdk.platformtools.x8.D1(r8, r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
        La7:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.h1.a(com.tencent.mm.plugin.scanner.model.h1, java.lang.String, java.lang.String, java.lang.String):java.lang.Integer");
    }

    public static final ScanImagePHashInfo d(byte[] imageData, int i16, int i17, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(imageData, "imageData");
        if (!ScanFastFocusEngineNative.isSoLoaded()) {
            return null;
        }
        ScanFastFocusEngineNative scanFastFocusEngineNative = f149568j;
        if (f149571m == null) {
            r4 r4Var = f149567i;
            if (r4Var == null || (string = r4Var.getString("scan_config_phash_config", "")) == null) {
                string = "";
            }
            f149571m = string;
        }
        h1 h1Var = f149559a;
        if (h1Var.k(4)) {
            h1Var.o(4);
        }
        String str = f149571m;
        scanFastFocusEngineNative.setPHashConfig(str != null ? str : "");
        return scanFastFocusEngineNative.computeImagePHash(imageData, i16, i17, z16);
    }

    public static final GoodsObject e() {
        if (f149569k != b1.f149491e) {
            return null;
        }
        ScanFastFocusEngineNative scanFastFocusEngineNative = f149568j;
        float f16 = scanFastFocusEngineNative.cropObject.relative_minx;
        float f17 = scanFastFocusEngineNative.cropObject.relative_maxx;
        float f18 = scanFastFocusEngineNative.cropObject.relative_miny;
        float f19 = scanFastFocusEngineNative.cropObject.relative_maxy;
        return scanFastFocusEngineNative.cropObject;
    }

    public static final ScanFastFocusEngineNative f(int i16, float f16, float f17, float f18, float f19) {
        if (f149569k != b1.f149491e) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ScanFastFocusEngineNative scanFastFocusEngineNative = f149568j;
        scanFastFocusEngineNative.resetStatus();
        RectF rectFG = g(f16, f17, f18, f19);
        ScanFastFocusEngineNative cropYUVByTrackId = scanFastFocusEngineNative.getCropYUVByTrackId(i16, rectFG.left, rectFG.top, rectFG.right, rectFG.bottom);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(i16);
        byte[] bArr = cropYUVByTrackId.bestImageData;
        objArr[1] = bArr;
        objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : null;
        objArr[3] = Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
        objArr[4] = Integer.valueOf(scanFastFocusEngineNative.width);
        objArr[5] = Integer.valueOf(scanFastFocusEngineNative.height);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "getCropYUVByTrackId trackId: %s, result image: %s, yuv size: %d, cost: %d, width: %d, height: %d", objArr);
        return cropYUVByTrackId;
    }

    public static final RectF g(float f16, float f17, float f18, float f19) {
        float f26 = (f18 - f16) * 0.100000024f;
        float f27 = (f19 - f17) * 0.100000024f;
        return new RectF(Math.max(0.0f, f16 - f26), Math.max(0.0f, f17 - f27), Math.min(1.0f, f18 + f26), Math.min(1.0f, f19 + f27));
    }

    public static final byte[] h(byte[] yuvData, int i16) {
        kotlin.jvm.internal.o.g(yuvData, "yuvData");
        if (f149569k != b1.f149491e && f149569k != b1.f149492f) {
            return null;
        }
        ScanFastFocusEngineNative scanFastFocusEngineNative = f149568j;
        scanFastFocusEngineNative.fullImageData = null;
        ScanFastFocusEngineNative uploadFullYUVImage = scanFastFocusEngineNative.getUploadFullYUVImage(yuvData, i16, false, 30.0f);
        if (uploadFullYUVImage != null) {
            return uploadFullYUVImage.fullImageData;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:328:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04f1  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.scanner.model.b1 i(int r24, int r25, int r26, int r27, boolean r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 1491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.h1.i(int, int, int, int, boolean, boolean, boolean):com.tencent.mm.plugin.scanner.model.b1");
    }

    public static final boolean j() {
        if (f149569k == b1.f149491e) {
            return f149560b && !f149564f;
        }
        if (f149569k != b1.f149492f) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("needDetectByServer:");
        sb6.append(f149561c);
        sb6.append('/');
        int i16 = f149563e;
        if (i16 <= 0) {
            i16 = f149562d;
        }
        sb6.append(i16);
        sb6.append('/');
        sb6.append(f149564f);
        sb6.append('/');
        sb6.append(f149565g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", sb6.toString(), null);
        if (f149564f) {
            return false;
        }
        int i17 = f149561c;
        int i18 = f149563e;
        if (i17 < (i18 > 0 ? i18 : f149562d)) {
            return false;
        }
        if ((i18 > 0 ? i18 : f149562d) == i18) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 215);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 216);
        }
        if (f149565g) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 217);
            return false;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1259, 218);
        if (f149566h) {
            g0Var.y(1259, 219);
        }
        return true;
    }

    public static final void l() {
        if (f149569k == b1.f149491e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "release", null);
            ScanFastFocusEngineNative scanFastFocusEngineNative = f149568j;
            scanFastFocusEngineNative.resetStatus();
            scanFastFocusEngineNative.nativeRelease();
        }
        f149569k = b1.f149490d;
        f149561c = 0;
        f149564f = false;
        yn3.b bVar = f149578t;
        if (bVar != null) {
            int i16 = 0;
            long j16 = 0;
            for (Map.Entry entry : bVar.f437918b.entrySet()) {
                if (((yn3.a) entry.getValue()).f437915a != 0 && ((yn3.a) entry.getValue()).f437916b != 0) {
                    j16 += ((yn3.a) entry.getValue()).f437916b - ((yn3.a) entry.getValue()).f437915a;
                    i16++;
                }
            }
            Iterator it = ((ArrayList) bVar.f437919c).iterator();
            int iIntValue = 0;
            int i17 = 0;
            while (it.hasNext()) {
                iIntValue += ((Number) it.next()).intValue();
                i17++;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanProductPerformanceHelper", "dumpPerformance costTotal: %s, count: %s, average: %s, frameCost: %s, ave: %s, frameCount: %s", Long.valueOf(j16), Integer.valueOf(i16), Float.valueOf((j16 * 1.0f) / i16), Integer.valueOf(iIntValue), Float.valueOf((iIntValue * 1.0f) / i17), Integer.valueOf(i17));
        }
        yn3.b bVar2 = f149578t;
        if (bVar2 != null && f149577s == bVar2.f437917a) {
            bVar2.f437918b.clear();
        }
        f149577s = 0L;
        f149565g = false;
        f149583y = null;
        f149584z = null;
    }

    public static final void m(i1 task) {
        kotlin.jvm.internal.o.g(task, "task");
        ((rd5.t0) rd5.t0.f344539d).h(task, "AiScanImageDecodeQueue_decode_task");
    }

    public final int[] b(byte[] byteArray) {
        kotlin.jvm.internal.o.g(byteArray, "byteArray");
        ArrayList arrayList = new ArrayList(byteArray.length);
        for (byte b16 : byteArray) {
            arrayList.add(Integer.valueOf(b16));
        }
        return ph5.n0.P0(arrayList);
    }

    public final void c() {
        try {
            boolean zA = rg0.j1.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "initMMKV %s, mmkv: %s", Boolean.valueOf(zA), f149567i);
            if (zA && f149567i == null) {
                f149567i = r4.H(nt0.w1.s() + "_scan_config_mmkv");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanFastFocusEngineManager", e16, "checkInitMMKV exception", new Object[0]);
        }
    }

    public final boolean k(int i16) {
        long j16;
        r4 r4Var = f149567i;
        if (r4Var != null) {
            j16 = r4Var.getLong("scan_config_last_update_" + i16, 0L);
        } else {
            j16 = 0;
        }
        return j16 == 0 || (j16 > 0 && System.currentTimeMillis() - j16 >= 86400000);
    }

    public final void n(int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "saveUpdateScanConfigTime type: %d, timestamp: %d", Integer.valueOf(i16), Long.valueOf(j16));
        r4 r4Var = f149567i;
        if (r4Var != null) {
            r4Var.putLong("scan_config_last_update_" + i16, j16);
        }
    }

    public final void o(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "updateScanConfig type: %d", Integer.valueOf(i16));
        n(i16, System.currentTimeMillis());
        f1 f1Var = new f1(i16);
        hn3.e eVar = hn3.e.f263451d;
        ((rd5.t0) rd5.t0.f344539d).h(new hn3.d(i16, f1Var), "ScanConfigSync");
    }
}
