package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m7 f283470d;

    /* renamed from: e */
    public final /* synthetic */ String f283471e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(m7 m7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f283470d = m7Var;
        this.f283471e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e6(this.f283470d, this.f283471e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e6 e6Var = (e6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283470d.f283623d, "notifySCEnterTemplateTab: templateTabID=" + this.f283471e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283470d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.K1(this.f283471e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283470d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
