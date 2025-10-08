package al4;

import android.graphics.PointF;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import com.tencent.wevision2.modules.ocr.TextRecognizer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import lc0.a0;
import wm4.s3;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public TextRecognizer f4168a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4169b = new Object();

    public final float a(Buffer dataBuffer, int i16, int i17) {
        o.g(dataBuffer, "dataBuffer");
        synchronized (this.f4169b) {
            TextRecognizer textRecognizer = this.f4168a;
            if (textRecognizer == null) {
                m2.j("MicroMsg.WeChatPicTranslateManager", "applyReq but handler is null", null);
                return 0.0f;
            }
            PointF[][] pointFArrDetect = textRecognizer.detect(new PixelBuffer(i16, i17, 3, (ByteBuffer) dataBuffer));
            boolean z16 = true;
            if (pointFArrDetect != null) {
                if (!(pointFArrDetect.length == 0)) {
                    z16 = false;
                }
            }
            return z16 ? 0.0f : 1.0f;
        }
    }

    public final int b() {
        if (this.f4168a != null) {
            return 0;
        }
        ((a0) n0.c(a0.class)).getClass();
        s3 s3Var = s3.f393929a;
        String strA = s3Var.a("MODEL_OCR_DET");
        String strA2 = s3Var.a("MODEL_OCR_REC_MODEL");
        String strA3 = s3Var.a("MODEL_OCR_REC_MAP");
        if (!(strA == null || strA.length() == 0)) {
            if (!(strA2 == null || strA2.length() == 0)) {
                if (!(strA3 == null || strA3.length() == 0)) {
                    synchronized (this.f4169b) {
                        DnnInferenceOptions dnnInferenceOptions = new DnnInferenceOptions();
                        dnnInferenceOptions.autoClearMemory = true;
                        this.f4168a = new TextRecognizer(strA, strA2, strA3, dnnInferenceOptions);
                        m2.j("MicroMsg.WeChatPicTranslateManager", "init WeVision2.TextRecoginzer success", null);
                    }
                    return 0;
                }
            }
        }
        m2.e("MicroMsg.WeChatPicTranslateManager", "ocr model is null", null);
        return 1;
    }
}
