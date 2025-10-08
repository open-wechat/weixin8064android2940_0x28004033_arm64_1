package hr0;

import kotlinx.coroutines.p1;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f264486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(c0 c0Var) {
        super(2);
        this.f264486d = c0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yq0.w beautyGroupItem = (yq0.w) obj;
        di5.a completeFunc = (di5.a) obj2;
        kotlin.jvm.internal.o.g(beautyGroupItem, "beautyGroupItem");
        kotlin.jvm.internal.o.g(completeFunc, "completeFunc");
        c0 c0Var = this.f264486d;
        kotlinx.coroutines.x0 x0VarF = c0Var.f();
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarF, kotlinx.coroutines.internal.b0.f293133a, null, new p(c0Var, completeFunc, beautyGroupItem, null), 2, null);
        return oh5.f0.f319900a;
    }
}
