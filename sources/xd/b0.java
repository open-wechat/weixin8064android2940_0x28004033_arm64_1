package xd;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f422520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f422521e;

    public b0(c0 c0Var, String str, long j16) {
        this.f422521e = c0Var;
        this.f422520d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f422521e.f422526b.f422539a.update(this.f422520d);
    }
}
