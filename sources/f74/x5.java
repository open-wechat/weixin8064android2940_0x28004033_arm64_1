package f74;

import gf5.kb0;
import gf5.vc0;
import vj.i9;

/* loaded from: classes9.dex */
public final class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb0 f227099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vc0 f227100e;

    public x5(kb0 kb0Var, vc0 vc0Var) {
        this.f227099d = kb0Var;
        this.f227100e = vc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b94.l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            vc0 vc0Var = this.f227100e;
            ((b94.n3) l3VarIa).o0(this.f227099d, vc0Var, 0, new w5(vc0Var));
        }
    }
}
