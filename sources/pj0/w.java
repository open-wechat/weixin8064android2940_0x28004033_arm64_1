package pj0;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final d f327779d;

    /* renamed from: e, reason: collision with root package name */
    public final v f327780e;

    /* renamed from: f, reason: collision with root package name */
    public final c f327781f;

    public w(d dVar, c cVar, v vVar) {
        this.f327779d = dVar;
        this.f327781f = cVar;
        this.f327780e = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f327779d;
        dVar.getClass();
        c loader = this.f327781f;
        kotlin.jvm.internal.o.g(loader, "loader");
        v watch = this.f327780e;
        kotlin.jvm.internal.o.g(watch, "watch");
        dVar.f327730d = loader;
        dVar.f327731e = watch;
        dVar.a();
    }
}
