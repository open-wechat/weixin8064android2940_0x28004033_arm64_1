package wd1;

/* loaded from: classes10.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f390770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f390771e;

    public x(c0 c0Var, b2 b2Var) {
        this.f390771e = c0Var;
        this.f390770d = b2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f390771e.b(this.f390770d);
    }
}
