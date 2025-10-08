package w63;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f389240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f389241e;

    public f0(k0 k0Var, byte[] bArr) {
        this.f389241e = k0Var;
        this.f389240d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        k0 k0Var = this.f389241e;
        k0Var.getClass();
        byte[] bArr = this.f389240d;
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    if (x8.K0(k0Var.f389292x)) {
                        m2.e("MicroMsg.MMSightFFMpegRecorder", "saveVideoThumbImpl, thumbpath is null", null);
                        k0Var.f389294z = false;
                        return;
                    }
                    int i18 = k0Var.f389285q;
                    int i19 = (i18 == 0 || i18 == 180) ? k0Var.f389283o : k0Var.f389284p;
                    int i26 = (i18 == 0 || i18 == 180) ? k0Var.f389284p : k0Var.f389283o;
                    YuvImage yuvImage = new YuvImage(bArr, 17, i19, i26, null);
                    Rect rect = new Rect(0, 0, i19, i26);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Bitmap bitmapA = com.tencent.mm.graphics.e.a(byteArray, 0, byteArray.length);
                    VideoTransPara videoTransPara = k0Var.A;
                    if (videoTransPara != null && Math.min(bitmapA.getWidth(), bitmapA.getHeight()) > videoTransPara.f66766t) {
                        int width = bitmapA.getWidth();
                        int height = bitmapA.getHeight();
                        int i27 = videoTransPara.f66766t;
                        if (i27 <= 0) {
                            i27 = videoTransPara.f66753d;
                        }
                        if (width < height) {
                            i17 = (int) (height / ((width * 1.0f) / i27));
                        } else {
                            int i28 = i27;
                            i27 = (int) (width / ((height * 1.0f) / i27));
                            i17 = i28;
                        }
                        bitmapA = Bitmap.createScaledBitmap(bitmapA, i27, i17, true);
                    }
                    if (!k0Var.F || (i16 = k0Var.G) == 180) {
                        int i29 = k0Var.f389285q;
                        if (k0Var.G == 180 && (i29 = i29 + 180) > 360) {
                            i29 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
                        }
                        bitmapA = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, i29);
                    } else if (Math.abs(k0Var.f389285q - i16) == 0) {
                        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, 180.0f);
                        m2.j("MicroMsg.MMSightFFMpegRecorder", "bitmap recycle %s", bitmapA.toString());
                        bitmapA.recycle();
                        bitmapA = bitmapS0;
                    }
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapA, 60, Bitmap.CompressFormat.JPEG, k0Var.f389292x, true);
                    m2.j("MicroMsg.MMSightFFMpegRecorder", "saveVideoThumb to: %s, cameraOrientation: %s, width: %s, height: %s", k0Var.f389292x, Integer.valueOf(k0Var.f389285q), Integer.valueOf(bitmapA.getWidth()), Integer.valueOf(bitmapA.getHeight()));
                    return;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightFFMpegRecorder", "saveVideoThumb error: %s", e16.getMessage());
                k0Var.f389294z = false;
                return;
            }
        }
        m2.e("MicroMsg.MMSightFFMpegRecorder", "saveVideoThumbImpl, data is null", null);
        k0Var.f389294z = false;
    }
}
