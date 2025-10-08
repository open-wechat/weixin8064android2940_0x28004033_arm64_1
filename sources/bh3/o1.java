package bh3;

/* loaded from: classes6.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xg3.v0 f16065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f16066e;

    public o1(s1 s1Var, xg3.v0 v0Var) {
        this.f16066e = s1Var;
        this.f16065d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16066e.g(this.f16065d);
    }
}
