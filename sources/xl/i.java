package xl;

import bv4.n0;
import l44.a0;
import nt0.w1;

/* loaded from: classes9.dex */
public class i implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f424590a;

    public i(n nVar) {
        this.f424590a = nVar;
    }

    @Override // xl.b
    public Object getData() {
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            return Boolean.FALSE;
        }
        int iO = w1.o();
        boolean zDa = ((g12.h) ((op2.e) n0.c(op2.e.class))).da();
        n nVar = this.f424590a;
        if (zDa) {
            return Boolean.valueOf(!n.b(nVar, 70368744177664L));
        }
        ((d60.e) ((e60.e) n0.c(e60.e.class))).getClass();
        if (oo4.a.b()) {
            return Boolean.valueOf(!n.b(nVar, 70368744177664L));
        }
        boolean z16 = (iO & 512) == 0;
        oq4.l.g("nearby");
        return z16 ? Boolean.TRUE : Boolean.FALSE;
    }
}
