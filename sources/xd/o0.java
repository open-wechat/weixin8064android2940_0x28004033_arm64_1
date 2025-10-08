package xd;

/* loaded from: classes8.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f422558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f422559e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f422560f;

    public o0(p0 p0Var, String str, long j16, int i16) {
        this.f422560f = p0Var;
        this.f422558d = j16;
        this.f422559e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f422560f.f422563c.f422592h.updateInterface(this.f422558d, this.f422559e);
    }
}
