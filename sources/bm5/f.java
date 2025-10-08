package bm5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class f implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f17043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f17044e;

    public f(g gVar, h0 h0Var) {
        this.f17043d = gVar;
        this.f17044e = h0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        g gVar = this.f17043d;
        gVar.i();
        try {
            this.f17044e.close();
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

    @Override // bm5.h0
    public long f0(k sink, long j16) throws IOException {
        kotlin.jvm.internal.o.g(sink, "sink");
        g gVar = this.f17043d;
        gVar.i();
        try {
            long jF0 = this.f17044e.f0(sink, j16);
            if (gVar.j()) {
                throw gVar.k(null);
            }
            return jF0;
        } catch (IOException e16) {
            if (gVar.j()) {
                throw gVar.k(e16);
            }
            throw e16;
        } finally {
            gVar.j();
        }
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17043d;
    }

    public String toString() {
        return "AsyncTimeout.source(" + this.f17044e + ')';
    }
}
