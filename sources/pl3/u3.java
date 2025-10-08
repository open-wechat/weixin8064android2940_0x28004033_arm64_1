package pl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f328316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f328317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.i2 f328318f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(kotlinx.coroutines.flow.h2 h2Var, kotlinx.coroutines.flow.i2 i2Var, Continuation continuation) {
        super(2, continuation);
        this.f328317e = h2Var;
        this.f328318f = i2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f328317e, this.f328318f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f328316d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t3 t3Var = new t3(this.f328318f);
            this.f328316d = 1;
            if (this.f328317e.a(t3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
