package wd1;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f390778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f390779e;

    public z(c0 c0Var, b2 b2Var) {
        this.f390779e = c0Var;
        this.f390778d = b2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f390779e.c(this.f390778d);
    }
}
