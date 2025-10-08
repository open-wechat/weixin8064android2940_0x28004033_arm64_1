package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f261816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f261817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(a1 a1Var, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f261816e = a1Var;
        this.f261817f = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f261816e, this.f261817f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261815d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f261815d = 1;
            if (this.f261816e.G3(this.f261817f, this) == aVar) {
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
