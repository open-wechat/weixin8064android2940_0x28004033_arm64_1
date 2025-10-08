package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f261823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f261824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(long j16, a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261823e = j16;
        this.f261824f = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f261823e, this.f261824f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261822d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e eVar = new e(-1, this.f261823e, 0L, 4, null);
            this.f261822d = 1;
            if (this.f261824f.G3(eVar, this) == aVar) {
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
