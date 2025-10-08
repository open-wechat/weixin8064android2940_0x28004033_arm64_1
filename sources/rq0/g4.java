package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f347957d;

    /* renamed from: e, reason: collision with root package name */
    public int f347958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c5 f347959f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f347959f = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g4(this.f347959f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347958e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c5 c5Var = this.f347959f;
            this.f347957d = c5Var;
            this.f347958e = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            c5Var.s4().setScaleX(0.0f);
            c5Var.s4().setScaleY(0.0f);
            c5Var.s4().post(new f4(c5Var, nVar));
            if (nVar.a() == aVar) {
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
