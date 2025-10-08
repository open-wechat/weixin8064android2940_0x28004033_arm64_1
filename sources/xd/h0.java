package xd;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f422542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f422543e;

    public h0(i0 i0Var, String str, long j16) {
        this.f422543e = i0Var;
        this.f422542d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f422543e.f422546b.f422554a.update(this.f422542d);
    }
}
