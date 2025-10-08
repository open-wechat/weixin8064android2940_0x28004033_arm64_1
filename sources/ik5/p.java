package ik5;

import gk5.t0;

/* loaded from: classes14.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar) {
        super(0);
        this.f270749d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f270749d;
        nj5.o oVar = xVar.f270767h;
        if ((oVar.f312215f & 4) == 4) {
            ti5.j jVarA = xVar.u0().a(t0.b(xVar.f270774r.f248041b, oVar.f312218i), bj5.d.f16557m);
            if (jVarA instanceof ti5.g) {
                return (ti5.g) jVarA;
            }
        }
        return null;
    }
}
