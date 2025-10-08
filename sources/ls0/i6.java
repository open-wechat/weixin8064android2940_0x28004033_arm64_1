package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299691e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(l7 l7Var, Continuation continuation) {
        super(2, continuation);
        this.f299691e = l7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i6(this.f299691e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299690d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h6 h6Var = new h6(this.f299691e);
            this.f299690d = 1;
            if (pc.d("223", h6Var, this) == aVar) {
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
