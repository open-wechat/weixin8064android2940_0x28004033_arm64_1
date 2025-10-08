package cz4;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar) {
        super(0);
        this.f207222d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.g0 g0Var;
        yo.n nVar = yo.o.f438025c;
        if (nVar != null && (g0Var = nVar.f438016h) != null) {
            z zVar = this.f207222d;
            g0Var.observe(zVar.getActivity(), new q(zVar));
        }
        return oh5.f0.f319900a;
    }
}
