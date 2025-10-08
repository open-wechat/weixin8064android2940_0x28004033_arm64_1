package az2;

import com.tencent.mm.modelbase.n1;
import nt0.n8;

/* loaded from: classes13.dex */
public class c extends ty2.f {

    /* renamed from: i, reason: collision with root package name */
    public yy2.h f10461i;

    @Override // ty2.b
    public int[] d() {
        return new int[]{824};
    }

    @Override // ty2.b
    public int e() {
        return 5;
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
            this.f10461i = new yy2.h(gVar2.f368064a, gVar2.f368065b, gVar2.f368066c);
            n8.e().g(this.f10461i);
        }
    }

    @Override // ty2.f
    public int k() {
        return 50000;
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
        if (this.f10461i != null) {
            n8.e().d(this.f10461i);
        }
    }
}
