package el3;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f221993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f221994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb3.d f221995f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h2 h2Var, qb3.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f221994e = h2Var;
        this.f221995f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f221994e, this.f221995f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f221993d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f221993d = 1;
            if (this.f221994e.emit(this.f221995f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
