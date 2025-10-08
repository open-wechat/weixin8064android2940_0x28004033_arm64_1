package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(m7 m7Var, Continuation continuation) {
        super(2, continuation);
        this.f283457d = m7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d6(this.f283457d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d6 d6Var = (d6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283457d.f283623d, "notifySCEnterTemplatePanelShowingMode", null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283457d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.J1();
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283457d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
