package be;

import fk.j1;
import fk.k1;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f14681d;

    public f(j1 j1Var) {
        this.f14681d = j1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f14681d;
        if (j1Var != null) {
            j1Var.a("", new k1());
        }
    }
}
