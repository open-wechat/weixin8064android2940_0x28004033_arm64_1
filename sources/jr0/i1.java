package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282630e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282630e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f282630e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282629d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if ((this.f282630e.P instanceof cr0.f) && (lVar = this.f282630e.f283107q) != null) {
                cr0.h hVar = this.f282630e.P;
                kotlin.jvm.internal.o.e(hVar, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.model.SelectedTemplate.Normal");
                lVar.invoke(((cr0.f) hVar).f205478a);
            }
            kotlinx.coroutines.q2 q2Var = this.f282630e.f283115u;
            if (q2Var == null) {
                return null;
            }
            z7 z7Var = this.f282630e;
            this.f282629d = 1;
            if (z7.a(z7Var, q2Var, "SwitchingTemplateJob doReleaseCore", this) == aVar) {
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
