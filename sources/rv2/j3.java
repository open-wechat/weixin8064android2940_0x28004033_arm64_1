package rv2;

/* loaded from: classes10.dex */
public class j3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f349859d;

    /* renamed from: e */
    public final /* synthetic */ long f349860e;

    /* renamed from: f */
    public final /* synthetic */ k3 f349861f;

    public j3(k3 k3Var, long j16, long j17) {
        this.f349861f = k3Var;
        this.f349859d = j16;
        this.f349860e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349861f.f349877f.f349902d.setProgress((int) ((this.f349859d * 100) / this.f349860e));
    }
}
