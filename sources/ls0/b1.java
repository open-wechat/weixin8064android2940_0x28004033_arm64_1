package ls0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes15.dex */
public final class b1 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a */
    public final /* synthetic */ f2 f299451a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f299452b;

    public b1(f2 f2Var, di5.l lVar) {
        this.f299451a = f2Var;
        this.f299452b = lVar;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "teardown finish", null);
        this.f299451a.f299566d.y();
        this.f299452b.invoke(mJError);
    }
}
