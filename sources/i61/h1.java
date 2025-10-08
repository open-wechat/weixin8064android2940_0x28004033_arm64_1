package i61;

/* loaded from: classes8.dex */
public class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f267213d;

    /* renamed from: e */
    public final /* synthetic */ boolean f267214e;

    /* renamed from: f */
    public final /* synthetic */ j1 f267215f;

    public h1(j1 j1Var, boolean z16, boolean z17) {
        this.f267215f = j1Var;
        this.f267213d = z16;
        this.f267214e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f267215f.a(this.f267213d, this.f267214e);
    }
}
