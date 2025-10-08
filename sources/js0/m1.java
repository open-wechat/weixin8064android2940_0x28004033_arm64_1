package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f283608f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(m7 m7Var, String str, Map map, Continuation continuation) {
        super(2, continuation);
        this.f283606d = m7Var;
        this.f283607e = str;
        this.f283608f = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f283606d, this.f283607e, this.f283608f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var = (m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283606d.f283623d, "markMCDidStartExporting", null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283606d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.s(this.f283607e, this.f283608f);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283606d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
