package lq;

import ph5.b0;

/* loaded from: classes7.dex */
public final class g implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f299203a;

    public g(n nVar) {
        this.f299203a = nVar;
    }

    @Override // lq.o
    public void a(boolean z16) {
        n nVar = this.f299203a;
        if (z16) {
            new jq.b(0, 4, b0.c(nVar.f299213c.getMd5())).j().K(new f(nVar));
        } else {
            n.a(nVar, false);
        }
    }
}
