package jr0;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282873e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f282873e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282872d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Objects.toString(this.f282873e.f283111s);
            if (this.f282873e.f283111s == v.f282944f) {
                z7 z7Var = this.f282873e;
                this.f282872d = 1;
                if (z7.i(z7Var, this) == aVar) {
                    return aVar;
                }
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
