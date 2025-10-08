package ap0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f8476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f8477e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f8477e = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f8477e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f8476d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = this.f8477e.G3();
            this.f8476d = 1;
            if (y8VarG3.j4(this) == aVar) {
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
