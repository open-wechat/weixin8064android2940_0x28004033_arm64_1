package v0;

import j1.p4;
import j1.r4;

/* loaded from: classes12.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final k1.i f377634a = new k1.i(new p0[16], 0);

    /* renamed from: b, reason: collision with root package name */
    public final j1.u2 f377635b = r4.c(Boolean.FALSE, null, 2, null);

    /* renamed from: c, reason: collision with root package name */
    public long f377636c = Long.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final j1.u2 f377637d = r4.c(Boolean.TRUE, null, 2, null);

    public final void a(j1.o oVar, int i16) {
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-318043801);
        if (((Boolean) ((p4) this.f377637d).getValue()).booleanValue() || ((Boolean) ((p4) this.f377635b).getValue()).booleanValue()) {
            j1.c2.c(this, new t0(this, null), y0Var, 8);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new u0(this, i16);
    }
}
