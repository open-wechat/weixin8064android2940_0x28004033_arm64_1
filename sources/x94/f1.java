package x94;

/* loaded from: classes14.dex */
public class f1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f421644d;

    /* renamed from: e */
    public final /* synthetic */ long f421645e;

    /* renamed from: f */
    public final /* synthetic */ long f421646f;

    /* renamed from: g */
    public final /* synthetic */ i1 f421647g;

    public f1(i1 i1Var, String str, long j16, long j17) {
        this.f421647g = i1Var;
        this.f421644d = str;
        this.f421645e = j16;
        this.f421646f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f421647g.f421696f.f421712b;
        if (c1Var != null) {
            c1Var.onDataAvailable(this.f421644d, this.f421645e, this.f421646f);
        }
    }
}
