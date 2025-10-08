package xl;

import bv4.n0;
import l44.a0;
import nt0.w1;

/* loaded from: classes9.dex */
public class l implements b {
    public l(n nVar) {
    }

    @Override // xl.b
    public Object getData() {
        boolean z16 = (w1.o() & 256) == 0;
        oq4.l.g("shake");
        return (!z16 || ((a0) n0.c(a0.class)).isTeenMode()) ? Boolean.FALSE : Boolean.TRUE;
    }
}
