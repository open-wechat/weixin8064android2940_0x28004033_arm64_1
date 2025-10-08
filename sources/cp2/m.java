package cp2;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;
import wq4.n62;
import zd2.v0;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f205181d;

    public m(u uVar) {
        this.f205181d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj0.c.e(this.f205181d.f205191f, aj0.b.f3785n2, null, 2, null);
        n62 n62Var = ((v0) this.f205181d.f205190e.a(v0.class)).O5;
        int integer = n62Var != null ? n62Var.getInteger(9) : 0;
        ((t0) t0.f344539d).A(this.f205181d.f205194i);
        u0 u0Var = t0.f344539d;
        u uVar = this.f205181d;
        ((t0) u0Var).k(uVar.f205195m, integer * 1000, uVar.f205194i);
        m2.j(this.f205181d.f205192g, "force show voteInfo clear task execute", null);
    }
}
