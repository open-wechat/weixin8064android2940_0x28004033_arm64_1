package sf2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w5 f355613e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k5 f355614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(w5 w5Var, k5 k5Var, Continuation continuation) {
        super(2, continuation);
        this.f355613e = w5Var;
        this.f355614f = k5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t5(this.f355613e, this.f355614f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355612d;
        w5 w5Var = this.f355613e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f355612d = 1;
            w5Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            rVar.l(new l5(rVar));
            w5Var.f355648e = new m5(rVar);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0.f286042e.u("", w5Var.f355648e, w5Var.f355647d);
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s5 s5Var = new s5(this.f355614f, (oh5.l) obj, null);
        kotlinx.coroutines.l.c(w5Var.getMainScope(), th5.m.f364638d, kotlinx.coroutines.z0.DEFAULT, s5Var);
        return oh5.f0.f319900a;
    }
}
