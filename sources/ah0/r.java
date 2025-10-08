package ah0;

/* loaded from: classes6.dex */
public final class r implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f3287e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3288f;

    public r(String str, di5.a aVar, boolean z16) {
        this.f3286d = str;
        this.f3287e = aVar;
        this.f3288f = z16;
    }

    @Override // de5.f
    public boolean a() {
        return this.f3288f;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f3286d;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3287e.invoke();
    }
}
