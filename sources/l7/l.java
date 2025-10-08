package l7;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class l implements t {

    /* renamed from: a, reason: collision with root package name */
    public final o7.b f296304a;

    /* renamed from: b, reason: collision with root package name */
    public final n7.b f296305b;

    /* renamed from: c, reason: collision with root package name */
    public u f296306c;

    /* renamed from: d, reason: collision with root package name */
    public HttpURLConnection f296307d;

    /* renamed from: e, reason: collision with root package name */
    public InputStream f296308e;

    public l(String str, o7.b bVar, n7.b bVar2) throws Throwable {
        bVar.getClass();
        this.f296304a = bVar;
        bVar2.getClass();
        this.f296305b = bVar2;
        u uVarA = ((o7.a) bVar).a(str);
        if (uVarA == null) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            uVarA = new u(str, -2147483648L, TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl));
        }
        this.f296306c = uVarA;
    }

    public void a() {
        HttpURLConnection httpURLConnection = this.f296307d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
            } catch (IllegalArgumentException e16) {
                e = e16;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e17) {
                e = e17;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() throws java.lang.Throwable {
        /*
            r8 = this;
            l7.u r0 = r8.f296306c
            java.lang.String r0 = r0.f296322a
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r8.e(r0, r2)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L49
            java.lang.String r1 = "Content-Length"
            java.lang.String r1 = r0.getHeaderField(r1)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            if (r1 != 0) goto L18
            r1 = -1
            goto L1c
        L18:
            long r1 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
        L1c:
            java.lang.String r4 = r0.getContentType()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            l7.u r5 = new l7.u     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            l7.u r6 = r8.f296306c     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            java.lang.String r6 = r6.f296322a     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            r5.<init>(r6, r1, r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            r8.f296306c = r5     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            o7.b r1 = r8.f296304a     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            o7.a r1 = (o7.a) r1     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            r1.b(r6, r5)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            l7.u r1 = r8.f296306c     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4a
            if (r3 == 0) goto L55
            r3.close()     // Catch: java.io.IOException -> L55
            goto L55
        L41:
            r1 = move-exception
            r7 = r3
            r3 = r0
            r0 = r7
            goto L59
        L46:
            r0 = move-exception
            r1 = r3
            goto L5d
        L49:
            r0 = r3
        L4a:
            l7.u r1 = r8.f296306c     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = r1.f296322a     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L53
            r3.close()     // Catch: java.io.IOException -> L53
        L53:
            if (r0 == 0) goto L58
        L55:
            r0.disconnect()
        L58:
            return
        L59:
            r7 = r3
            r3 = r0
            r0 = r1
            r1 = r7
        L5d:
            if (r3 == 0) goto L62
            r3.close()     // Catch: java.io.IOException -> L62
        L62:
            if (r1 == 0) goto L67
            r1.disconnect()
        L67:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.l.b():void");
    }

    public synchronized long c() {
        if (this.f296306c.f296323b == -2147483648L) {
            b();
        }
        return this.f296306c.f296323b;
    }

    public void d(long j16) throws IOException, r {
        try {
            HttpURLConnection httpURLConnectionE = e(j16, -1);
            this.f296307d = httpURLConnectionE;
            String contentType = httpURLConnectionE.getContentType();
            this.f296308e = new BufferedInputStream(this.f296307d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f296307d;
            int responseCode = httpURLConnection.getResponseCode();
            String headerField = httpURLConnection.getHeaderField("Content-Length");
            long j17 = headerField == null ? -1L : Long.parseLong(headerField);
            if (responseCode != 200) {
                j17 = responseCode == 206 ? j17 + j16 : this.f296306c.f296323b;
            }
            String str = this.f296306c.f296322a;
            u uVar = new u(str, j17, contentType);
            this.f296306c = uVar;
            ((o7.a) this.f296304a).b(str, uVar);
        } catch (IOException e16) {
            throw new r("Error opening connection for " + this.f296306c.f296322a + " with offset " + j16, e16);
        }
    }

    public final HttpURLConnection e(long j16, int i16) throws IOException, r {
        HttpURLConnection httpURLConnection;
        boolean z16;
        String headerField = this.f296306c.f296322a;
        int i17 = 0;
        do {
            if (j16 > 0) {
                new StringBuilder(" with offset ").append(j16);
            }
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            ((n7.a) this.f296305b).getClass();
            for (Map.Entry entry : new HashMap().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            if (j16 > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j16 + "-");
            }
            if (i16 > 0) {
                httpURLConnection.setConnectTimeout(i16);
                httpURLConnection.setReadTimeout(i16);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z16 = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z16) {
                headerField = httpURLConnection.getHeaderField("Location");
                i17++;
                httpURLConnection.disconnect();
            }
            if (i17 > 5) {
                throw new r("Too many redirects: " + i17);
            }
        } while (z16);
        return httpURLConnection;
    }

    public int f(byte[] bArr) throws r {
        InputStream inputStream = this.f296308e;
        if (inputStream == null) {
            throw new r("Error reading data from " + this.f296306c.f296322a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e16) {
            throw new n("Reading source " + this.f296306c.f296322a + " is interrupted", e16);
        } catch (IOException e17) {
            throw new r("Error reading data from " + this.f296306c.f296322a, e17);
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f296306c + "}";
    }

    public l(l lVar) {
        this.f296306c = lVar.f296306c;
        this.f296304a = lVar.f296304a;
        this.f296305b = lVar.f296305b;
    }
}
