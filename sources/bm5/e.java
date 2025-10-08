package bm5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class e implements f0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f17039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f17040e;

    public e(g gVar, f0 f0Var) {
        this.f17039d = gVar;
        this.f17040e = f0Var;
    }

    @Override // bm5.f0
    public void C1(k source, long j16) throws IOException {
        kotlin.jvm.internal.o.g(source, "source");
        b.b(source.f17066e, 0L, j16);
        while (true) {
            long j17 = 0;
            if (j16 <= 0) {
                return;
            }
            c0 c0Var = source.f17065d;
            kotlin.jvm.internal.o.d(c0Var);
            while (true) {
                if (j17 >= 65536) {
                    break;
                }
                j17 += c0Var.f17031c - c0Var.f17030b;
                if (j17 >= j16) {
                    j17 = j16;
                    break;
                } else {
                    c0Var = c0Var.f17034f;
                    kotlin.jvm.internal.o.d(c0Var);
                }
            }
            g gVar = this.f17039d;
            gVar.i();
            try {
                this.f17040e.C1(source, j17);
                if (gVar.j()) {
                    throw gVar.k(null);
                }
                j16 -= j17;
            } catch (IOException e16) {
                if (!gVar.j()) {
                    throw e16;
                }
                throw gVar.k(e16);
            } finally {
                gVar.j();
            }
        }
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        g gVar = this.f17039d;
        gVar.i();
        try {
            this.f17040e.close();
            if (gVar.j()) {
                throw gVar.k(null);
            }
        } catch (IOException e16) {
            if (!gVar.j()) {
                throw e16;
            }
            throw gVar.k(e16);
        } finally {
            gVar.j();
        }
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() throws IOException {
        g gVar = this.f17039d;
        gVar.i();
        try {
            this.f17040e.flush();
            if (gVar.j()) {
                throw gVar.k(null);
            }
        } catch (IOException e16) {
            if (!gVar.j()) {
                throw e16;
            }
            throw gVar.k(e16);
        } finally {
            gVar.j();
        }
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f17039d;
    }

    public String toString() {
        return "AsyncTimeout.sink(" + this.f17040e + ')';
    }
}
