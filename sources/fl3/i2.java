package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ct4.z f231385e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI, ct4.z zVar, Continuation continuation) {
        super(2, continuation);
        this.f231384d = repairerImageLoaderDemoUI;
        this.f231385e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f231384d, this.f231385e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i2 i2Var = (i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        pe0.j.b((pe0.j) ((oh5.n) this.f231384d.h).getValue(), this.f231385e, null, 2, null);
        return oh5.f0.f319900a;
    }
}
