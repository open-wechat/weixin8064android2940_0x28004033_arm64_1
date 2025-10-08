package androidx.fragment.app;

/* loaded from: classes12.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f7014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f7015e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f7016f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t0.b f7017g;

    public i(p pVar, m3 m3Var, m3 m3Var2, boolean z16, t0.b bVar) {
        this.f7014d = m3Var;
        this.f7015e = m3Var2;
        this.f7016f = z16;
        this.f7017g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r2.c(this.f7014d.f7077c, this.f7015e.f7077c, this.f7016f, this.f7017g, false);
    }
}
