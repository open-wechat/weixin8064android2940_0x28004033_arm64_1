package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282990e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282990e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f282990e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282989d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if ((this.f282990e.P instanceof cr0.f) && (lVar = this.f282990e.f283107q) != null) {
                cr0.h hVar = this.f282990e.P;
                kotlin.jvm.internal.o.e(hVar, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.model.SelectedTemplate.Normal");
                lVar.invoke(((cr0.f) hVar).f205478a);
            }
            kotlinx.coroutines.q2 q2Var = this.f282990e.f283115u;
            if (q2Var == null) {
                return null;
            }
            z7 z7Var = this.f282990e;
            this.f282989d = 1;
            if (z7.a(z7Var, q2Var, "SwitchingTemplateJob doPauseShooting", this) == aVar) {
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
