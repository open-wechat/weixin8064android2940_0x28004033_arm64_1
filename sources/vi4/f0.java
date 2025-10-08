package vi4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes6.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f382838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f382839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f382840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(long j16, m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f382839e = j16;
        this.f382840f = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f382839e, this.f382840f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382838d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f382838d = 1;
            if (j1.b(this.f382839e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f382840f.f382869o.setValue(q0.f382894f);
        return oh5.f0.f319900a;
    }
}
