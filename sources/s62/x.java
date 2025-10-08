package s62;

/* loaded from: classes3.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n82.b f352248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j82.g f352249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f352250f;

    public x(n82.b bVar, j82.g gVar, y yVar) {
        this.f352248d = bVar;
        this.f352249e = gVar;
        this.f352250f = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.l.f(null, new w(this.f352248d, this.f352249e, this.f352250f, null), 1, null);
    }
}
