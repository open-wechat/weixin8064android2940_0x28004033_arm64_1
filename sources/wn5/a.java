package wn5;

import rn5.r;

/* loaded from: classes14.dex */
public final class a extends r {

    /* renamed from: h, reason: collision with root package name */
    public final tn5.b f394028h;

    /* renamed from: i, reason: collision with root package name */
    public final tn5.b f394029i;

    /* renamed from: m, reason: collision with root package name */
    public final tn5.a f394030m;

    public a(tn5.b bVar, tn5.b bVar2, tn5.a aVar) {
        this.f394028h = bVar;
        this.f394029i = bVar2;
        this.f394030m = aVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        this.f394028h.call(obj);
    }

    @Override // rn5.m
    public void d() {
        this.f394030m.call();
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        this.f394029i.call(th6);
    }
}
