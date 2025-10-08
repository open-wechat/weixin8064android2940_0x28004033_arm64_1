package ls0;

import com.tencent.maas.camstudio.MJCamResourceManager;

/* loaded from: classes15.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f2 f2Var) {
        super(1);
        this.f299483d = f2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l complete = (di5.l) obj;
        kotlin.jvm.internal.o.g(complete, "complete");
        f2 f2Var = this.f299483d;
        f2Var.f299571i = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "teardown start", null);
        f2Var.f299566d.Z(new b1(f2Var, complete));
        MJCamResourceManager mJCamResourceManager = f2Var.f299567e;
        mJCamResourceManager.a();
        mJCamResourceManager.p();
        return oh5.f0.f319900a;
    }
}
