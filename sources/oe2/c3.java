package oe2;

/* loaded from: classes15.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f318904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(p3 p3Var) {
        super(0);
        this.f318904d = p3Var;
    }

    @Override // di5.a
    public Object invoke() {
        ij0.a aVar = new ij0.a();
        aVar.f270450c = new u0();
        aVar.f270451d = new k1();
        aVar.f270452e = new kj0.a();
        aVar.f270449b = new i0(t4.f319112f);
        aVar.f270453f = new j0();
        aVar.b(this.f318904d.B3());
        nj0.e eVar = new nj0.e(true, 0.5f);
        eVar.f311842c = nj0.c.f311837e;
        aVar.a(eVar);
        return new ij0.b(aVar);
    }
}
