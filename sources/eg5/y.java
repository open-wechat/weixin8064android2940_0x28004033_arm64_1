package eg5;

import com.tencent.xweb.n1;
import gg5.t0;
import gg5.w3;

/* loaded from: classes6.dex */
public class y implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f221289a;

    public y(a0 a0Var) {
        this.f221289a = a0Var;
    }

    @Override // eg5.b
    public void a(t tVar) {
        a0 a0Var = this.f221289a;
        a0Var.getClass();
        fe5.c.a(new z(a0Var, tVar));
    }

    @Override // eg5.b
    public void b() {
        w3.f("XWebRuntimeUpdateChecker", "fetchConfig onTaskStarted");
        p.T().J();
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 20L, 1L);
        }
    }

    @Override // eg5.b
    public void c(s sVar) {
    }

    @Override // eg5.b
    public void d(t tVar) {
        w3.f("XWebRuntimeUpdateChecker", "fetchConfig onTaskFailed, get config fail, retCode:" + tVar.f221269c);
        h0.c(1);
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 21L, 1L);
        }
        dg5.q.a(tVar, this.f221289a.f221226f, "0");
    }
}
