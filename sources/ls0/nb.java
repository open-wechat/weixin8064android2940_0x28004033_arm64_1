package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes15.dex */
public final class nb implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f299870a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJCamoSession f299871b;

    public nb(di5.l lVar, MJCamoSession mJCamoSession) {
        this.f299870a = lVar;
        this.f299871b = mJCamoSession;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        this.f299870a.invoke(mJError);
        if (mJError == null) {
            this.f299871b.r0();
        }
    }
}
