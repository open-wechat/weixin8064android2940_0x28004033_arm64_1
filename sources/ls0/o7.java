package ls0;

import android.graphics.Bitmap;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class o7 implements com.tencent.maas.camstudio.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f299892a;

    public o7(di5.p pVar) {
        this.f299892a = pVar;
    }

    @Override // com.tencent.maas.camstudio.z
    public final void a(MJCamSpatialDesc mJCamSpatialDesc, Bitmap bitmap, MJError mJError) {
        di5.p pVar = this.f299892a;
        if (mJCamSpatialDesc == null || bitmap == null) {
            pVar.invoke(null, mJError);
        } else {
            pVar.invoke(new oh5.l(mJCamSpatialDesc, bitmap), mJError);
        }
    }
}
