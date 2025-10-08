package f74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f226968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f226969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(long j16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f226968e = j16;
        this.f226969f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s4(this.f226968e, this.f226969f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226967d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r4 r4Var = new r4(this.f226969f, null);
            this.f226967d = 1;
            if (kotlinx.coroutines.y3.b(this.f226968e, r4Var, this) == aVar) {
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
