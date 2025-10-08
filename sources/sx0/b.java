package sx0;

import bv4.n0;
import gl.n8;
import mx0.y;
import nx0.g0;
import ox0.t1;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f359460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f359462f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f359463g;

    public b(String str, int i16, int i17, long j16) {
        this.f359460d = str;
        this.f359461e = i16;
        this.f359462f = i17;
        this.f359463g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n8 n8VarGa = ((t1) ((y) n0.c(y.class))).ga(this.f359460d);
        if (n8VarGa == null) {
            return;
        }
        f.b((g0) n8VarGa, this.f359461e, this.f359462f, this.f359463g);
    }
}
