package f74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u7 f226796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(u7 u7Var, Continuation continuation) {
        super(2, continuation);
        this.f226796e = u7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k7(this.f226796e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226795d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f226795d = 1;
            if (u7.g(this.f226796e, this) == aVar) {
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
