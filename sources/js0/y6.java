package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283825e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(m7 m7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f283824d = m7Var;
        this.f283825e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y6(this.f283824d, this.f283825e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y6 y6Var = (y6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283824d.f283623d, "notifySCSelectRecordingDurationLimitMode: recordingDurationLimitMode=" + this.f283825e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283824d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.e2(this.f283825e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283824d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
