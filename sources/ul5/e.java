package ul5;

import bm5.f0;
import bm5.j0;
import bm5.k;
import bm5.r;
import java.net.ProtocolException;

/* loaded from: classes14.dex */
public final class e implements f0 {

    /* renamed from: d, reason: collision with root package name */
    public final r f374141d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f374142e;

    /* renamed from: f, reason: collision with root package name */
    public long f374143f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f374144g;

    public e(h hVar, long j16) {
        this.f374144g = hVar;
        this.f374141d = new r(hVar.f374150d.h());
        this.f374143f = j16;
    }

    @Override // bm5.f0
    public void C1(k kVar, long j16) throws ProtocolException {
        if (this.f374142e) {
            throw new IllegalStateException("closed");
        }
        long j17 = kVar.f17066e;
        byte[] bArr = ql5.e.f338036a;
        if ((0 | j16) < 0 || 0 > j17 || j17 - 0 < j16) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (j16 <= this.f374143f) {
            this.f374144g.f374150d.C1(kVar, j16);
            this.f374143f -= j16;
        } else {
            throw new ProtocolException("expected " + this.f374143f + " bytes but received " + j16);
        }
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws ProtocolException {
        if (this.f374142e) {
            return;
        }
        this.f374142e = true;
        if (this.f374143f > 0) {
            throw new ProtocolException("unexpected end of stream");
        }
        h hVar = this.f374144g;
        hVar.getClass();
        r rVar = this.f374141d;
        j0 j0Var = rVar.f17074e;
        rVar.f17074e = j0.f17061d;
        j0Var.a();
        j0Var.b();
        hVar.f374151e = 3;
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() {
        if (this.f374142e) {
            return;
        }
        this.f374144g.f374150d.flush();
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f374141d;
    }
}
