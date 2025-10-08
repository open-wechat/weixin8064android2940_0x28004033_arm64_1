package w63;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f389349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f389350e;

    public v0(w0 w0Var, byte[] bArr) {
        this.f389350e = w0Var;
        this.f389349d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        w0 w0Var = this.f389350e;
        w0Var.getClass();
        byte[] bArr = this.f389349d;
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    if (x8.K0(w0Var.f389382x)) {
                        m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "saveVideoThumbImpl, thumbpath is null", null);
                        w0Var.f389381w = false;
                        return;
                    }
                    int i18 = w0Var.f389375q;
                    int i19 = (i18 == 0 || i18 == 180) ? w0Var.f389372n : w0Var.f389373o;
                    int i26 = (i18 == 0 || i18 == 180) ? w0Var.f389373o : w0Var.f389372n;
                    YuvImage yuvImage = new YuvImage(bArr, 17, i19, i26, null);
                    Rect rect = new Rect(0, 0, i19, i26);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Bitmap bitmapA = com.tencent.mm.graphics.e.a(byteArray, 0, byteArray.length);
                    VideoTransPara videoTransPara = w0Var.B;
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
                    if (!w0Var.F || (i16 = w0Var.G) == 180) {
                        int i29 = w0Var.f389375q;
                        if (w0Var.G == 180 && (i29 = i29 + 180) > 360) {
                            i29 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
                        }
                        bitmapA = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, i29);
                    } else if (Math.abs(w0Var.f389375q - i16) == 0) {
                        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, 180.0f);
                        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "bitmap recycle %s", bitmapA.toString());
                        bitmapA.recycle();
                        bitmapA = bitmapS0;
                    }
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapA, 60, Bitmap.CompressFormat.JPEG, w0Var.f389382x, true);
                    m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "saveVideoThumb to: %s, cameraOrientation: %s, width: %s, height: %s %s", w0Var.f389382x, Integer.valueOf(w0Var.f389375q), Integer.valueOf(bitmapA.getWidth()), Integer.valueOf(bitmapA.getHeight()), Long.valueOf(w6.l(w0Var.f389382x)));
                    return;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "saveVideoThumb error: %s", e16.getMessage());
                w0Var.f389381w = false;
                return;
            }
        }
        m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "saveVideoThumbImpl, data is null", null);
        w0Var.f389381w = false;
    }
}
