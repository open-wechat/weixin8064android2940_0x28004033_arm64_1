package rv2;

/* loaded from: classes10.dex */
public class u3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f349980d;

    /* renamed from: e */
    public final /* synthetic */ long f349981e;

    /* renamed from: f */
    public final /* synthetic */ v3 f349982f;

    public u3(v3 v3Var, long j16, long j17) {
        this.f349982f = v3Var;
        this.f349980d = j16;
        this.f349981e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349982f.f350000g.f131651q.setProgress((int) ((this.f349980d * 100) / this.f349981e));
    }
}
