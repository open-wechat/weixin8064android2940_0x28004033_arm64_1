package u34;

/* loaded from: classes15.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f369589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f369590e;

    public c0(f0 f0Var, int i16) {
        this.f369590e = f0Var;
        this.f369589d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f369590e.f(this.f369589d - 1);
    }
}
