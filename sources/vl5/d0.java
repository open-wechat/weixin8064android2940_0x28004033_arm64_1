package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class d0 implements bm5.f0 {

    /* renamed from: d, reason: collision with root package name */
    public final bm5.k f384450d = new bm5.k();

    /* renamed from: e, reason: collision with root package name */
    public boolean f384451e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f384452f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f384453g;

    public d0(g0 g0Var) {
        this.f384453g = g0Var;
    }

    @Override // bm5.f0
    public void C1(bm5.k kVar, long j16) throws IOException {
        bm5.k kVar2 = this.f384450d;
        kVar2.C1(kVar, j16);
        while (kVar2.f17066e >= 16384) {
            a(false);
        }
    }

    public final void a(boolean z16) throws IOException {
        g0 g0Var;
        long jMin;
        g0 g0Var2;
        synchronized (this.f384453g) {
            this.f384453g.f384484j.i();
            while (true) {
                try {
                    g0Var = this.f384453g;
                    if (g0Var.f384476b > 0 || this.f384452f || this.f384451e || g0Var.f384485k != null) {
                        break;
                    } else {
                        g0Var.g();
                    }
                } finally {
                }
            }
            g0Var.f384484j.m();
            this.f384453g.b();
            jMin = Math.min(this.f384453g.f384476b, this.f384450d.f17066e);
            g0Var2 = this.f384453g;
            g0Var2.f384476b -= jMin;
        }
        g0Var2.f384484j.i();
        try {
            g0 g0Var3 = this.f384453g;
            g0Var3.f384478d.n(g0Var3.f384477c, z16 && jMin == this.f384450d.f17066e, this.f384450d, jMin);
        } finally {
        }
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f384453g) {
            if (this.f384451e) {
                return;
            }
            g0 g0Var = this.f384453g;
            if (!g0Var.f384482h.f384452f) {
                if (this.f384450d.f17066e > 0) {
                    while (this.f384450d.f17066e > 0) {
                        a(true);
                    }
                } else {
                    g0Var.f384478d.n(g0Var.f384477c, true, null, 0L);
                }
            }
            synchronized (this.f384453g) {
                this.f384451e = true;
            }
            this.f384453g.f384478d.flush();
            this.f384453g.a();
        }
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() throws IOException {
        synchronized (this.f384453g) {
            this.f384453g.b();
        }
        while (this.f384450d.f17066e > 0) {
            a(false);
            this.f384453g.f384478d.flush();
        }
    }

    @Override // bm5.f0
    public bm5.j0 h() {
        return this.f384453g.f384484j;
    }
}
