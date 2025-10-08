package h52;

import bv4.n0;
import ds2.a0;
import ds2.b0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f259123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f259123d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        i iVar = this.f259123d;
        f fVar = new f(username, iVar);
        bv4.m mVarC = n0.c(b0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ey4.a aVar = new ey4.a();
        aVar.s(iVar.f259126b);
        ds2.t tVar = new ds2.t();
        tVar.f215825a = fVar;
        bv4.m mVarC2 = n0.c(a0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((b45.b0) ((a0) mVarC2)).aa(iVar.f259125a, aVar, username, tVar);
        return f0.f319900a;
    }
}
