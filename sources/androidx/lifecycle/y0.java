package androidx.lifecycle;

/* loaded from: classes11.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final b0 f7342d;

    /* renamed from: e, reason: collision with root package name */
    public final m f7343e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7344f = false;

    public y0(b0 b0Var, m mVar) {
        this.f7342d = b0Var;
        this.f7343e = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f7344f) {
            return;
        }
        this.f7342d.f(this.f7343e);
        this.f7344f = true;
    }
}
