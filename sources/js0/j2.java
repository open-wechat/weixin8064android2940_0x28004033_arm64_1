package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f283562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283563f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283564g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(m7 m7Var, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f283561d = m7Var;
        this.f283562e = i16;
        this.f283563f = i17;
        this.f283564g = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f283561d, this.f283562e, this.f283563f, this.f283564g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283561d.f283623d, "markSCWillStartAssetCreating: assetCount=" + this.f283562e + ", imageCount=" + this.f283563f + ", videoCount=" + this.f283564g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283561d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.P(this.f283562e, this.f283563f, this.f283564g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283561d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
