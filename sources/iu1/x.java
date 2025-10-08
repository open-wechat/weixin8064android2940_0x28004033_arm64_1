package iu1;

import b1.t0;
import b1.z0;

/* loaded from: classes12.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f272527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f272528e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(l0 l0Var, di5.l lVar) {
        super(1);
        this.f272527d = l0Var;
        this.f272528e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t0 LazyVerticalGrid = (t0) obj;
        kotlin.jvm.internal.o.g(LazyVerticalGrid, "$this$LazyVerticalGrid");
        t1.i0 i0Var = this.f272527d.f272497h;
        u uVar = u.f272523d;
        ((z0) LazyVerticalGrid).a(i0Var.size(), null, null, new v(uVar, i0Var), q1.i.c(699646206, true, new w(i0Var, this.f272528e)));
        return oh5.f0.f319900a;
    }
}
