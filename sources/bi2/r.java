package bi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f16337d;

    /* renamed from: e */
    public /* synthetic */ Object f16338e;

    /* renamed from: f */
    public final /* synthetic */ x f16339f;

    /* renamed from: g */
    public final /* synthetic */ int f16340g;

    /* renamed from: h */
    public final /* synthetic */ boolean f16341h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f16342i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f16343m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(x xVar, int i16, boolean z16, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f16339f = xVar;
        this.f16340g = i16;
        this.f16341h = z16;
        this.f16342i = lVar;
        this.f16343m = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f16339f, this.f16340g, this.f16341h, this.f16342i, this.f16343m, continuation);
        rVar.f16338e = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f16337d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f16338e;
            int i17 = this.f16340g;
            boolean z16 = this.f16341h;
            x xVar = this.f16339f;
            q qVar = new q(i17, xVar, z16);
            th5.l f7257e = x0Var.getF7257e();
            int i18 = q2.K0;
            zg2.g gVar = new zg2.g(qVar, (q2) f7257e.get(p2.f293217d), xVar.f16351a, xVar.f16355e);
            this.f16337d = 1;
            obj = iq1.l.j(gVar, false, this, 1, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        x xVar2 = this.f16339f;
        th5.l lVar = ((kotlinx.coroutines.internal.h) xVar2.f16361k).f293145d;
        p pVar = new p(xVar2, fVar, this.f16342i, this.f16341h, this.f16343m, null);
        this.f16337d = 2;
        if (kotlinx.coroutines.l.g(lVar, pVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
