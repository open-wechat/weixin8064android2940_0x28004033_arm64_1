package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f225153d;

    /* renamed from: e, reason: collision with root package name */
    public int f225154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225155f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f225156g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0.o f225157h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(j1.u2 u2Var, boolean z16, y0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f225155f = u2Var;
        this.f225156g = z16;
        this.f225157h = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k4(this.f225155f, this.f225156g, this.f225157h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        j1.u2 u2Var;
        j1.u2 u2Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225154e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u2Var = this.f225155f;
            y0.r rVar = (y0.r) u2Var.getValue();
            if (rVar != null) {
                y0.m sVar = this.f225156g ? new y0.s(rVar) : new y0.q(rVar);
                y0.o oVar = this.f225157h;
                if (oVar != null) {
                    this.f225153d = u2Var;
                    this.f225154e = 1;
                    if (((y0.p) oVar).a(sVar, this) == aVar) {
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
        u2Var2 = (j1.u2) this.f225153d;
        ResultKt.throwOnFailure(obj);
        u2Var = u2Var2;
        u2Var.setValue(null);
        return oh5.f0.f319900a;
    }
}
