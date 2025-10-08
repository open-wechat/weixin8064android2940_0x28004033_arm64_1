package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282510e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282510e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d3(this.f282510e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        hi3.q qVar;
        ir0.i iVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282509d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ir0.i iVar2 = this.f282510e.f283128z1;
            if (iVar2 != null && (qVar = iVar2.f272117c) != null && (iVar = this.f282510e.f283128z1) != null) {
                this.f282509d = 1;
                obj = iVar.c(qVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return f0Var;
    }
}
