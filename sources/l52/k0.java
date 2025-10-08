package l52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f295920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f295921e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f295921e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f295921e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f295920d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1VarA = p1.L.a();
            boolean z16 = this.f295921e;
            this.f295920d = 1;
            if (p1.B2(p1VarA, true, true, z16, null, false, this, 24, null) == aVar) {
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
