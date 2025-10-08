package gd1;

/* loaded from: classes14.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f237570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f237571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f237572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m71.h f237573g;

    public l(q qVar, String str, String str2, m71.h hVar) {
        this.f237570d = qVar;
        this.f237571e = str;
        this.f237572f = str2;
        this.f237573g = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*m71.a*/.z(this.f237571e, this.f237572f, this.f237573g);
    }
}
