package l2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f295263d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f295264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f295265f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f295266g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(q0 q0Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f295265f = q0Var;
        this.f295266g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v0 v0Var = new v0(this.f295265f, this.f295266g, continuation);
        v0Var.f295264e = obj;
        return v0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f295263d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f295264e;
            q0 q0Var = this.f295265f;
            q0Var.getClass();
            kotlin.jvm.internal.o.g(x0Var, "<set-?>");
            q0Var.f295231p = x0Var;
            this.f295263d = 1;
            if (this.f295266g.invoke(q0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
