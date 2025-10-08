package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f347880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f347880e = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d7(this.f347880e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347879d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f347879d = 1;
            if (this.f347880e.X3(this) == aVar) {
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
