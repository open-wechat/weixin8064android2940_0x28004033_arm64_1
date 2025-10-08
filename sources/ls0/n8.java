package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes15.dex */
public final class n8 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MJCamSession f299866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f299867b;

    public n8(MJCamSession mJCamSession, di5.l lVar) {
        this.f299866a = mJCamSession;
        this.f299867b = lVar;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "teardown finish", null);
        this.f299866a.y();
        this.f299867b.invoke(mJError);
    }
}
