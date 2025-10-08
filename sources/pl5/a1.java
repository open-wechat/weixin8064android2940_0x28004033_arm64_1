package pl5;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class a1 implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final w0 f328430d;

    /* renamed from: e, reason: collision with root package name */
    public final r0 f328431e;

    /* renamed from: f, reason: collision with root package name */
    public final int f328432f;

    /* renamed from: g, reason: collision with root package name */
    public final String f328433g;

    /* renamed from: h, reason: collision with root package name */
    public final g0 f328434h;

    /* renamed from: i, reason: collision with root package name */
    public final i0 f328435i;

    /* renamed from: m, reason: collision with root package name */
    public final c1 f328436m;

    /* renamed from: n, reason: collision with root package name */
    public final a1 f328437n;

    /* renamed from: o, reason: collision with root package name */
    public final a1 f328438o;

    /* renamed from: p, reason: collision with root package name */
    public final a1 f328439p;

    /* renamed from: q, reason: collision with root package name */
    public final long f328440q;

    /* renamed from: r, reason: collision with root package name */
    public final long f328441r;

    /* renamed from: s, reason: collision with root package name */
    public volatile l f328442s;

    public a1(z0 z0Var) {
        this.f328430d = z0Var.f328666a;
        this.f328431e = z0Var.f328667b;
        this.f328432f = z0Var.f328668c;
        this.f328433g = z0Var.f328669d;
        this.f328434h = z0Var.f328670e;
        h0 h0Var = z0Var.f328671f;
        h0Var.getClass();
        this.f328435i = new i0(h0Var);
        this.f328436m = z0Var.f328672g;
        this.f328437n = z0Var.f328673h;
        this.f328438o = z0Var.f328674i;
        this.f328439p = z0Var.f328675j;
        this.f328440q = z0Var.f328676k;
        this.f328441r = z0Var.f328677l;
    }

    public l a() {
        l lVar = this.f328442s;
        if (lVar != null) {
            return lVar;
        }
        l lVarA = l.a(this.f328435i);
        this.f328442s = lVarA;
        return lVarA;
    }

    public String b(String str) {
        String strC = this.f328435i.c(str);
        if (strC != null) {
            return strC;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c1 c1Var = this.f328436m;
        if (c1Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        c1Var.close();
    }

    public String toString() {
        return "Response{protocol=" + this.f328431e + ", code=" + this.f328432f + ", message=" + this.f328433g + ", url=" + this.f328430d.f328656a + '}';
    }
}
