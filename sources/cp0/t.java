package cp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205035e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f205035e = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f205035e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205034d;
        i1 i1Var = this.f205035e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f205034d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                jq0.p pVar = (jq0.p) i1Var.i4().o4().a(jq0.q.f282086h);
                pVar.f282081c = jq0.o.f282077d;
                ((jq0.l) pVar.f282088a).a();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        y8 y8VarG32 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        this.f205034d = 2;
        if (y8.T3(y8VarG32, null, null, false, this, 7, null) == aVar) {
            return aVar;
        }
        jq0.p pVar2 = (jq0.p) i1Var.i4().o4().a(jq0.q.f282086h);
        pVar2.f282081c = jq0.o.f282077d;
        ((jq0.l) pVar2.f282088a).a();
        return oh5.f0.f319900a;
    }
}
