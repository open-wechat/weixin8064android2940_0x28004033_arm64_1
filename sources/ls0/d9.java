package ls0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class d9 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a */
    public final /* synthetic */ q9 f299526a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f299527b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f299528c;

    public d9(q9 q9Var, di5.l lVar, di5.l lVar2) {
        this.f299526a = q9Var;
        this.f299527b = lVar;
        this.f299528c = lVar2;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "first frame did present", null);
        this.f299526a.getClass();
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCFirstImpression", "MJShootComposing", "", 0);
        bv4.m mVarC = bv4.n0.c(zj0.m0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zj0.m0.Pf((zj0.m0) mVarC, "mjpublisher_first_impression", null, "Completed", null, 8, null);
        ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).sb(false);
        di5.l lVar = this.f299527b;
        if (lVar != null) {
            lVar.invoke(mJError);
        }
        this.f299528c.invoke(mJError);
    }
}
