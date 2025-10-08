package wd2;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f390900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wi0.a f390901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d15.v f390902f;

    public i(k kVar, wi0.a aVar, d15.v vVar) {
        this.f390900d = kVar;
        this.f390901e = aVar;
        this.f390902f = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f390900d;
        if (kVar.f390926e) {
            kVar.h(this.f390901e, this.f390902f);
        }
    }
}
