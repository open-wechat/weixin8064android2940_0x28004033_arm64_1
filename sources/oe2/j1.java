package oe2;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes10.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f318971a = new j1();

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rj0.d a(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            java.lang.String r0 = "reDirector error [httpURLConnectionGet "
            java.lang.String r1 = "url"
            kotlin.jvm.internal.o.g(r9, r1)
            java.net.HttpURLConnection r9 = r8.b(r9)
            int r1 = r9.getResponseCode()
            r2 = 300(0x12c, float:4.2E-43)
            if (r1 < r2) goto L89
            r9.disconnect()
            java.lang.String r3 = "Finder.ImageDownloader"
            r4 = 0
            if (r1 == r2) goto L2f
            r5 = 301(0x12d, float:4.22E-43)
            if (r1 == r5) goto L2f
            r5 = 302(0x12e, float:4.23E-43)
            if (r1 == r5) goto L2f
            r5 = 303(0x12f, float:4.25E-43)
            if (r1 != r5) goto L29
            goto L2f
        L29:
            java.lang.String r9 = "dz[httpURLConnectionGet 300]"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r9, r4)
            return r4
        L2f:
            java.lang.String r5 = "location"
            java.lang.String r5 = r9.getHeaderField(r5)     // Catch: java.lang.Exception -> L73
            if (r5 == 0) goto L6f
            int r6 = r5.length()     // Catch: java.lang.Exception -> L73
            r7 = 1
            if (r6 != 0) goto L40
            r6 = r7
            goto L41
        L40:
            r6 = 0
        L41:
            r6 = r6 ^ r7
            if (r6 == 0) goto L45
            goto L46
        L45:
            r5 = r4
        L46:
            if (r5 == 0) goto L6f
            oe2.j1 r9 = oe2.j1.f318971a     // Catch: java.lang.Exception -> L73
            java.net.HttpURLConnection r9 = r9.b(r5)     // Catch: java.lang.Exception -> L73
            int r1 = r9.getResponseCode()     // Catch: java.lang.Exception -> L73
            if (r1 < r2) goto L6c
            r9.disconnect()     // Catch: java.lang.Exception -> L73
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L73
            r9.<init>(r0)     // Catch: java.lang.Exception -> L73
            r9.append(r1)     // Catch: java.lang.Exception -> L73
            r2 = 33
            r9.append(r2)     // Catch: java.lang.Exception -> L73
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L73
            com.tencent.mm.sdk.platformtools.m2.s(r3, r9, r4)     // Catch: java.lang.Exception -> L73
            return r4
        L6c:
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Exception -> L73
            goto L70
        L6f:
            r0 = r4
        L70:
            if (r0 != 0) goto L89
            return r4
        L73:
            r9 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r1)
            r0 = 93
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            j42.c.a(r9, r0)
            return r4
        L89:
            java.io.InputStream r0 = r9.getInputStream()
            java.lang.String r1 = r9.getContentType()
            byte[] r0 = kj0.h.a(r0)
            r9.disconnect()
            rj0.d r9 = new rj0.d
            rj0.c r2 = new rj0.c
            r2.<init>(r0)
            r9.<init>(r0, r1, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oe2.j1.a(java.lang.String):rj0.d");
    }

    public final HttpURLConnection b(String url) throws IOException {
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ImageDownloader", "[openConnection] url:".concat(url), null);
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        kotlin.jvm.internal.o.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ImageDownloader", "[openConnection] contentLength=" + httpURLConnection.getContentLength() + " responseCode=" + httpURLConnection.getResponseCode() + " responseMessage=" + httpURLConnection.getResponseMessage() + " url:" + url + ' ', null);
        return httpURLConnection;
    }
}
