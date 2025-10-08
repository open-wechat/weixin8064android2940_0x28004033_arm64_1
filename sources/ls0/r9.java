package ls0;

import android.graphics.Bitmap;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes15.dex */
public final class r9 implements com.tencent.maas.camstudio.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f299971a;

    public r9(di5.p pVar) {
        this.f299971a = pVar;
    }

    @Override // com.tencent.maas.camstudio.z
    public final void a(MJCamSpatialDesc mJCamSpatialDesc, Bitmap bitmap, MJError mJError) {
        di5.p pVar = this.f299971a;
        if (mJCamSpatialDesc == null || bitmap == null) {
            pVar.invoke(null, mJError);
        } else {
            pVar.invoke(new oh5.l(mJCamSpatialDesc, bitmap), mJError);
        }
    }
}
