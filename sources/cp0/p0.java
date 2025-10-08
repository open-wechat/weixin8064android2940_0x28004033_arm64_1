package cp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f204968e = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f204968e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204967d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = this.f204968e.G3();
            this.f204967d = 1;
            if (y8VarG3.U3(this) == aVar) {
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
