package ko3;

/* loaded from: classes5.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f292736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f292737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f292738f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f292739g;

    public h(f fVar, String str, long j16, long j17) {
        this.f292736d = fVar;
        this.f292737e = str;
        this.f292738f = j16;
        this.f292739g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f292736d.f292732c.a(this.f292737e, this.f292738f, this.f292739g);
    }
}
