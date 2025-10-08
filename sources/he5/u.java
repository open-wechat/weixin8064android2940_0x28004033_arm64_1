package he5;

import java.nio.ByteBuffer;

/* loaded from: classes15.dex */
public final class u extends ie5.b {

    /* renamed from: f */
    public final /* synthetic */ y f261050f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar, String str, ByteBuffer byteBuffer, n nVar) {
        super(byteBuffer);
        this.f261050f = yVar;
    }

    public final void A(n0 n0Var, boolean z16) {
        if (n0Var.f261012e) {
            if (!z16) {
                ByteBuffer byteBuffer = this.f269619a;
                byteBuffer.position((byteBuffer.position() + 3) & (-4));
                return;
            }
            a((((this.f269619a.position() + 3) & (-4)) - this.f269619a.position()) * 1);
            while ((this.f269619a.position() & 3) != 0) {
                this.f269619a.put((byte) 0);
            }
            if (this.f269619a.position() > this.f269620b) {
                this.f269620b = this.f269619a.position();
            }
        }
    }

    public int B(b0 b0Var) {
        A(this.f261050f.f261055a.f261035s, true);
        int iPosition = this.f269619a.position();
        v(b0Var.f260949e);
        return iPosition;
    }

    @Override // ie5.b
    public a b() {
        A(this.f261050f.f261055a.f261034r, false);
        return super.b();
    }

    @Override // ie5.b
    public b c() {
        A(this.f261050f.f261055a.f261029m, false);
        return super.c();
    }

    @Override // ie5.b
    public c d() {
        A(this.f261050f.f261055a.f261028l, false);
        return super.d();
    }

    @Override // ie5.b
    public d f() {
        A(this.f261050f.f261055a.f261036t, false);
        return super.f();
    }

    @Override // ie5.b
    public h g() {
        A(this.f261050f.f261055a.f261030n, false);
        return super.g();
    }

    @Override // ie5.b
    public i h() {
        A(this.f261050f.f261055a.f261023g, false);
        return super.h();
    }

    @Override // ie5.b
    public l i() {
        A(this.f261050f.f261055a.f261031o, false);
        return super.i();
    }

    @Override // ie5.b
    public m j() {
        A(this.f261050f.f261055a.f261033q, false);
        return super.j();
    }

    @Override // ie5.b
    public b0 k() {
        A(this.f261050f.f261055a.f261035s, false);
        return super.k();
    }

    @Override // ie5.b
    public e0 l() {
        A(this.f261050f.f261055a.f261021e, false);
        return super.l();
    }

    @Override // ie5.b
    public i0 o() {
        A(this.f261050f.f261055a.f261022f, false);
        return super.o();
    }

    @Override // ie5.b
    public k0 q() {
        A(this.f261050f.f261055a.f261020d, false);
        return super.q();
    }

    @Override // ie5.b
    public l0 r() {
        A(this.f261050f.f261055a.f261032p, false);
        return super.r();
    }

    @Override // ie5.b
    public p0 s() {
        A(this.f261050f.f261055a.f261027k, false);
        return super.s();
    }
}
