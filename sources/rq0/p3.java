package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348245e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f348245e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348244d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c5 c5Var = this.f348245e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u0 u0VarC3 = c5Var.C3();
            this.f348244d = 1;
            if (!u0VarC3.U3().d() || (objQ = u0VarC3.S3().q(false, this)) != aVar) {
                objQ = f0Var;
            }
            if (objQ == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        uq0.k kVar = c5Var.f347828p0.f357926c;
        if (!kVar.isShowing()) {
            kVar.show();
        }
        return f0Var;
    }
}
