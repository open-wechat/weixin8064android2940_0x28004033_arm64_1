package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;

/* loaded from: classes10.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f353919e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353919e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f353919e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353918d;
        p0 p0Var = this.f353919e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.sync.d dVar = p0Var.f353961u;
            this.f353918d = 1;
            if (kotlinx.coroutines.sync.c.a(dVar, null, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q2 q2Var = p0Var.f353960t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        p0Var.f353960t = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null))), null, null, new k0(p0Var, null), 3, null);
        kotlinx.coroutines.sync.c.b(p0Var.f353961u, null, 1, null);
        return oh5.f0.f319900a;
    }
}
