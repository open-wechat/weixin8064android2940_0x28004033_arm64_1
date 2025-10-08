package wl0;

import android.graphics.Bitmap;
import android.hardware.Camera;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q implements Camera.PictureCallback {

    /* renamed from: a */
    public final /* synthetic */ t f393379a;

    /* renamed from: b */
    public final /* synthetic */ int f393380b;

    /* renamed from: c */
    public final /* synthetic */ int f393381c;

    /* renamed from: d */
    public final /* synthetic */ int f393382d;

    /* renamed from: e */
    public final /* synthetic */ long f393383e;

    /* renamed from: f */
    public final /* synthetic */ Continuation f393384f;

    public q(t tVar, int i16, int i17, int i18, long j16, Continuation continuation) {
        this.f393379a = tVar;
        this.f393380b = i16;
        this.f393381c = i17;
        this.f393382d = i18;
        this.f393383e = j16;
        this.f393384f = continuation;
    }

    @Override // android.hardware.Camera.PictureCallback
    public final void onPictureTaken(byte[] bArr, Camera camera) {
        Bitmap bitmapC = x.C(bArr);
        int i16 = this.f393380b;
        int i17 = this.f393381c;
        int i18 = this.f393382d;
        t tVar = this.f393379a;
        Bitmap bitmapY = tVar.y(i16, i17, i18, bitmapC, !tVar.w());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f393383e;
        m2.j("MicroMsg.Camera.Camera1Impl", "takePicture return >> " + jCurrentTimeMillis, null);
        dm0.a aVar = dm0.a.f214982a;
        CameraReportStruct cameraReportStructA = aVar.a(tVar.f384190d);
        if (cameraReportStructA != null) {
            cameraReportStructA.X = 1;
        }
        CameraReportStruct cameraReportStructA2 = aVar.a(tVar.f384190d);
        if (cameraReportStructA2 != null) {
            cameraReportStructA2.f52855u = jCurrentTimeMillis;
        }
        this.f393384f.resumeWith(Result.m311constructorimpl(bitmapY));
    }
}
