package b1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x0.o2;

/* loaded from: classes12.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f10652e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f10653f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(r1 r1Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f10652e = r1Var;
        this.f10653f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f10652e, this.f10653f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10651d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r1 r1Var = this.f10652e;
            float f16 = this.f10653f;
            this.f10651d = 1;
            if (o2.b(r1Var, f16, null, this, 2, null) == aVar) {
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
