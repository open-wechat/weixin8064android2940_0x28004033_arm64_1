package fk2;

import nt0.kc;

/* loaded from: classes9.dex */
public final class j5 implements Runnable {

    /* renamed from: d */
    public static final j5 f230389d = new j5();

    @Override // java.lang.Runnable
    public final void run() {
        h5 h5Var = l5.f230464d;
        if (h5Var != null) {
            if (!(h5Var.f230360f == 0)) {
                h5Var = null;
            }
            if (h5Var != null) {
                h5Var.f230360f = kc.c();
                ah0.v.N("Finder.OtherUIEnterReporter", new i5(h5Var));
            }
        }
        l5.f230464d = null;
    }
}
