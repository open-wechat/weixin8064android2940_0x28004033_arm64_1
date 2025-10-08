package eb5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f220232d;

    /* renamed from: e */
    public final /* synthetic */ a1 f220233e;

    /* renamed from: f */
    public final /* synthetic */ wa5.l f220234f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(a1 a1Var, wa5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f220233e = a1Var;
        this.f220234f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f220233e, this.f220234f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220232d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a1 a1Var = this.f220233e;
            long j16 = a1Var.f220155e;
            wa5.g gVar = new wa5.g(j16);
            if (!wa5.h.c(j16)) {
                gVar = null;
            }
            if (gVar == null) {
                return Boolean.FALSE;
            }
            long j17 = gVar.f390240a;
            long j18 = a1Var.f220156f;
            wa5.g gVar2 = wa5.h.c(j18) ? new wa5.g(j18) : null;
            if (gVar2 == null) {
                return Boolean.FALSE;
            }
            long j19 = gVar2.f390240a;
            float fC = a1Var.f220171u.c();
            wa5.v vVar = a1Var.f220169s;
            wa5.v vVar2 = a1Var.f220170t;
            long j26 = vVar2.f390269b;
            float fB = wa5.q.b(vVar2.f390268a);
            wa5.n containsWithDelta = a1Var.F;
            float f16 = a1Var.f220172v;
            float f17 = a1Var.f220174x;
            float fC2 = wa5.b.c(fC, new Integer(2).intValue());
            boolean z16 = fC2 >= wa5.b.c(f16, 2) && fC2 <= wa5.b.c(f17, 2);
            kotlin.jvm.internal.o.g(containsWithDelta, "$this$containsWithDelta");
            boolean z17 = wa5.l.b(j26) - containsWithDelta.f390255a >= -1.0f && wa5.l.b(j26) - containsWithDelta.f390257c < 1.0f && wa5.l.c(j26) - containsWithDelta.f390256b >= -1.0f && wa5.l.c(j26) - containsWithDelta.f390258d < 1.0f;
            if (z16 && z17) {
                return Boolean.FALSE;
            }
            wa5.l lVar = this.f220234f;
            long jI = a1Var.i(lVar != null ? lVar.f390253a : wa5.u.b(wa5.h.g(j17)));
            float fD = a1Var.d(ji5.p.e(fC, f16, f17) / vVar.c(), false);
            wa5.v vVarA = vVar2.a((28 & 1) != 0 ? vVar2.f390268a : wa5.s.a(fD, fD), (28 & 2) != 0 ? vVar2.f390269b : a1Var.c(b1.e(vVar2.c(), vVar2.f390269b, fD, b1.g(j17, j19, a1Var.f220158h, a1Var.f220159i, a1Var.f220160j, 0, fB, j26, jI), wa5.l.f390250b, 0.0f), fD), (28 & 4) != 0 ? vVar2.f390270c : 0.0f, (28 & 8) != 0 ? vVar2.f390271d : 0L, (28 & 16) != 0 ? vVar2.f390272e : 0L);
            a1Var.f220151a.a(new h0(a1Var, this.f220234f, fC, f16, f17, containsWithDelta, j26, vVar2, vVarA));
            a1 a1Var2 = this.f220233e;
            Integer num = new Integer(32);
            db5.d dVar = a1Var.f220166p;
            this.f220232d = 1;
            if (a1.a(a1Var2, vVarA, num, dVar, "rollback", this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boolean.TRUE;
    }
}
