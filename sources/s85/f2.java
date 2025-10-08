package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(int i16, Continuation continuation) {
        super(2, continuation);
        this.f353892d = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f353892d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f2 f2Var = (f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = i2.f353906c;
        if (aVar2 != null) {
            aVar2.Y(this.f353892d);
        }
        return oh5.f0.f319900a;
    }
}
