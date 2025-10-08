package x14;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f419411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f419412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f419413f;

    public d(long j16, int i16, String str) {
        this.f419411d = j16;
        this.f419412e = i16;
        this.f419413f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.f419421d.f(this.f419411d, this.f419412e, this.f419413f);
    }
}
