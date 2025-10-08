package as2;

/* loaded from: classes7.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f8917e;

    public b1(l1 l1Var, String str) {
        this.f8916d = l1Var;
        this.f8917e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l1.d(this.f8916d, this.f8917e);
    }
}
