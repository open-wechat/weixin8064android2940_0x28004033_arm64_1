package hx1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.pm3;
import zk5.y0;

/* loaded from: classes13.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f265569d;

    /* renamed from: e */
    public final /* synthetic */ b f265570e;

    /* renamed from: f */
    public final /* synthetic */ r f265571f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(b bVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f265570e = bVar;
        this.f265571f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f265570e, this.f265571f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f265569d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b bVar = this.f265570e;
            int i17 = bVar.f265554a;
            y0 y0Var = this.f265571f.f265581c;
            pm3 pm3VarB = f.b(bVar);
            kotlin.jvm.internal.o.f(pm3VarB, "localToHellMsg(...)");
            this.f265569d = 1;
            if (((zk5.o) y0Var).p(pm3VarB, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
