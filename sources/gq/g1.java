package gq;

import wq4.zv4;

/* loaded from: classes10.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f255202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(i1 i1Var) {
        super(1);
        this.f255202d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zv4 zv4Var = (zv4) obj;
        if (zv4Var != null) {
            i1 i1Var = this.f255202d;
            zv4 zv4Var2 = i1Var.f255222s;
            if (zv4Var2 != null && zv4Var.f416409d == zv4Var2.f416409d) {
                i1Var.f255222s = zv4Var;
                i1Var.k();
            }
        }
        return oh5.f0.f319900a;
    }
}
