package c81;

/* loaded from: classes6.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20691e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f20692f;

    public f2(h2 h2Var, String str, int i16) {
        this.f20692f = h2Var;
        this.f20690d = str;
        this.f20691e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20692f.f20709e;
        if (mVar != null) {
            mVar.o0(this.f20690d, this.f20691e);
        }
    }
}
