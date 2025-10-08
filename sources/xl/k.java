package xl;

import bv4.n0;
import l44.a0;

/* loaded from: classes9.dex */
public class k implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f424592a;

    public k(n nVar) {
        this.f424592a = nVar;
    }

    @Override // xl.b
    public Object getData() {
        boolean zB = n.b(this.f424592a, 2097152L);
        boolean zIsTeenMode = ((a0) n0.c(a0.class)).isTeenMode();
        oq4.l.g(oa.a.SEARCH);
        return Boolean.valueOf((zB || zIsTeenMode) ? false : true);
    }
}
