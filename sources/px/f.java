package px;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f331616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f331617e;

    public f(d dVar, Object obj) {
        this.f331616d = dVar;
        this.f331617e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f331616d.a(this.f331617e);
    }
}
