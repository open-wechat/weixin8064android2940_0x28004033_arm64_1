package h9;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class s implements b0 {

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f260023p = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: q, reason: collision with root package name */
    public static final AtomicReference f260024q = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f260025a;

    /* renamed from: b, reason: collision with root package name */
    public final int f260026b;

    /* renamed from: c, reason: collision with root package name */
    public final int f260027c;

    /* renamed from: d, reason: collision with root package name */
    public final String f260028d;

    /* renamed from: e, reason: collision with root package name */
    public final a0 f260029e;

    /* renamed from: f, reason: collision with root package name */
    public final a0 f260030f;

    /* renamed from: g, reason: collision with root package name */
    public final m0 f260031g;

    /* renamed from: h, reason: collision with root package name */
    public n f260032h;

    /* renamed from: i, reason: collision with root package name */
    public HttpURLConnection f260033i;

    /* renamed from: j, reason: collision with root package name */
    public InputStream f260034j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f260035k;

    /* renamed from: l, reason: collision with root package name */
    public long f260036l;

    /* renamed from: m, reason: collision with root package name */
    public long f260037m;

    /* renamed from: n, reason: collision with root package name */
    public long f260038n;

    /* renamed from: o, reason: collision with root package name */
    public long f260039o;

    public s(String str, j9.r rVar, m0 m0Var, int i16, int i17, boolean z16, a0 a0Var) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f260028d = str;
        this.f260031g = m0Var;
        this.f260030f = new a0();
        this.f260026b = i16;
        this.f260027c = i17;
        this.f260025a = z16;
        this.f260029e = a0Var;
    }

    public static void f(HttpURLConnection httpURLConnection, long j16) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16 = j9.d0.f278579a;
        if (i16 == 19 || i16 == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j16 == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j16 <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if (name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream") || name.equals("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream")) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: IOException -> 0x0044, TryCatch #0 {IOException -> 0x0044, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x0010, B:10:0x001b, B:11:0x0021, B:13:0x0029, B:16:0x0030, B:17:0x0035, B:18:0x0036, B:20:0x0040), top: B:25:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: IOException -> 0x0044, TryCatch #0 {IOException -> 0x0044, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x0010, B:10:0x001b, B:11:0x0021, B:13:0x0029, B:16:0x0030, B:17:0x0035, B:18:0x0036, B:20:0x0040), top: B:25:0x0000 }] */
    @Override // h9.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(byte[] r9, int r10, int r11) throws java.io.IOException {
        /*
            r8 = this;
            r8.g()     // Catch: java.io.IOException -> L44
            if (r11 != 0) goto L7
            r9 = 0
            goto L43
        L7:
            long r0 = r8.f260037m     // Catch: java.io.IOException -> L44
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = -1
            if (r4 == 0) goto L21
            long r6 = r8.f260039o     // Catch: java.io.IOException -> L44
            long r0 = r0 - r6
            r6 = 0
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 != 0) goto L1b
        L19:
            r9 = r5
            goto L43
        L1b:
            long r6 = (long) r11     // Catch: java.io.IOException -> L44
            long r0 = java.lang.Math.min(r6, r0)     // Catch: java.io.IOException -> L44
            int r11 = (int) r0     // Catch: java.io.IOException -> L44
        L21:
            java.io.InputStream r0 = r8.f260034j     // Catch: java.io.IOException -> L44
            int r9 = r0.read(r9, r10, r11)     // Catch: java.io.IOException -> L44
            if (r9 != r5) goto L36
            long r9 = r8.f260037m     // Catch: java.io.IOException -> L44
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 != 0) goto L30
            goto L19
        L30:
            java.io.EOFException r9 = new java.io.EOFException     // Catch: java.io.IOException -> L44
            r9.<init>()     // Catch: java.io.IOException -> L44
            throw r9     // Catch: java.io.IOException -> L44
        L36:
            long r10 = r8.f260039o     // Catch: java.io.IOException -> L44
            long r0 = (long) r9     // Catch: java.io.IOException -> L44
            long r10 = r10 + r0
            r8.f260039o = r10     // Catch: java.io.IOException -> L44
            h9.m0 r10 = r8.f260031g     // Catch: java.io.IOException -> L44
            if (r10 == 0) goto L43
            r10.a(r8, r9)     // Catch: java.io.IOException -> L44
        L43:
            return r9
        L44:
            r9 = move-exception
            h9.y r10 = new h9.y
            h9.n r11 = r8.f260032h
            r0 = 2
            r10.<init>(r9, r11, r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: h9.s.a(byte[], int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    @Override // h9.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long b(h9.n r14) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h9.s.b(h9.n):long");
    }

    public final void c() {
        HttpURLConnection httpURLConnection = this.f260033i;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
            }
            this.f260033i = null;
        }
    }

    @Override // h9.k
    public void close() {
        m0 m0Var = this.f260031g;
        try {
            if (this.f260034j != null) {
                HttpURLConnection httpURLConnection = this.f260033i;
                long j16 = this.f260037m;
                if (j16 != -1) {
                    j16 -= this.f260039o;
                }
                f(httpURLConnection, j16);
                try {
                    this.f260034j.close();
                } catch (IOException e16) {
                    throw new y(e16, this.f260032h, 3);
                }
            }
        } finally {
            this.f260034j = null;
            c();
            if (this.f260035k) {
                this.f260035k = false;
                if (m0Var != null) {
                    m0Var.b(this);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.HttpURLConnection d(h9.n r19) throws java.io.IOException {
        /*
            r18 = this;
            r0 = r19
            java.net.URL r1 = new java.net.URL
            android.net.Uri r2 = r0.f259990a
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            byte[] r2 = r0.f259991b
            long r12 = r0.f259993d
            long r14 = r0.f259994e
            int r0 = r0.f259996g
            r3 = 1
            r0 = r0 & r3
            r4 = 0
            if (r0 != r3) goto L1d
            r16 = r3
            goto L1f
        L1d:
            r16 = r4
        L1f:
            r11 = r18
            boolean r0 = r11.f260025a
            if (r0 != 0) goto L31
            r8 = 1
            r0 = r18
            r3 = r12
            r5 = r14
            r7 = r16
            java.net.HttpURLConnection r0 = r0.e(r1, r2, r3, r5, r7, r8)
            return r0
        L31:
            int r0 = r4 + 1
            r3 = 20
            if (r4 > r3) goto Lae
            r17 = 0
            r3 = r18
            r4 = r1
            r5 = r2
            r6 = r12
            r8 = r14
            r10 = r16
            r11 = r17
            java.net.HttpURLConnection r3 = r3.e(r4, r5, r6, r8, r10, r11)
            int r4 = r3.getResponseCode()
            r5 = 300(0x12c, float:4.2E-43)
            if (r4 == r5) goto L67
            r5 = 301(0x12d, float:4.22E-43)
            if (r4 == r5) goto L67
            r5 = 302(0x12e, float:4.23E-43)
            if (r4 == r5) goto L67
            r5 = 303(0x12f, float:4.25E-43)
            if (r4 == r5) goto L67
            if (r2 != 0) goto L66
            r2 = 307(0x133, float:4.3E-43)
            if (r4 == r2) goto L67
            r2 = 308(0x134, float:4.32E-43)
            if (r4 != r2) goto L66
            goto L67
        L66:
            return r3
        L67:
            java.lang.String r2 = "Location"
            java.lang.String r2 = r3.getHeaderField(r2)
            r3.disconnect()
            if (r2 == 0) goto La6
            java.net.URL r3 = new java.net.URL
            r3.<init>(r1, r2)
            java.lang.String r1 = r3.getProtocol()
            java.lang.String r2 = "https"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto La0
            java.lang.String r2 = "http"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L8c
            goto La0
        L8c:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported protocol redirect: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        La0:
            r2 = 0
            r11 = r18
            r4 = r0
            r1 = r3
            goto L31
        La6:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r1 = "Null location redirect"
            r0.<init>(r1)
            throw r0
        Lae:
            java.net.NoRouteToHostException r1 = new java.net.NoRouteToHostException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Too many redirects: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h9.s.d(h9.n):java.net.HttpURLConnection");
    }

    public final HttpURLConnection e(URL url, byte[] bArr, long j16, long j17, boolean z16, boolean z17) throws IOException {
        Map map;
        Map map2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f260026b);
        httpURLConnection.setReadTimeout(this.f260027c);
        a0 a0Var = this.f260029e;
        if (a0Var != null) {
            synchronized (a0Var) {
                if (a0Var.f259948b == null) {
                    a0Var.f259948b = Collections.unmodifiableMap(new HashMap(a0Var.f259947a));
                }
                map2 = a0Var.f259948b;
            }
            for (Map.Entry entry : map2.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        a0 a0Var2 = this.f260030f;
        synchronized (a0Var2) {
            if (a0Var2.f259948b == null) {
                a0Var2.f259948b = Collections.unmodifiableMap(new HashMap(a0Var2.f259947a));
            }
            map = a0Var2.f259948b;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
        }
        if (j16 != 0 || j17 != -1) {
            String str = "bytes=" + j16 + "-";
            if (j17 != -1) {
                str = str + ((j16 + j17) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.f260028d);
        if (!z16) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z17);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod("POST");
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final void g() throws IOException {
        if (this.f260038n == this.f260036l) {
            return;
        }
        AtomicReference atomicReference = f260024q;
        byte[] bArr = (byte[]) atomicReference.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[4096];
        }
        while (true) {
            long j16 = this.f260038n;
            long j17 = this.f260036l;
            if (j16 == j17) {
                atomicReference.set(bArr);
                return;
            }
            int i16 = this.f260034j.read(bArr, 0, (int) Math.min(j17 - j16, bArr.length));
            if (Thread.interrupted()) {
                throw new InterruptedIOException();
            }
            if (i16 == -1) {
                throw new EOFException();
            }
            this.f260038n += i16;
            m0 m0Var = this.f260031g;
            if (m0Var != null) {
                m0Var.a(this, i16);
            }
        }
    }

    @Override // h9.k
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f260033i;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }
}
