package kw1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;

/* loaded from: classes8.dex */
public abstract class i {

    /* renamed from: a */
    public static Boolean f294362a;

    /* renamed from: b */
    public static Boolean f294363b;

    public static void a(String str, String str2) {
        if (g()) {
            m2.j(str, str2, null);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (g()) {
            m2.j(str, str2, objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0049 A[PHI: r7
  0x0049: PHI (r7v6 java.net.HttpURLConnection) = (r7v3 java.net.HttpURLConnection), (r7v4 java.net.HttpURLConnection), (r7v8 java.net.HttpURLConnection) binds: [B:72:0x0069, B:76:0x0082, B:64:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008e  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(java.lang.String r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "[EdgeComputingUtils] downloadAsString throw Exception : "
            java.lang.String r1 = "EdgeComputingUtils"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L4f java.net.MalformedURLException -> L6a
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L4f java.net.MalformedURLException -> L6a
            java.net.URLConnection r7 = r4.openConnection()     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L4f java.net.MalformedURLException -> L6a
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L4f java.net.MalformedURLException -> L6a
            if (r7 == 0) goto L47
            r7.connect()     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            int r4 = r7.getResponseCode()     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 != r5) goto L47
            java.io.InputStream r4 = r7.getInputStream()     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            if (r4 == 0) goto L47
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            r6.<init>(r4)     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            r5.<init>(r6)     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
        L32:
            java.lang.String r6 = r5.readLine()     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            if (r6 == 0) goto L3c
            r2.append(r6)     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            goto L32
        L3c:
            r5.close()     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            r4.close()     // Catch: java.io.IOException -> L43 java.net.MalformedURLException -> L45 java.lang.Throwable -> L8a
            goto L47
        L43:
            r4 = move-exception
            goto L51
        L45:
            r4 = move-exception
            goto L6c
        L47:
            if (r7 == 0) goto L85
        L49:
            r7.disconnect()
            goto L85
        L4d:
            r0 = move-exception
            goto L8c
        L4f:
            r4 = move-exception
            r7 = r3
        L51:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r5.<init>()     // Catch: java.lang.Throwable -> L8a
            r5.append(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L8a
            r5.append(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L8a
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)     // Catch: java.lang.Throwable -> L8a
            if (r7 == 0) goto L85
            goto L49
        L6a:
            r4 = move-exception
            r7 = r3
        L6c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r5.<init>()     // Catch: java.lang.Throwable -> L8a
            r5.append(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L8a
            r5.append(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L8a
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)     // Catch: java.lang.Throwable -> L8a
            if (r7 == 0) goto L85
            goto L49
        L85:
            java.lang.String r7 = r2.toString()
            return r7
        L8a:
            r0 = move-exception
            r3 = r7
        L8c:
            if (r3 == 0) goto L91
            r3.disconnect()
        L91:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kw1.i.c(java.lang.String):java.lang.String");
    }

    public static r4 d() {
        return r4.H("mmkv_name_edge_computing_config_" + qy1.d.g().m());
    }

    public static r4 e() {
        return r4.H("mmkv_name_edge_computing_default_" + qy1.d.g().m());
    }

    public static r4 f() {
        return r4.H("mmkv_name_edge_computing_realtime_report_" + qy1.d.g().m());
    }

    public static boolean g() {
        if (f294363b == null) {
            f294363b = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_edge_computing_debug_mode, false));
            m2.j("EdgeComputingUtils", "[EdgeComputingUtils] isDebugMode : " + f294363b, null);
        }
        String str = z.f182616a;
        if (vs4.c.a()) {
            f294363b = Boolean.TRUE;
        }
        return f294363b.booleanValue();
    }

    public static boolean h() {
        if (f294362a == null) {
            f294362a = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_edge_computing_cloud_switch, true));
            m2.j("EdgeComputingUtils", "[EdgeComputingUtils] isOpenEdgeComputing cloudSwitch : " + f294362a, null);
        }
        return f294362a.booleanValue();
    }
}
