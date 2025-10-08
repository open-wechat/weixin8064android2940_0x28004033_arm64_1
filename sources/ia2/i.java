package ia2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class i extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f268911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f268912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f268912e = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f268912e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268911d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f268911d = 1;
            if (j1.b(2000L, this) == aVar) {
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
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        h hVar = new h(this.f268912e, null);
        this.f268911d = 2;
        if (kotlinx.coroutines.l.g(f3Var, hVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
