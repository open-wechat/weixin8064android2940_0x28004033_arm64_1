package dd0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f210162d;

    /* renamed from: e */
    public final /* synthetic */ t f210163e;

    /* renamed from: f */
    public final /* synthetic */ long f210164f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f210163e = tVar;
        this.f210164f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f210163e, this.f210164f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210162d;
        t tVar = this.f210163e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = tVar.f210194w;
            if (q2Var != null) {
                this.f210162d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        long j16 = (long) (this.f210164f / tVar.f210191t);
        tVar.f210186o = j16;
        tVar.f210185n = (j16 * 1.0d) / tVar.f210187p.getDuration();
        x0 x0Var = tVar.f210192u;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, b0.f293133a, null, new o(tVar, null), 2, null);
        return f0.f319900a;
    }
}
