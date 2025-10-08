package eb5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f220199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f220200f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f220201g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f220202h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(a1 a1Var, float f16, long j16, long j17, float f17, Continuation continuation) {
        super(2, continuation);
        this.f220198d = a1Var;
        this.f220199e = f16;
        this.f220200f = j16;
        this.f220201g = j17;
        this.f220202h = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f220198d, this.f220199e, this.f220200f, this.f220201g, this.f220202h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a1 a1Var = this.f220198d;
        long j16 = a1Var.f220155e;
        wa5.g gVar = new wa5.g(j16);
        if (!wa5.h.c(j16)) {
            gVar = null;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (gVar != null) {
            long j17 = a1Var.f220156f;
            if ((wa5.h.c(j17) ? new wa5.g(j17) : null) != null) {
                float fC = (a1Var.f220171u.c() * this.f220199e) / a1Var.f220169s.c();
                float fD = a1Var.d(fC, a1Var.f220164n);
                wa5.v vVar = a1Var.f220170t;
                float fC2 = vVar.c();
                long j18 = vVar.f390269b;
                long jE = b1.e(fC2, j18, fD, this.f220200f, this.f220201g, 0.0f);
                long jC = a1Var.c(jE, fD);
                wa5.v vVarA = vVar.a((28 & 1) != 0 ? vVar.f390268a : wa5.s.a(fD, fD), (28 & 2) != 0 ? vVar.f390269b : jC, (28 & 4) != 0 ? vVar.f390270c : 0.0f, (28 & 8) != 0 ? vVar.f390271d : 0L, (28 & 16) != 0 ? vVar.f390272e : 0L);
                a1 a1Var2 = this.f220198d;
                a1Var2.f220151a.a(new c0(fC, fC2, fD, jE, j18, jC, a1Var2, this.f220200f, this.f220199e, this.f220201g, this.f220202h, vVar, vVarA));
                a1Var.j(vVarA);
            }
        }
        return f0Var;
    }
}
