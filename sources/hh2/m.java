package hh2;

import bv4.n0;
import wq4.ac2;
import wq4.d22;
import wq4.w21;

/* loaded from: classes9.dex */
public final class m implements rg2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f261653a;

    public m(z zVar) {
        this.f261653a = zVar;
    }

    @Override // rg2.j
    public void a(int i16, com.tencent.mm.protobuf.g gVar, int i17, di5.l gciListener) {
        kotlin.jvm.internal.o.g(gciListener, "gciListener");
    }

    @Override // rg2.j
    public int e() {
        d22 d22Var;
        ac2 ac2Var = this.f261653a.f261709s;
        if (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) {
            return 0;
        }
        return d22Var.getInteger(1);
    }

    @Override // rg2.j
    public com.tencent.mm.protobuf.g f() {
        ac2 ac2Var = this.f261653a.f261709s;
        if (ac2Var != null) {
            return ac2Var.getByteString(6);
        }
        return null;
    }

    @Override // rg2.j
    public boolean i() {
        return true;
    }

    @Override // rg2.j
    public boolean k() {
        return ((r00.i) ((ac.e) n0.c(ac.e.class))).fa();
    }

    @Override // rg2.j
    public /* bridge */ /* synthetic */ w21 l() {
        return null;
    }
}
