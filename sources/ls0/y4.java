package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300180d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f300181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f300182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f300182f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y4 y4Var = new y4(this.f300182f, continuation);
        y4Var.f300181e = obj;
        return y4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300180d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f300181e;
            this.f300180d = 1;
            obj = this.f300182f.invoke(x0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
