package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(m7 m7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f283505d = m7Var;
        this.f283506e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g4(this.f283505d, this.f283506e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g4 g4Var = (g4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283505d.f283623d, "notifyMCSelectTextToSpeechRoleID: roleID=" + this.f283506e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283505d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.M0(this.f283506e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283505d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
