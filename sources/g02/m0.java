package g02;

/* loaded from: classes13.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f234637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f234638e;

    public m0(o0 o0Var, n0 n0Var) {
        this.f234638e = o0Var;
        this.f234637d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o0.a(this.f234638e, this.f234637d, false);
    }

    public String toString() {
        return super.toString() + "|retryJob";
    }
}
