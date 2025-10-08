package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l9 f430445e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(l9 l9Var, Continuation continuation) {
        super(2, continuation);
        this.f430445e = l9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d9(this.f430445e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430444d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f430444d = 1;
            if (l9.O3(this.f430445e, this) == aVar) {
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
