package gq2;

/* loaded from: classes10.dex */
public final class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f255385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f255386e;

    public f2(i2 i2Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f255385d = i2Var;
        this.f255386e = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = ((eq2.a) ((z00.l) this.f255386e)).f223104f;
        kotlin.jvm.internal.o.f(str, "getChallenge(...)");
        this.f255385d.C3(new s1(str));
    }
}
