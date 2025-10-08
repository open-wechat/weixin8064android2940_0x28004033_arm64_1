package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f347747d;

    /* renamed from: e, reason: collision with root package name */
    public int f347748e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f347749f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f347749f = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f347749f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347748e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o1 o1Var = this.f347749f;
            this.f347747d = o1Var;
            this.f347748e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            v0 v0Var = new v0(o1Var, new z0(rVar, o1Var));
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p.d().i(v0Var, true);
            rVar.l(new x0(v0Var));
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
        return obj;
    }
}
