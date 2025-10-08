package hh2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f261673d;

    /* renamed from: e */
    public /* synthetic */ Object f261674e;

    /* renamed from: f */
    public final /* synthetic */ z f261675f;

    /* renamed from: g */
    public final /* synthetic */ boolean f261676g;

    /* renamed from: h */
    public final /* synthetic */ int f261677h;

    /* renamed from: i */
    public final /* synthetic */ long f261678i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f261679m;

    /* renamed from: n */
    public final /* synthetic */ di5.l f261680n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar, boolean z16, int i16, long j16, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f261675f = zVar;
        this.f261676g = z16;
        this.f261677h = i16;
        this.f261678i = j16;
        this.f261679m = lVar;
        this.f261680n = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f261675f, this.f261676g, this.f261677h, this.f261678i, this.f261679m, this.f261680n, continuation);
        tVar.f261674e = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261673d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f261674e;
            s sVar = new s(this.f261675f, this.f261676g, this.f261677h, this.f261678i);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            zg2.o oVar = new zg2.o(sVar, (q2) f7257e.get(p2.f293217d), this.f261675f.f261691a);
            this.f261673d = 1;
            obj = iq1.l.j(oVar, false, this, 1, null);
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
        z zVar = this.f261675f;
        th5.l lVar = ((kotlinx.coroutines.internal.h) zVar.f261698h).f293145d;
        r rVar = new r(zVar, fVar, this.f261676g, this.f261678i, this.f261679m, this.f261680n, null);
        this.f261673d = 2;
        if (kotlinx.coroutines.l.g(lVar, rVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
