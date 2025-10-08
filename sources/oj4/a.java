package oj4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f320256a = new a();

    /* JADX WARN: Removed duplicated region for block: B:117:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195 A[Catch: all -> 0x018f, TryCatch #9 {all -> 0x018f, blocks: (B:66:0x0186, B:74:0x0195, B:78:0x0200, B:86:0x022d, B:87:0x0235, B:88:0x0241, B:89:0x0249, B:90:0x0251, B:95:0x0262, B:77:0x01f6, B:97:0x0267), top: B:127:0x0186 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0267 A[Catch: all -> 0x018f, TRY_LEAVE, TryCatch #9 {all -> 0x018f, blocks: (B:66:0x0186, B:74:0x0195, B:78:0x0200, B:86:0x022d, B:87:0x0235, B:88:0x0241, B:89:0x0249, B:90:0x0251, B:95:0x0262, B:77:0x01f6, B:97:0x0267), top: B:127:0x0186 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.xweb.y0 a(java.lang.String r24) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oj4.a.a(java.lang.String):com.tencent.xweb.y0");
    }

    public final HttpURLConnection b(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            o.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Throwable th6) {
            m2.e("AdH5ContentFetcher", "getConnection, exp=" + th6, null);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0011 A[Catch: all -> 0x000c, TRY_LEAVE, TryCatch #0 {all -> 0x000c, blocks: (B:4:0x0003, B:12:0x0011), top: B:16:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.xweb.y0 c(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Le
            int r1 = r7.length()     // Catch: java.lang.Throwable -> Lc
            if (r1 != 0) goto La
            goto Le
        La:
            r1 = 0
            goto Lf
        Lc:
            r7 = move-exception
            goto L2d
        Le:
            r1 = 1
        Lf:
            if (r1 != 0) goto L40
            com.tencent.xweb.y0 r1 = new com.tencent.xweb.y0     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "text/html"
            java.lang.String r3 = "utf-8"
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> Lc
            java.nio.charset.Charset r5 = wk5.c.f393260a     // Catch: java.lang.Throwable -> Lc
            byte[] r7 = r7.getBytes(r5)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r7, r5)     // Catch: java.lang.Throwable -> Lc
            r4.<init>(r7)     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        L2d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getResponse, exp="
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r1 = "AdH5ContentFetcher"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r7, r0)
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oj4.a.c(java.lang.String):com.tencent.xweb.y0");
    }

    public final String d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i16 = inputStream.read(bArr);
                if (i16 <= 0) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i16);
            } catch (Throwable th6) {
                try {
                    m2.e("AdH5ContentFetcher", "readStringFromStream, exp=" + th6, null);
                    try {
                        bufferedOutputStream.close();
                    } catch (Exception e16) {
                        m2.e("AdH5ContentFetcher", "readStringFromStream, bufferOs.close exp=" + e16, null);
                    }
                    try {
                        inputStream.close();
                        return "";
                    } catch (Exception e17) {
                        m2.e("AdH5ContentFetcher", "readStringFromStream, is.close exp=" + e17, null);
                        return "";
                    }
                } catch (Throwable th7) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Exception e18) {
                        m2.e("AdH5ContentFetcher", "readStringFromStream, bufferOs.close exp=" + e18, null);
                    }
                    try {
                        inputStream.close();
                        throw th7;
                    } catch (Exception e19) {
                        m2.e("AdH5ContentFetcher", "readStringFromStream, is.close exp=" + e19, null);
                        throw th7;
                    }
                }
            }
        }
        bufferedOutputStream.flush();
        String string = byteArrayOutputStream.toString(rv.f32703b);
        o.f(string, "toString(...)");
        try {
            bufferedOutputStream.close();
        } catch (Exception e26) {
            m2.e("AdH5ContentFetcher", "readStringFromStream, bufferOs.close exp=" + e26, null);
        }
        try {
            inputStream.close();
        } catch (Exception e27) {
            m2.e("AdH5ContentFetcher", "readStringFromStream, is.close exp=" + e27, null);
        }
        return string;
    }
}
