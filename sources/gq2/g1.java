package gq2;

/* loaded from: classes10.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f255389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f255390e;

    public g1(j1 j1Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f255389d = j1Var;
        this.f255390e = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = ((eq2.a) ((z00.l) this.f255390e)).f223104f;
        kotlin.jvm.internal.o.f(str, "getChallenge(...)");
        this.f255389d.C3(new s0(str));
    }
}
