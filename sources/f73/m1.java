package f73;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f226453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f226453d = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f226453d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var = (m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        o1 o1Var = this.f226453d;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            o1.a(o1Var);
            o1.b(o1Var);
        } catch (Throwable th6) {
            m2.e("StrategyAsyncMonitor", "startMonitorAsync catch throwable:" + th6, null);
        }
        return oh5.f0.f319900a;
    }
}
