package c81;

/* loaded from: classes6.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f20701f;

    public g2(h2 h2Var, String str, int i16) {
        this.f20701f = h2Var;
        this.f20699d = str;
        this.f20700e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20701f.f20709e;
        if (mVar != null) {
            mVar.n0(this.f20699d, this.f20700e);
        }
    }
}
