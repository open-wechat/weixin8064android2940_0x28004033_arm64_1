package w0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f387961d;

    /* renamed from: e, reason: collision with root package name */
    public int f387962e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387963f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0.o f387964g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(j1.u2 u2Var, y0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f387963f = u2Var;
        this.f387964g = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f387963f, this.f387964g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        j1.u2 u2Var;
        j1.u2 u2Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f387962e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u2Var = this.f387963f;
            y0.d dVar = (y0.d) u2Var.getValue();
            if (dVar != null) {
                y0.e eVar = new y0.e(dVar);
                y0.o oVar = this.f387964g;
                if (oVar != null) {
                    this.f387961d = u2Var;
                    this.f387962e = 1;
                    if (((y0.p) oVar).a(eVar, this) == aVar) {
                        return aVar;
                    }
                    u2Var2 = u2Var;
                }
                u2Var.setValue(null);
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u2Var2 = (j1.u2) this.f387961d;
        ResultKt.throwOnFailure(obj);
        u2Var = u2Var2;
        u2Var.setValue(null);
        return oh5.f0.f319900a;
    }
}
