package g95;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f236907d;

    /* renamed from: e, reason: collision with root package name */
    public int f236908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f236909f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f236909f = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f236909f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        q2 q2VarD;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f236908e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = this.f236909f;
            q2 q2VarD2 = kotlinx.coroutines.l.d((x0) nVar.f236925h.getValue(), null, null, new c(nVar, null), 3, null);
            q2VarD = kotlinx.coroutines.l.d((x0) nVar.f236927m.getValue(), null, null, new d(nVar, null), 3, null);
            this.f236907d = q2VarD;
            this.f236908e = 1;
            if (((b3) q2VarD2).S(this) == aVar) {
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
            q2VarD = (q2) this.f236907d;
            ResultKt.throwOnFailure(obj);
        }
        this.f236907d = null;
        this.f236908e = 2;
        if (((b3) q2VarD).S(this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
