package tg;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f364302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Class f364303e;

    public i(String str, long j16, Class cls) {
        this.f364302d = j16;
        this.f364303e = cls;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn.a.a(1, "accStatsDecodeCost", null, null, String.valueOf(this.f364302d), this.f364303e.getSimpleName());
    }
}
