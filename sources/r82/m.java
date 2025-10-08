package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f343249e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f343249e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f343249e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343248d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q qVar = this.f343249e;
            e3 e3Var = ((ae2.g) qVar.business(ae2.g.class)).f2609g;
            kotlin.jvm.internal.o.e(e3Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<com.tencent.mm.plugin.finder.live.viewmodel.data.business.ktv.SingState?>");
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.flow.j jVarM = kotlinx.coroutines.flow.l.m(e3Var, kotlinx.coroutines.internal.b0.f293133a);
            l lVar = new l(qVar);
            this.f343248d = 1;
            if (jVarM.a(lVar, this) == aVar) {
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
