package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f354029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(int i16, Continuation continuation) {
        super(2, continuation);
        this.f354029d = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f354029d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z1 z1Var = (z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = i2.f353906c;
        if (aVar2 != null) {
            aVar2.b(this.f354029d);
        }
        return oh5.f0.f319900a;
    }
}
