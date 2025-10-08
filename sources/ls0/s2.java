package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.i2 f299984e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(kotlinx.coroutines.flow.i2 i2Var, Continuation continuation) {
        super(2, continuation);
        this.f299984e = i2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f299984e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299983d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2 l2Var = l2.f299782a;
            this.f299983d = 1;
            obj = l2Var.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            return f0Var;
        }
        ((kotlinx.coroutines.flow.g3) this.f299984e).i(Boolean.TRUE);
        return f0Var;
    }
}
