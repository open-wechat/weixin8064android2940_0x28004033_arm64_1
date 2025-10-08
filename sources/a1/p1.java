package a1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x0.o2;

/* loaded from: classes12.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f284e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(f1 f1Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f284e = f1Var;
        this.f285f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f284e, this.f285f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f1 f1Var = this.f284e;
            float f16 = this.f285f;
            this.f283d = 1;
            if (o2.b(f1Var, f16, null, this, 2, null) == aVar) {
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
