package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes15.dex */
public final class pa implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MJCamoSession f299922a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f299923b;

    public pa(MJCamoSession mJCamoSession, di5.l lVar) {
        this.f299922a = mJCamoSession;
        this.f299923b = lVar;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "teardown finish", null);
        this.f299922a.O();
        this.f299923b.invoke(mJError);
    }
}
