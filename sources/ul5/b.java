package ul5;

import bm5.h0;
import bm5.j0;
import bm5.k;
import bm5.r;
import java.io.IOException;
import sl5.j;

/* loaded from: classes14.dex */
public abstract class b implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final r f374130d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f374131e;

    /* renamed from: f, reason: collision with root package name */
    public long f374132f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f374133g;

    public b(h hVar, a aVar) {
        this.f374133g = hVar;
        this.f374130d = new r(hVar.f374149c.h());
    }

    public final void a(boolean z16, IOException iOException) throws IOException {
        h hVar = this.f374133g;
        int i16 = hVar.f374151e;
        if (i16 == 6) {
            return;
        }
        if (i16 != 5) {
            throw new IllegalStateException("state: " + hVar.f374151e);
        }
        r rVar = this.f374130d;
        j0 j0Var = rVar.f17074e;
        rVar.f17074e = j0.f17061d;
        j0Var.a();
        j0Var.b();
        hVar.f374151e = 6;
        j jVar = hVar.f374148b;
        if (jVar != null) {
            jVar.i(!z16, hVar, this.f374132f, iOException);
        }
    }

    @Override // bm5.h0
    public long f0(k kVar, long j16) throws IOException {
        try {
            long jF0 = this.f374133g.f374149c.f0(kVar, j16);
            if (jF0 > 0) {
                this.f374132f += jF0;
            }
            return jF0;
        } catch (IOException e16) {
            a(false, e16);
            throw e16;
        }
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f374130d;
    }
}
