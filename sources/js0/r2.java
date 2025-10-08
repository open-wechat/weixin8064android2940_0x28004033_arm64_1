package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f283703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(m7 m7Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f283702d = m7Var;
        this.f283703e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f283702d, this.f283703e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r2 r2Var = (r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283702d.f283623d, "notifyMCAddAssets: addedAssetCount=" + this.f283703e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283702d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.X(this.f283703e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283702d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
