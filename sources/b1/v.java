package b1;

import j1.r4;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f10834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f10835f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(r1 r1Var, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f10834e = r1Var;
        this.f10835f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f10834e, this.f10835f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10833d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarF = r4.f(new t(this.f10834e));
            u uVar = new u(this.f10835f);
            this.f10833d = 1;
            if (((kotlinx.coroutines.flow.b) jVarF).a(uVar, this) == aVar) {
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
