package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.l2;

/* loaded from: classes12.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f1096d;

    /* renamed from: e */
    public int f1097e;

    /* renamed from: f */
    public final /* synthetic */ z f1098f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f1098f = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        y yVar = new y(this.f1098f, completion);
        yVar.f1096d = obj;
        return yVar;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1097e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f1096d;
            zk5.w wVarA = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);
            kotlinx.coroutines.flow.h0 h0Var = new kotlinx.coroutines.flow.h0(new l2(new v(new kotlinx.coroutines.flow.j0(new w(this, wVarA, null), kotlinx.coroutines.flow.l.f(wVarA)), null)), new x(this, wVarA, null));
            this.f1097e = 1;
            if (h0Var.a(kVar, this) == aVar) {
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
