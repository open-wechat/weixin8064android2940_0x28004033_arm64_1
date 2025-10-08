package g71;

import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class n implements y {

    /* renamed from: v */
    public static final Pattern f236506v = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: w */
    public static final AtomicReference f236507w = new AtomicReference();

    /* renamed from: a */
    public final String f236508a;

    /* renamed from: b */
    public final boolean f236509b;

    /* renamed from: c */
    public final int f236510c;

    /* renamed from: d */
    public final int f236511d;

    /* renamed from: e */
    public final String f236512e;

    /* renamed from: f */
    public final j71.h f236513f;

    /* renamed from: g */
    public final HashMap f236514g;

    /* renamed from: h */
    public final j0 f236515h;

    /* renamed from: i */
    public final j71.d f236516i;

    /* renamed from: j */
    public i f236517j;

    /* renamed from: k */
    public HttpURLConnection f236518k;

    /* renamed from: l */
    public InputStream f236519l;

    /* renamed from: m */
    public boolean f236520m;

    /* renamed from: n */
    public long f236521n;

    /* renamed from: o */
    public long f236522o;

    /* renamed from: p */
    public long f236523p;

    /* renamed from: q */
    public long f236524q;

    /* renamed from: r */
    public long f236525r;

    /* renamed from: s */
    public String f236526s;

    /* renamed from: t */
    public long f236527t;

    /* renamed from: u */
    public String f236528u;

    public n(String str, j71.h hVar, j71.d dVar) {
        this(str, hVar, null, 30000, 12000, false, dVar);
    }

    @Override // g71.g
    public int a(byte[] bArr, int i16, int i17) throws q {
        try {
            m();
            return l(bArr, i16, i17);
        } catch (IOException e16) {
            throw new q(e16, this.f236517j);
        }
    }

    @Override // g71.g
    public long available() {
        return this.f236525r;
    }

    @Override // g71.g
    public long b(i iVar) {
        return k(iVar, null);
    }

    @Override // g71.g
    public h71.b c() {
        return h71.b.a(this.f236526s);
    }

    @Override // g71.g
    public void close() {
        j0 j0Var = this.f236515h;
        try {
            if (this.f236519l != null) {
                HttpURLConnection httpURLConnection = this.f236518k;
                long j16 = this.f236522o;
                if (j16 != -1) {
                    j16 -= this.f236524q;
                }
                j71.g.q(httpURLConnection, j16);
                try {
                    this.f236519l.close();
                    this.f236519l = null;
                } catch (IOException e16) {
                    throw new q(e16, this.f236517j);
                }
            }
        } finally {
            if (this.f236520m) {
                this.f236520m = false;
                if (j0Var != null) {
                    ((j) j0Var).b();
                }
            }
            e();
        }
    }

    @Override // g71.g
    public long d() {
        return this.f236527t;
    }

    public final void e() {
        HttpURLConnection httpURLConnection = this.f236518k;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.f236518k = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.HttpURLConnection f(java.net.URL r7, long r8, long r10, boolean r12) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.net.UnknownHostException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g71.n.f(java.net.URL, long, long, boolean):java.net.HttpURLConnection");
    }

    public j71.h g() {
        return this.f236513f;
    }

    public i h() {
        return this.f236517j;
    }

    public String i() {
        return this.f236528u + this.f236508a;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x014a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.HttpURLConnection j(g71.i r22) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyManagementException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g71.n.j(g71.i):java.net.HttpURLConnection");
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long k(g71.i r29, java.lang.String r30) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.lang.NumberFormatException, java.security.KeyManagementException {
        /*
            Method dump skipped, instructions count: 885
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g71.n.k(g71.i, java.lang.String):long");
    }

    public final int l(byte[] bArr, int i16, int i17) throws IOException {
        long j16 = this.f236522o;
        if (j16 != -1) {
            i17 = (int) Math.min(i17, j16 - this.f236524q);
        }
        if (i17 == 0) {
            return -1;
        }
        int i18 = this.f236519l.read(bArr, i16, i17);
        if (i18 == -1) {
            long j17 = this.f236522o;
            if (j17 == -1 || j17 == this.f236524q) {
                return -1;
            }
            throw new EOFException();
        }
        this.f236524q += i18;
        j0 j0Var = this.f236515h;
        if (j0Var != null) {
            ((j) j0Var).a(i18);
        }
        return i18;
    }

    public final void m() throws IOException {
        if (this.f236523p == this.f236521n) {
            return;
        }
        AtomicReference atomicReference = f236507w;
        byte[] bArr = (byte[]) atomicReference.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[4096];
        }
        i();
        while (true) {
            long j16 = this.f236523p;
            long j17 = this.f236521n;
            if (j16 == j17) {
                atomicReference.set(bArr);
                return;
            }
            int iMin = (int) Math.min(j17 - j16, bArr.length);
            i();
            int i16 = this.f236519l.read(bArr, 0, iMin);
            i();
            if (Thread.interrupted()) {
                throw new s("skipInternal interrupted", this.f236517j);
            }
            if (i16 == -1) {
                throw new EOFException();
            }
            this.f236523p += i16;
            j0 j0Var = this.f236515h;
            if (j0Var != null) {
                ((j) j0Var).a(i16);
            }
        }
    }

    public n(String str, j71.h hVar, j0 j0Var, int i16, int i17, boolean z16, j71.d dVar) {
        this.f236508a = "DefaultHttpDataSource";
        this.f236525r = -1L;
        this.f236527t = -1L;
        this.f236528u = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f236512e = str;
        this.f236513f = hVar;
        this.f236515h = j0Var;
        this.f236514g = new HashMap();
        this.f236510c = i16;
        this.f236511d = i17;
        this.f236509b = z16;
        this.f236516i = dVar;
    }
}
