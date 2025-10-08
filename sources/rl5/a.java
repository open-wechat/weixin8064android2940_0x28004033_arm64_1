package rl5;

import bm5.h0;
import bm5.j0;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class a implements h0 {

    /* renamed from: d */
    public boolean f346869d;

    /* renamed from: e */
    public final /* synthetic */ bm5.m f346870e;

    /* renamed from: f */
    public final /* synthetic */ c f346871f;

    /* renamed from: g */
    public final /* synthetic */ bm5.l f346872g;

    public a(b bVar, bm5.m mVar, c cVar, bm5.l lVar) {
        this.f346870e = mVar;
        this.f346871f = cVar;
        this.f346872g = lVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        boolean zQ;
        if (!this.f346869d) {
            try {
                zQ = ql5.e.q(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zQ = false;
            }
            if (!zQ) {
                this.f346869d = true;
                ((pl5.f) this.f346871f).a();
            }
        }
        this.f346870e.close();
    }

    @Override // bm5.h0
    public long f0(bm5.k kVar, long j16) throws IOException {
        try {
            long jF0 = this.f346870e.f0(kVar, j16);
            bm5.l lVar = this.f346872g;
            if (jF0 != -1) {
                kVar.b(lVar.l(), kVar.f17066e - jF0, jF0);
                lVar.D0();
                return jF0;
            }
            if (!this.f346869d) {
                this.f346869d = true;
                lVar.close();
            }
            return -1L;
        } catch (IOException e16) {
            if (!this.f346869d) {
                this.f346869d = true;
                ((pl5.f) this.f346871f).a();
            }
            throw e16;
        }
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f346870e.h();
    }
}
