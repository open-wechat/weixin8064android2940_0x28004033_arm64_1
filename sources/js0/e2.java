package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283465f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(m7 m7Var, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283463d = m7Var;
        this.f283464e = str;
        this.f283465f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f283463d, this.f283464e, this.f283465f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e2 e2Var = (e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283463d.f283623d, "markSCDidEndRecording: recordedMediaFile=" + this.f283464e + ", reachDurationLimit=" + this.f283465f, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283463d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.K(this.f283464e, this.f283465f);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283463d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
