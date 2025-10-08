package r84;

import gf5.cb0;
import gf5.gc0;
import gf5.jx;
import gf5.kb0;
import gf5.yc0;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f343391d;

    public a(h hVar) {
        this.f343391d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc0 yc0VarC;
        cb0 cb0VarB;
        h hVar = this.f343391d;
        gc0 gc0Var = hVar.f268338j;
        jx jxVarB = null;
        kb0 kb0VarB = gc0Var != null ? gc0Var.b() : null;
        gc0 gc0Var2 = hVar.f268338j;
        if (gc0Var2 != null && (yc0VarC = gc0Var2.c()) != null && (cb0VarB = yc0VarC.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        p84.c.g(kb0VarB, jxVarB, false);
    }
}
