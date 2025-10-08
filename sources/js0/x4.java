package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(m7 m7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f283805d = m7Var;
        this.f283806e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x4(this.f283805d, this.f283806e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x4 x4Var = (x4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283805d.f283623d, "notifyMCTextFinishTyping: text=" + this.f283806e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283805d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.d1(this.f283806e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283805d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
