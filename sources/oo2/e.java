package oo2;

import oe2.o1;
import oe2.p1;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f321185d;

    /* renamed from: e */
    public final /* synthetic */ f f321186e;

    public e(String str, f fVar) {
        this.f321185d = str;
        this.f321186e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = p1.f319052a;
        p1Var.a().c(new oe2.w(this.f321185d, null, 2, null), this.f321186e.f321188a, p1Var.h(o1.f319029h));
    }
}
