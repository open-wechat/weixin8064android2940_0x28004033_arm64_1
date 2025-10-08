package vi3;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r5 f382637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f382638e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(r5 r5Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f382637d = r5Var;
        this.f382638e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m5(this.f382637d, this.f382638e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m5 m5Var = (m5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r5 r5Var = this.f382637d;
        li3.a aVar2 = r5Var.f382689d;
        Context context = r5Var.f382690e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar2.K3(2, this.f382638e, context);
        return oh5.f0.f319900a;
    }
}
