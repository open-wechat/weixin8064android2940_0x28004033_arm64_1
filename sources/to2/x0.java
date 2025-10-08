package to2;

/* loaded from: classes2.dex */
public final class x0 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ z0 f366411g;

    public x0(z0 z0Var) {
        this.f366411g = z0Var;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        g42.f fVar;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof g42.f) {
            g42.f fVar2 = (g42.f) ev5;
            long j16 = fVar2.f236022j;
            z0 z0Var = this.f366411g;
            y0 y0Var = (y0) z0Var.f366424d.get(Long.valueOf(j16));
            if (y0Var == null) {
                y0Var = new y0(0, 0L, 0, 0L, null, null, 63, null);
            }
            int i16 = fVar2.f236016d;
            if (i16 == 3) {
                if (y0Var.f366419e == null && (fVar = y0Var.f366420f) != null) {
                    y0Var.f366416b += ev5.f258917b - fVar.f258917b;
                }
                y0Var.f366415a = fVar2.f236021i;
                y0Var.f366417c = fVar2.f236020h;
                y0Var.f366420f = fVar2;
            } else if (i16 == 10) {
                y0Var.f366418d = ev5.f258916a;
            }
            if (i16 == 10 || i16 == 11 || i16 == 6 || i16 == 9) {
                y0Var.f366419e = fVar2;
            } else {
                y0Var.f366419e = null;
            }
            z0Var.f366424d.put(Long.valueOf(j16), y0Var);
            di5.l lVar = (di5.l) z0Var.f366425e.get(Long.valueOf(j16));
            if (lVar != null) {
                lVar.invoke(y0Var);
            }
        }
    }
}
