package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes15.dex */
public final class pb implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f299924a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJCamoSession f299925b;

    public pb(di5.l lVar, MJCamoSession mJCamoSession) {
        this.f299924a = lVar;
        this.f299925b = mJCamoSession;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        this.f299924a.invoke(mJError);
        if (mJError == null) {
            this.f299925b.r0();
        }
    }
}
