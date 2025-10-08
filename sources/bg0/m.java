package bg0;

import nt0.w1;

/* loaded from: classes9.dex */
public class m implements uf0.b {
    public m(o oVar) {
    }

    @Override // uf0.b
    public Object getData() {
        boolean z16 = (w1.o() & 256) == 0;
        oq4.l.g("shake");
        return (!z16 || ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) ? Boolean.FALSE : Boolean.TRUE;
    }
}
