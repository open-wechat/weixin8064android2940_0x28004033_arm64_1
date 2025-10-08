package androidx.fragment.app;

/* loaded from: classes12.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f7185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f7186e;

    public x(Fragment fragment, n3 n3Var) {
        this.f7186e = fragment;
        this.f7185d = n3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7185d.c();
    }
}
