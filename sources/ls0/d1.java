package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f299516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f2 f2Var, Continuation continuation) {
        super(2, continuation);
        this.f299516e = f2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f299516e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299515d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c1 c1Var = new c1(this.f299516e);
            this.f299515d = 1;
            if (j.b("1023", c1Var, this) == aVar) {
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
