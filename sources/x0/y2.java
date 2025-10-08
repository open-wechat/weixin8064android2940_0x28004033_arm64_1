package x0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f419039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f419040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f419041f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(d5 d5Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f419040e = d5Var;
        this.f419041f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y2(this.f419040e, this.f419041f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419039d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m3 m3Var = (m3) this.f419040e.getValue();
            this.f419039d = 1;
            if (m3Var.c(this.f419041f, this) == aVar) {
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
