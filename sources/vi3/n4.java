package vi3;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f382652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f382653e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(s4 s4Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f382652d = s4Var;
        this.f382653e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n4(this.f382652d, this.f382653e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n4 n4Var = (n4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s4 s4Var = this.f382652d;
        li3.a aVar2 = s4Var.f382717d;
        Context context = s4Var.f382718e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar2.K3(3, this.f382653e, context);
        return oh5.f0.f319900a;
    }
}
