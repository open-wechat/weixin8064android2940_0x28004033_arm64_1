package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f257566d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f257567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x2 f257568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f257569g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v0.o f257570h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(x2 x2Var, float f16, v0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f257568f = x2Var;
        this.f257569g = f16;
        this.f257570h = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l2 l2Var = new l2(this.f257568f, this.f257569g, this.f257570h, continuation);
        l2Var.f257567e = obj;
        return l2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((x0.u0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f257566d;
        x2 x2Var = this.f257568f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                x0.u0 u0Var = (x0.u0) this.f257567e;
                kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
                e0Var.f292774d = ((Number) ((j1.p4) x2Var.f257882g).getValue()).floatValue();
                j1.u2 u2Var = x2Var.f257883h;
                float f16 = this.f257569g;
                ((j1.p4) u2Var).setValue(new Float(f16));
                ((j1.p4) x2Var.f257879d).setValue(Boolean.TRUE);
                v0.d dVarA = v0.e.a(e0Var.f292774d, 0.0f, 2, null);
                Float f17 = new Float(f16);
                v0.o oVar = this.f257570h;
                k2 k2Var = new k2(u0Var, e0Var);
                this.f257566d = 1;
                if (v0.d.b(dVarA, f17, oVar, null, k2Var, this, 4, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((j1.p4) x2Var.f257883h).setValue(null);
            ((j1.p4) x2Var.f257879d).setValue(Boolean.FALSE);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((j1.p4) x2Var.f257883h).setValue(null);
            ((j1.p4) x2Var.f257879d).setValue(Boolean.FALSE);
            throw th6;
        }
    }
}
