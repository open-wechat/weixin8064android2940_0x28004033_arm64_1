package b1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f10684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10685f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(r1 r1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f10684e = r1Var;
        this.f10685f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f10684e, this.f10685f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10683d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r1 r1Var = this.f10684e;
            int i17 = this.f10685f;
            this.f10683d = 1;
            if (r1.g(r1Var, i17, 0, this, 2, null) == aVar) {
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
