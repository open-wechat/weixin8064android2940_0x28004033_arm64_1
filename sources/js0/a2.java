package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283402e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f283403f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(m7 m7Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f283401d = m7Var;
        this.f283402e = str;
        this.f283403f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f283401d, this.f283402e, this.f283403f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a2 a2Var = (a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283401d.f283623d, "markSCDidEndAssetCreating: endReason=" + this.f283402e + ", resultMediaFilePath=" + this.f283403f, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283401d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.G(this.f283402e, this.f283403f);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283401d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
