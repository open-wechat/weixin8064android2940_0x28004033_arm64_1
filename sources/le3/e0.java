package le3;

/* loaded from: classes11.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f297991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f297992e;

    public e0(f0 f0Var, Object obj) {
        this.f297992e = f0Var;
        this.f297991d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f297992e.b(this.f297991d);
    }
}
