package vd4;

import com.tencent.mm.plugin.voip.model.v2protocal;

/* loaded from: classes13.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f381124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f381125e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(x1 x1Var, di5.l lVar) {
        super(1);
        this.f381124d = x1Var;
        this.f381125e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c0 it = (c0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x1 x1Var = this.f381124d;
        d2 d2Var = x1Var.f381148c;
        if (d2Var != null) {
            o.c(d2Var, null, it, true, 1, null);
        }
        d2 d2Var2 = x1Var.f381148c;
        if (d2Var2 != null) {
            d2Var2.j();
        }
        n0 n0Var = x1Var.f381149d;
        if (n0Var != null) {
            n0Var.b(u1.f381134d, null, false);
        }
        n0 n0Var2 = x1Var.f381149d;
        if (n0Var2 != null) {
            n0Var2.j();
        }
        h hVar = x1Var.f381150e;
        if (hVar != null) {
            o.c(hVar, null, it, true, 1, null);
        }
        h hVar2 = x1Var.f381150e;
        if (hVar2 != null) {
            hVar2.j();
        }
        v2protocal.f166777n2 = new t1(x1Var);
        di5.l lVar = this.f381125e;
        if (lVar != null) {
            lVar.invoke(it);
        }
        return oh5.f0.f319900a;
    }
}
