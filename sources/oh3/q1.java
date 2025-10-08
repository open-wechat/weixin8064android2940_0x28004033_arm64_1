package oh3;

import java.util.Vector;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ mh3.t f319794d;

    /* renamed from: e */
    public final /* synthetic */ t1 f319795e;

    public q1(t1 t1Var, mh3.t tVar) {
        this.f319795e = t1Var;
        this.f319794d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t1 t1Var = this.f319795e;
        Vector vector = t1Var.f319834e;
        mh3.t tVar = this.f319794d;
        if (vector.contains(tVar)) {
            return;
        }
        t1Var.f319834e.add(tVar);
    }
}
