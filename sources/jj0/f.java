package jj0;

import pj0.o;

/* loaded from: classes7.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pj0.c f280369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f280370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sj0.a f280371f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oj0.h f280372g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f280373h;

    public f(pj0.c cVar, g gVar, sj0.a aVar, oj0.h hVar, c cVar2) {
        this.f280369d = cVar;
        this.f280370e = gVar;
        this.f280371f = aVar;
        this.f280372g = hVar;
        this.f280373h = cVar2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ((o) this.f280369d).d(new e(this.f280370e, this.f280371f, this.f280372g, this.f280373h));
    }
}
