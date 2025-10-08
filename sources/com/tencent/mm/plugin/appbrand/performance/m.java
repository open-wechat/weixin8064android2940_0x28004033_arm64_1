package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static long f82266a;

    /* renamed from: b, reason: collision with root package name */
    public static long f82267b;

    /* renamed from: c, reason: collision with root package name */
    public static final List f82268c = Collections.synchronizedList(new LinkedList());

    /* renamed from: d, reason: collision with root package name */
    public static volatile Boolean f82269d = Boolean.FALSE;

    public static void a(String str, String str2, String str3, double d16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        e(str, str2, str3, "C", jCurrentTimeMillis, jCurrentTimeMillis, String.format("{\"%s\":%f}", str3, Double.valueOf(d16)));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(java.lang.String r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "dump file error: "
            boolean r1 = eo.i.b()
            java.lang.String r2 = "MicroMsg.AppBrandPerformanceTracer"
            r3 = 0
            r4 = 0
            if (r1 != 0) goto L12
            java.lang.String r10 = "dumpToFile error, SDCard is unavailable."
            com.tencent.mm.sdk.platformtools.m2.e(r2, r10, r3)
            return r4
        L12:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r5 = vj0.b.D()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r1.append(r5)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r5 = "appbrand/trace/"
            r1.append(r5)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            com.tencent.mm.vfs.r6 r5 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            boolean r1 = r5.m()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            if (r1 != 0) goto L35
            r5.H()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
        L35:
            java.lang.String r1 = "trace_%s_%d"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r6[r4] = r10     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            long r7 = com.tencent.mm.plugin.appbrand.performance.m.f82267b     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.Long r10 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r7 = 1
            r6[r7] = r10     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r10 = java.lang.String.format(r1, r6)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r1.<init>(r5, r10)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            com.tencent.mm.vfs.a7 r10 = new com.tencent.mm.vfs.a7     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r10.<init>(r1, r7)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r10.write(r11)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L60
            r10.close()     // Catch: java.lang.Exception -> L5a
        L5a:
            r4 = r7
            goto L7d
        L5c:
            r11 = move-exception
            r3 = r10
            r10 = r11
            goto L80
        L60:
            r11 = move-exception
            r9 = r11
            r11 = r10
            r10 = r9
            goto L69
        L65:
            r10 = move-exception
            goto L80
        L67:
            r10 = move-exception
            r11 = r3
        L69:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L7e
            r1.append(r10)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r10 = r1.toString()     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.e(r2, r10, r3)     // Catch: java.lang.Throwable -> L7e
            if (r11 == 0) goto L7d
            r11.close()     // Catch: java.lang.Exception -> L7d
        L7d:
            return r4
        L7e:
            r10 = move-exception
            r3 = r11
        L80:
            if (r3 == 0) goto L85
            r3.close()     // Catch: java.lang.Exception -> L85
        L85:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.performance.m.b(java.lang.String, java.lang.String):boolean");
    }

    public static synchronized Boolean c() {
        return f82269d;
    }

    public static void d() {
        m2.j("MicroMsg.AppBrandPerformanceTracer", "openAudits", null);
        boolean z16 = x8.f182599a;
        f82267b = System.currentTimeMillis();
        f82269d = Boolean.TRUE;
    }

    public static void e(String str, String str2, String str3, String str4, long j16, long j17, String str5) {
        if (c().booleanValue()) {
            l lVar = new l();
            lVar.f82259a = str;
            lVar.f82262d = str3;
            lVar.f82260b = str2;
            lVar.f82261c = str4;
            lVar.f82263e = j16;
            lVar.f82264f = j17;
            lVar.f82265g = str5 != null ? URLEncoder.encode(str5) : "";
            List list = f82268c;
            if (list.size() < 10000) {
                list.add(lVar);
            }
        }
    }

    public static void f(String str, String str2, long j16, long j17, String str3) {
        e(str, "Native", str2, "X", j16, j17, str3);
    }

    public static boolean g(String str, ArrayList arrayList) {
        StringBuilder sb6 = new StringBuilder();
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.endsWith("\n")) {
                sb6.append(str2);
            } else {
                sb6.append(str2);
                sb6.append("\n");
            }
        }
        return b(str, sb6.toString());
    }
}
