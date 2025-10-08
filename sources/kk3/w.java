package kk3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f291012d;

    public w(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        this.f291012d = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strB = mt4.c.b("mp4");
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        Context context = a3.f181960a;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = this.f291012d;
        ((m70.g) b0Var).fa(context, captureDataManager$CaptureVideoNormalModel.f146447e, strB);
        m2.j("MicroMsg.MediaFileUtil", "handleRemuxVideo save video" + captureDataManager$CaptureVideoNormalModel.f146447e + " exist:" + w6.k(captureDataManager$CaptureVideoNormalModel.f146447e) + " to:" + strB, null);
        mt4.c.f(strB, a3.f181960a);
    }
}
