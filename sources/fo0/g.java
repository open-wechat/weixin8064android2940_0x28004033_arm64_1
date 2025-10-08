package fo0;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import wk.h0;

/* loaded from: classes13.dex */
public final class g extends bl.f {

    /* renamed from: p */
    public byte[] f232267p;

    /* renamed from: q */
    public h0 f232268q;

    public g(int i16, int i17) {
        super(i16, i17);
        this.f232267p = null;
        this.f232268q = null;
    }

    @Override // bl.f, bl.b
    public void d() throws ExecutionException, InterruptedException, IOException {
        super.d();
        this.f232267p = null;
        this.f232268q = null;
    }

    public int h(byte[] bArr, int i16, boolean z16) {
        byte[] bArr2 = this.f232267p;
        if (bArr2 == null || bArr2.length < i16) {
            this.f232267p = new byte[i16];
        }
        System.arraycopy(bArr, 0, this.f232267p, 0, i16);
        if (this.f232268q == null) {
            this.f232268q = new h0(this.f232267p, i16, z16);
        }
        h0 h0Var = this.f232268q;
        h0Var.f392575a = this.f232267p;
        h0Var.f392576b = i16;
        h0Var.f392577c = z16;
        return e(h0Var, 0, false);
    }
}
