package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1.f f225328e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225329f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c5 f225330g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d5 f225331h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c3.v f225332i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c1.f fVar, c3.e0 e0Var, c5 c5Var, d5 d5Var, c3.v vVar, Continuation continuation) {
        super(2, continuation);
        this.f225328e = fVar;
        this.f225329f = e0Var;
        this.f225330g = c5Var;
        this.f225331h = d5Var;
        this.f225332i = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f225328e, this.f225329f, this.f225330g, this.f225331h, this.f225332i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        z1.g gVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225327d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k3 k3Var = this.f225330g.f224973a;
            w2.k1 k1Var = this.f225331h.f225005a;
            this.f225327d = 1;
            int iE = w2.m1.e(this.f225329f.f19283b);
            ((c3.t) this.f225332i).getClass();
            if (iE < k1Var.f388562a.f388551a.length()) {
                gVar = k1Var.b(iE);
            } else if (iE != 0) {
                gVar = k1Var.b(iE - 1);
            } else {
                gVar = new z1.g(0.0f, 0.0f, 1.0f, i3.q.b(u3.a(k3Var.f225144b, k3Var.f225148f, k3Var.f225149g, u3.f225320a, 1)));
            }
            Object objA = ((c1.h) this.f225328e).a(gVar, this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
