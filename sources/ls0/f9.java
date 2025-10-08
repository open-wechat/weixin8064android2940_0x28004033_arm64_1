package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f299589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(q9 q9Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f299588e = q9Var;
        this.f299589f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f9(this.f299588e, this.f299589f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299587d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.l lVar = this.f299589f;
            q9 q9Var = this.f299588e;
            e9 e9Var = new e9(q9Var, lVar);
            this.f299587d = 1;
            if (q9Var.c("1008", e9Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
