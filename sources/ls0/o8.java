package ls0;

import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJCamSession f299893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(MJCamSession mJCamSession, q9 q9Var) {
        super(1);
        this.f299893d = mJCamSession;
        this.f299894e = q9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l complete = (di5.l) obj;
        kotlin.jvm.internal.o.g(complete, "complete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "teardown start", null);
        MJCamSession mJCamSession = this.f299893d;
        mJCamSession.Z(new n8(mJCamSession, complete));
        q9 q9Var = this.f299894e;
        q9Var.f299948d.a();
        q9Var.f299948d.p();
        return oh5.f0.f319900a;
    }
}
