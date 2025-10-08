package sf2;

import com.tencent.mm.plugin.finder.storage.f40;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f355377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355378f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(m6 m6Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f355377e = m6Var;
        this.f355378f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g6(this.f355377e, this.f355378f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355376d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f355376d = 1;
            m6 m6Var = this.f355377e;
            m6Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            rVar.l(new b6(rVar));
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new oe2.z3(this.f355378f, f40.f119622f), p1Var.h(oe2.o1.f319036r));
            c6 c6Var = new c6(m6Var, rVar);
            cVarB.getClass();
            cVarB.f247285d = c6Var;
            cVarB.f247291j = new d6(rVar);
            cVarB.f247290i = new e6(rVar);
            cVarB.f();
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
