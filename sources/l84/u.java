package l84;

import f74.v4;
import gf5.gc0;
import gf5.ic0;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ gc0 f296731d;

    /* renamed from: e */
    public final /* synthetic */ v f296732e;

    public u(gc0 gc0Var, v vVar) {
        this.f296731d = gc0Var;
        this.f296732e = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        do5.m mVarG0;
        gc0 gc0Var = this.f296731d;
        int i16 = (gc0Var.f240308i[5] ? gc0Var.f240307h : ic0.unknown).f240976d;
        v vVar = this.f296732e;
        if (i16 == vVar.f296735f) {
            return;
        }
        vVar.f296735f = i16;
        do5.g gVar = (do5.g) vVar.f296734e.lock();
        if (gVar == null || (mVarG0 = ((do5.i) gVar).g0()) == null) {
            return;
        }
        kb0 kb0VarB = gc0Var.b();
        long jG = mVarG0.g();
        int i17 = v4.i(i16);
        if (i17 < 0) {
            return;
        }
        z74.a aVar = z74.b.f442414b;
        kotlin.jvm.internal.o.d(kb0VarB);
        aVar.c(kb0VarB, jG, i17, null);
    }
}
