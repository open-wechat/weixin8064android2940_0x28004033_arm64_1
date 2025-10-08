package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348330e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s4(this.f348330e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348329d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f348329d = 1;
            MJTime mJTimeFromSeconds = MJTime.fromSeconds(0.0d);
            kotlin.jvm.internal.o.f(mJTimeFromSeconds, "fromSeconds(...)");
            if (this.f348330e.j4(true, mJTimeFromSeconds, this) == aVar) {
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
