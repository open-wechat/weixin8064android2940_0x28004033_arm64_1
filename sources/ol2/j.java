package ol2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes11.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f320488e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f320488e = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f320488e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f320487d;
        k kVar = this.f320488e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar.f320493e = true;
            q2 q2Var = kVar.f320490b;
            if (q2Var != null) {
                this.f320487d = 1;
                if (u2.d(q2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ac5.b bVar = kVar.f320491c;
        if (bVar != null) {
            ml2.c cVar = (ml2.c) bVar;
            ll2.e.a(cVar.f305784b, cVar.f305785c, cVar.f305783a, false, 4, null);
        }
        return f0.f319900a;
    }
}
