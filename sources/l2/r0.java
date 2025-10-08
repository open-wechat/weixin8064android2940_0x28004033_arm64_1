package l2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f295233d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f295234e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f295235f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f295236g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(q0 q0Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f295235f = q0Var;
        this.f295236g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r0 r0Var = new r0(this.f295235f, this.f295236g, continuation);
        r0Var.f295234e = obj;
        return r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f295233d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f295234e;
            q0 q0Var = this.f295235f;
            q0Var.getClass();
            kotlin.jvm.internal.o.g(x0Var, "<set-?>");
            q0Var.f295231p = x0Var;
            this.f295233d = 1;
            if (this.f295236g.invoke(q0Var, this) == aVar) {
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
