package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m7 f283567d;

    /* renamed from: e */
    public final /* synthetic */ boolean f283568e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(m7 m7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283567d = m7Var;
        this.f283568e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j5(this.f283567d, this.f283568e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j5 j5Var = (j5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283567d.f283623d, "notifySCAssetCreatingBeautyMakeupChanged: isBeautyMakeupEnabled=" + this.f283568e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283567d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.p1(this.f283568e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283567d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
