package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class h extends bm5.q {

    /* renamed from: e */
    public boolean f384486e;

    /* renamed from: f */
    public long f384487f;

    /* renamed from: g */
    public final /* synthetic */ i f384488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, bm5.h0 h0Var) {
        super(h0Var);
        this.f384488g = iVar;
        this.f384486e = false;
        this.f384487f = 0L;
    }

    @Override // bm5.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f384486e) {
            return;
        }
        this.f384486e = true;
        i iVar = this.f384488g;
        iVar.f384499b.i(false, iVar, this.f384487f, null);
    }

    @Override // bm5.q, bm5.h0
    public long f0(bm5.k kVar, long j16) throws IOException {
        try {
            long jF0 = this.f17073d.f0(kVar, j16);
            if (jF0 > 0) {
                this.f384487f += jF0;
            }
            return jF0;
        } catch (IOException e16) {
            if (!this.f384486e) {
                this.f384486e = true;
                i iVar = this.f384488g;
                iVar.f384499b.i(false, iVar, this.f384487f, e16);
            }
            throw e16;
        }
    }
}
