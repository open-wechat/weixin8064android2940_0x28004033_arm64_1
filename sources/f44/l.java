package f44;

import wq4.kh4;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f225888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g44.b f225889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kh4 f225890f;

    public l(n nVar, g44.b bVar, kh4 kh4Var) {
        this.f225888d = nVar;
        this.f225889e = bVar;
        this.f225890f = kh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f225888d.e(this.f225889e, this.f225890f);
    }
}
