package i84;

import b94.e2;
import b94.k2;
import b94.n1;
import b94.p1;
import com.tencent.unit_rc.WeakPtr;
import f74.v4;
import gf5.gc0;
import gf5.ic0;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gc0 f268351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f268352e;

    public k(gc0 gc0Var, m mVar) {
        this.f268351d = gc0Var;
        this.f268352e = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1 n1Var;
        e2 e2VarO0;
        gc0 gc0Var = this.f268351d;
        int i16 = (gc0Var.f240308i[5] ? gc0Var.f240307h : ic0.unknown).f240976d;
        m mVar = this.f268352e;
        if (i16 == mVar.f268356f) {
            return;
        }
        mVar.f268356f = i16;
        WeakPtr weakPtr = mVar.f268355e;
        if (weakPtr == null || (n1Var = (n1) weakPtr.lock()) == null || (e2VarO0 = ((p1) n1Var).o0()) == null) {
            return;
        }
        kb0 kb0VarB = gc0Var.b();
        long jG = ((k2) e2VarO0).g();
        int i17 = v4.i(i16);
        if (i17 < 0) {
            return;
        }
        z74.a aVar = z74.b.f442414b;
        kotlin.jvm.internal.o.d(kb0VarB);
        aVar.c(kb0VarB, jG, i17, null);
    }
}
