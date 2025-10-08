package te2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.f51;

/* loaded from: classes6.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f364097d;

    /* renamed from: e, reason: collision with root package name */
    public int f364098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f364099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f364099f = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f364099f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f364098e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = this.f364099f;
            if (x0Var2.B == null) {
                this.f364097d = x0Var2;
                this.f364098e = 1;
                Object objK = x0Var2.k(false, this);
                if (objK == aVar) {
                    return aVar;
                }
                x0Var = x0Var2;
                obj = objK;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        x0Var = (x0) this.f364097d;
        ResultKt.throwOnFailure(obj);
        x0Var.B = (f51) obj;
        return oh5.f0.f319900a;
    }
}
