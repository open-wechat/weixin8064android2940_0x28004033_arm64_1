package gj5;

import ti5.v1;

/* loaded from: classes14.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f247572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f247573e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(v1 v1Var, e0 e0Var) {
        super(1);
        this.f247572d = v1Var;
        this.f247573e = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g accessorName = (sj5.g) obj;
        kotlin.jvm.internal.o.g(accessorName, "accessorName");
        ti5.x0 x0Var = this.f247572d;
        if (kotlin.jvm.internal.o.b(((wi5.v) x0Var).getName(), accessorName)) {
            return ph5.b0.c(x0Var);
        }
        e0 e0Var = this.f247573e;
        return ph5.n0.r0(e0.v(e0Var, accessorName), e0.w(e0Var, accessorName));
    }
}
