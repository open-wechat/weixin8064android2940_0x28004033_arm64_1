package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f257448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x2 f257449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f257450f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(x2 x2Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f257449e = x2Var;
        this.f257450f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f257449e, this.f257450f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f257448d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f257448d = 1;
            x2 x2Var = this.f257449e;
            Object objA = ((kotlinx.coroutines.flow.y0) x2Var.f257885j).a(new q2(x2Var, this.f257450f), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
