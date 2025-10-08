package vj1;

import uj1.r;

/* loaded from: classes9.dex */
public final class e implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f383367a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f383368b;

    public e(g gVar, String str) {
        this.f383367a = gVar;
        this.f383368b = str;
    }

    @Override // uj1.r
    public void a(boolean z16, xj1.a aVar) {
        if (!z16 || aVar == null) {
            return;
        }
        fj0.d dVar = k.f383378a;
        gj0.c cVarA = k.f383378a.a(new a(aVar.field_headImgUrl));
        d dVar2 = new d(this.f383367a, this.f383368b);
        cVarA.getClass();
        cVarA.f247285d = dVar2;
        cVarA.a();
    }

    @Override // uj1.r
    public void c() {
    }
}
