package cb1;

/* loaded from: classes8.dex */
public class p2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f21642d;

    /* renamed from: e */
    public final /* synthetic */ boolean f21643e;

    /* renamed from: f */
    public final /* synthetic */ l2 f21644f;

    public p2(l2 l2Var, int i16, boolean z16) {
        this.f21644f = l2Var;
        this.f21642d = i16;
        this.f21643e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2 l2Var = this.f21644f;
        int i16 = this.f21642d;
        l2Var.f21602i = i16;
        if (l2Var.a()) {
            g gVar = (g) l2Var.f21605o;
            gVar.f21543h = i16;
            if (gVar.p()) {
                return;
            }
            gVar.f21541f.f(i16, this.f21643e);
        }
    }
}
