package az2;

import com.tencent.mm.modelbase.n1;
import nt0.n8;
import yy2.o;

/* loaded from: classes13.dex */
public class i extends ty2.f {

    /* renamed from: i, reason: collision with root package name */
    public o f10465i = null;

    /* renamed from: m, reason: collision with root package name */
    public int f10466m = 0;

    @Override // ty2.b
    public int[] d() {
        return new int[]{819};
    }

    @Override // ty2.b
    public int e() {
        return 2;
    }

    @Override // ty2.b
    public void g() {
    }

    @Override // ty2.b
    public void h() {
    }

    @Override // ty2.b
    public void i(ty2.g gVar) {
        ty2.g gVar2 = this.f368057e;
        if (gVar2 != null) {
            this.f10466m = gVar2.f368077n;
            this.f10465i = new o(gVar2.f368064a, gVar2.f368065b, gVar2.b(), this.f368057e.f368066c, false);
            n8.e().g(this.f10465i);
        }
    }

    @Override // ty2.f
    public int k() {
        return this.f10466m;
    }

    @Override // ty2.f
    public boolean l() {
        return false;
    }

    @Override // ty2.f
    public void m(n1 n1Var) {
    }

    @Override // ty2.f
    public void n(n1 n1Var) {
    }

    @Override // ty2.f
    public void o() {
        if (this.f10465i != null) {
            n8.e().d(this.f10465i);
        }
    }
}
