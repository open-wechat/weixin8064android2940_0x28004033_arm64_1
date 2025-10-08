package bm5;

import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class z implements l {

    /* renamed from: d, reason: collision with root package name */
    public final k f17095d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17096e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f17097f;

    public z(f0 sink) {
        kotlin.jvm.internal.o.g(sink, "sink");
        this.f17097f = sink;
        this.f17095d = new k();
    }

    @Override // bm5.f0
    public void C1(k source, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.C1(source, j16);
        D0();
    }

    @Override // bm5.l
    public l D0() {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        k kVar = this.f17095d;
        long jA = kVar.a();
        if (jA > 0) {
            this.f17097f.C1(kVar, jA);
        }
        return this;
    }

    @Override // bm5.l
    public l J0(String string) {
        kotlin.jvm.internal.o.g(string, "string");
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.P(string);
        D0();
        return this;
    }

    @Override // bm5.l
    public l U(long j16) {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.U(j16);
        return D0();
    }

    public l a(byte[] source, int i16, int i17) {
        kotlin.jvm.internal.o.g(source, "source");
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.C(source, i16, i17);
        D0();
        return this;
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        f0 f0Var = this.f17097f;
        if (this.f17096e) {
            return;
        }
        try {
            k kVar = this.f17095d;
            long j16 = kVar.f17066e;
            if (j16 > 0) {
                f0Var.C1(kVar, j16);
            }
            th = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            f0Var.close();
        } catch (Throwable th7) {
            if (th == null) {
                th = th7;
            }
        }
        this.f17096e = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // bm5.l
    public l e(int i16) {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.E(i16);
        D0();
        return this;
    }

    @Override // bm5.l, bm5.f0, java.io.Flushable
    public void flush() {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        k kVar = this.f17095d;
        long j16 = kVar.f17066e;
        f0 f0Var = this.f17097f;
        if (j16 > 0) {
            f0Var.C1(kVar, j16);
        }
        f0Var.flush();
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f17097f.h();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f17096e;
    }

    @Override // bm5.l
    public k l() {
        return this.f17095d;
    }

    @Override // bm5.l
    public l m(int i16) {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.M(i16);
        return D0();
    }

    @Override // bm5.l
    public l m1(int i16) {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.N(i16);
        D0();
        return this;
    }

    public String toString() {
        return "buffer(" + this.f17097f + ')';
    }

    @Override // bm5.l
    public l v0() {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        k kVar = this.f17095d;
        long j16 = kVar.f17066e;
        if (j16 > 0) {
            this.f17097f.C1(kVar, j16);
        }
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.f17095d.write(source);
        D0();
        return iWrite;
    }

    @Override // bm5.l
    public l x(long j16) {
        if (!(!this.f17096e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f17095d.x(j16);
        D0();
        return this;
    }

    @Override // bm5.l
    public l write(byte[] source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (!this.f17096e) {
            this.f17095d.B(source);
            D0();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }
}
