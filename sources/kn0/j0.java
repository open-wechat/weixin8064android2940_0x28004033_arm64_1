package kn0;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class j0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f291639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f291640e;

    public j0(o0 o0Var, byte[] bArr) {
        this.f291640e = o0Var;
        this.f291639d = bArr;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "BigSightMediaCodecMP4MuxRecorder_saveThumb";
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        o0 o0Var = this.f291640e;
        o0Var.getClass();
        byte[] bArr = this.f291639d;
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    if (x8.K0(o0Var.f291684y)) {
                        m2.e("MicroMsg.X264YUVMP4MuxRecorder", "saveVideoThumbImpl, thumbpath is null", null);
                        o0Var.A = false;
                        return;
                    }
                    int i18 = o0Var.f291676q;
                    int i19 = (i18 == 90 || i18 == 270) ? o0Var.f291674o : o0Var.f291675p;
                    int i26 = (i18 == 90 || i18 == 270) ? o0Var.f291675p : o0Var.f291674o;
                    YuvImage yuvImage = new YuvImage(bArr, 17, i19, i26, null);
                    Rect rect = new Rect(0, 0, i19, i26);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Bitmap bitmapA = com.tencent.mm.graphics.e.a(byteArray, 0, byteArray.length);
                    VideoTransPara videoTransPara = o0Var.B;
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
                    if (!o0Var.G || (i16 = o0Var.H) == 180) {
                        int i29 = o0Var.f291676q;
                        if (o0Var.H == 180 && (i29 = i29 + 180) > 360) {
                            i29 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
                        }
                        bitmapA = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, i29);
                    } else if (Math.abs(o0Var.f291676q - i16) == 0) {
                        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, 180.0f);
                        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "bitmap recycle %s", bitmapA.toString());
                        bitmapA.recycle();
                        bitmapA = bitmapS0;
                    }
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapA, 60, Bitmap.CompressFormat.JPEG, o0Var.f291684y, true);
                    m2.j("MicroMsg.X264YUVMP4MuxRecorder", "saveVideoThumb to: %s, cameraOrientation: %s, width: %s, height: %s", o0Var.f291684y, Integer.valueOf(o0Var.f291676q), Integer.valueOf(bitmapA.getWidth()), Integer.valueOf(bitmapA.getHeight()));
                    return;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.X264YUVMP4MuxRecorder", "saveVideoThumb error: %s", e16.getMessage());
                o0Var.A = false;
                return;
            }
        }
        m2.e("MicroMsg.X264YUVMP4MuxRecorder", "saveVideoThumbImpl, data is null", null);
        o0Var.A = false;
    }
}
