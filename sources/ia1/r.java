package ia1;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes8.dex */
public class r {
    public final boolean A;
    public final boolean B;

    /* renamed from: a, reason: collision with root package name */
    public final int f268826a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f268827b;

    /* renamed from: c, reason: collision with root package name */
    public String f268828c;

    /* renamed from: d, reason: collision with root package name */
    public final String f268829d;

    /* renamed from: e, reason: collision with root package name */
    public final n f268830e;

    /* renamed from: f, reason: collision with root package name */
    public Map f268831f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f268832g;

    /* renamed from: i, reason: collision with root package name */
    public String f268834i;

    /* renamed from: j, reason: collision with root package name */
    public String f268835j;

    /* renamed from: k, reason: collision with root package name */
    public HttpURLConnection f268836k;

    /* renamed from: l, reason: collision with root package name */
    public String f268837l;

    /* renamed from: n, reason: collision with root package name */
    public String f268839n;

    /* renamed from: q, reason: collision with root package name */
    public boolean f268842q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f268843r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f268844s;

    /* renamed from: u, reason: collision with root package name */
    public boolean f268846u;

    /* renamed from: w, reason: collision with root package name */
    public String f268848w;

    /* renamed from: x, reason: collision with root package name */
    public int f268849x;

    /* renamed from: y, reason: collision with root package name */
    public final String f268850y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f268851z;

    /* renamed from: h, reason: collision with root package name */
    public int f268833h = 15;

    /* renamed from: o, reason: collision with root package name */
    public Runnable f268840o = null;

    /* renamed from: p, reason: collision with root package name */
    public boolean f268841p = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f268845t = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f268847v = false;

    /* renamed from: m, reason: collision with root package name */
    public final long f268838m = System.currentTimeMillis();

    public r(String str, byte[] bArr, int i16, n nVar, String str2, boolean z16, boolean z17, boolean z18, boolean z19, String str3, int i17, String str4, boolean z26, boolean z27, boolean z28) {
        this.f268842q = false;
        this.f268843r = false;
        this.f268844s = false;
        this.f268846u = false;
        this.f268851z = false;
        this.B = false;
        this.f268828c = str;
        this.f268827b = bArr;
        this.f268830e = nVar;
        this.f268826a = i16;
        this.f268829d = str2;
        this.f268842q = z16;
        this.f268843r = z17;
        this.f268846u = z19;
        this.f268844s = z18;
        this.f268848w = str3;
        this.f268849x = i17;
        this.f268850y = str4;
        this.f268851z = z26;
        this.A = z27;
        this.B = z28;
    }

    public n a() {
        return this.f268830e;
    }

    public int b() {
        return this.f268833h;
    }

    public int c() {
        return (int) (System.currentTimeMillis() - this.f268838m);
    }

    public long d() {
        if (this.f268827b != null) {
            return r0.length;
        }
        return 0L;
    }

    public ArrayList e() {
        return this.f268832g;
    }

    public String f() {
        return this.f268839n;
    }

    public Map g() {
        return this.f268831f;
    }

    public String h() {
        return this.f268829d;
    }

    public byte[] i() {
        return this.f268827b;
    }

    public String j() {
        return this.f268834i;
    }

    public String k() {
        return this.f268835j;
    }

    public int l() {
        return this.f268826a;
    }

    public String m() {
        return this.f268828c;
    }

    public void n(int i16) {
        this.f268833h = i16;
    }

    public void o(HttpURLConnection httpURLConnection) {
        this.f268836k = httpURLConnection;
    }

    public void p(String str) {
        this.f268828c = str;
    }
}
