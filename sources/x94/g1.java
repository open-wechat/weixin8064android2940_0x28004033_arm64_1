package x94;

/* loaded from: classes14.dex */
public class g1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f421673d;

    /* renamed from: e */
    public final /* synthetic */ long f421674e;

    /* renamed from: f */
    public final /* synthetic */ long f421675f;

    /* renamed from: g */
    public final /* synthetic */ i1 f421676g;

    public g1(i1 i1Var, String str, long j16, long j17) {
        this.f421676g = i1Var;
        this.f421673d = str;
        this.f421674e = j16;
        this.f421675f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        i1 i1Var = this.f421676g;
        c1 c1Var = i1Var.f421696f.f421712b;
        if (c1Var != null) {
            c1Var.f(this.f421673d, this.f421674e, this.f421675f);
        }
        long j16 = this.f421674e;
        long j17 = (100 * j16) / this.f421675f;
        i1Var.f421696f.getClass();
        if (j17 >= 50 || j16 > 5242880) {
            i1Var.a();
        }
    }
}
