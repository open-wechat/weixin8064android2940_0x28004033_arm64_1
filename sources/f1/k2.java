package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2.a0 f225141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f225142f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(l2.a0 a0Var, l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225141e = a0Var;
        this.f225142f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f225141e, this.f225142f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225140d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f225140d = 1;
            Object objB = x0.u1.b(this.f225141e, new w2(this.f225142f, null), this);
            if (objB != aVar) {
                objB = f0Var;
            }
            if (objB == aVar) {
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
