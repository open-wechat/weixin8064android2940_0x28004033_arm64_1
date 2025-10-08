package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f375335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375336e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(3, continuation);
        this.f375336e = maasFakeVideoPlayUIC;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        u uVar = new u(this.f375336e, (Continuation) obj3);
        uVar.f375335d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f375335d;
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this.f375336e;
        m2.n(maasFakeVideoPlayUIC.f65712d, th6, "creation error", new Object[0]);
        maasFakeVideoPlayUIC.f("creation error");
        return oh5.f0.f319900a;
    }
}
