package ls0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class gb implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a */
    public final /* synthetic */ vb f299647a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f299648b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f299649c;

    public gb(vb vbVar, di5.l lVar, di5.l lVar2) {
        this.f299647a = vbVar;
        this.f299648b = lVar;
        this.f299649c = lVar2;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "first frame did present", null);
        this.f299647a.getClass();
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCFirstImpression", "MJShootComposing", "", 0);
        bv4.m mVarC = bv4.n0.c(zj0.m0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zj0.m0.Pf((zj0.m0) mVarC, "mjpublisher_first_impression", null, "Completed", null, 8, null);
        ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).sb(false);
        di5.l lVar = this.f299648b;
        if (lVar != null) {
            lVar.invoke(mJError);
        }
        this.f299649c.invoke(mJError);
    }
}
