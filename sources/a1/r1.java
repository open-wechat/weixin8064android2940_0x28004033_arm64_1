package a1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f312e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f313f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(f1 f1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f312e = f1Var;
        this.f313f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f312e, this.f313f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f311d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f1 f1Var = this.f312e;
            int i17 = this.f313f;
            this.f311d = 1;
            if (f1.g(f1Var, i17, 0, this, 2, null) == aVar) {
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
