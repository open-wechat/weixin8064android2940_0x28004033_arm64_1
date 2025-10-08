package al4;

import android.graphics.PointF;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wexnet.v;
import com.tencent.mm.xeffect.WeChatCls;
import com.tencent.mm.xeffect.WeFaceCluster;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import com.tencent.wevision2.modules.ocr.Reporter;
import com.tencent.wevision2.modules.ocr.TextRecognizer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kc0.k;
import kotlin.jvm.internal.o;
import lc0.a0;
import wm4.d5;
import wm4.s3;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a */
    public long f4159a;

    /* renamed from: b */
    public long f4160b;

    /* renamed from: c */
    public long f4161c;

    /* renamed from: d */
    public TextRecognizer f4162d;

    /* renamed from: e */
    public Reporter f4163e;

    /* renamed from: f */
    public boolean f4164f;

    /* renamed from: g */
    public final Object f4165g = new Object();

    public e() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        d5.a();
    }

    public final String a(Buffer dataBuffer, int i16, int i17) {
        o.g(dataBuffer, "dataBuffer");
        synchronized (this.f4165g) {
            TextRecognizer textRecognizer = this.f4162d;
            if (textRecognizer == null) {
                m2.j("MicroMsg.WeChatClsManager", "aplyOcrReq >> no init: return", null);
                return null;
            }
            String strRecognizeText = textRecognizer.recognizeText(new PixelBuffer(i16, i17, 3, (ByteBuffer) dataBuffer));
            f();
            m2.j("MicroMsg.WeChatClsManager", "WeVision2.TextRecognizer recognize >> result: return", null);
            return strRecognizeText;
        }
    }

    public final String b(PointF[][] pointFArr) {
        if (pointFArr == null) {
            return "";
        }
        if (pointFArr.length == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("{\"data\": [");
        int length = pointFArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            sb6.append("[");
            PointF[] pointFArr2 = pointFArr[i16];
            int length2 = pointFArr2.length;
            for (int i17 = 0; i17 < length2; i17++) {
                PointF pointF = pointFArr2[i17];
                sb6.append("[");
                sb6.append(pointF.x);
                sb6.append(", ");
                sb6.append(pointF.y);
                sb6.append("]");
                if (i17 < pointFArr2.length - 1) {
                    sb6.append(", ");
                }
            }
            sb6.append("]");
            if (i16 < pointFArr.length - 1) {
                sb6.append(", ");
            }
        }
        sb6.append("]}");
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final void c() {
        m2.j("MicroMsg.WeChatClsManager", "destroyOcrEnv", null);
        synchronized (this.f4165g) {
            TextRecognizer textRecognizer = this.f4162d;
            if (textRecognizer != null) {
                textRecognizer.destroy();
            }
            this.f4162d = null;
            Reporter reporter = this.f4163e;
            if (reporter != null) {
                reporter.destroy();
            }
            this.f4163e = null;
        }
    }

    public final boolean d(boolean z16) {
        ((a0) n0.c(a0.class)).getClass();
        s3 s3Var = s3.f393929a;
        String strA = s3Var.a("MODEL_OCR_DET");
        String strA2 = s3Var.a("MODEL_OCR_REC_MODEL");
        String strA3 = s3Var.a("MODEL_OCR_REC_MAP");
        if (!(strA == null || strA.length() == 0)) {
            if (!(strA2 == null || strA2.length() == 0)) {
                if (!(strA3 == null || strA3.length() == 0)) {
                    this.f4164f = z16;
                    m2.j("MicroMsg.WeChatClsManager", "ocr in initOcrEnv allowNPU val " + z16, null);
                    ((com.tencent.mm.wexnet.a) ((yr.s3) n0.c(yr.s3.class))).getClass();
                    String strC = v.f201001a.c();
                    synchronized (this.f4165g) {
                        DnnInferenceOptions dnnInferenceOptions = new DnnInferenceOptions();
                        dnnInferenceOptions.autoClearMemory = true;
                        dnnInferenceOptions.enablesNPU = z16;
                        dnnInferenceOptions.cachePath = strC;
                        this.f4162d = new TextRecognizer(strA, strA2, strA3, dnnInferenceOptions);
                        this.f4163e = new Reporter(10000);
                        m2.j("MicroMsg.WeChatClsManager", "init WeVision2.TextRecoginzer success", null);
                    }
                    return true;
                }
            }
        }
        m2.e("MicroMsg.WeChatClsManager", "ocr model is null", null);
        return false;
    }

    public final void e() {
        m2.j("MicroMsg.WeChatClsManager", "release", null);
        synchronized (this.f4165g) {
            TextRecognizer textRecognizer = this.f4162d;
            if (textRecognizer != null) {
                textRecognizer.destroy();
            }
            this.f4162d = null;
            Reporter reporter = this.f4163e;
            if (reporter != null) {
                reporter.destroy();
            }
            this.f4163e = null;
        }
        long j16 = this.f4159a;
        if (j16 != 0) {
            WeChatCls.nRelease(j16);
        }
        if (this.f4161c != 0) {
            WeFaceCluster.nFlushReport(this.f4160b);
            WeFaceCluster.nRelease(this.f4161c, this.f4160b);
        }
        this.f4161c = 0L;
        this.f4159a = 0L;
        this.f4160b = 0L;
    }

    public final boolean f() {
        String strPurgeData;
        Reporter reporter = this.f4163e;
        if (reporter != null) {
            strPurgeData = reporter != null ? reporter.purgeData() : null;
            if (!(strPurgeData == null || strPurgeData.length() == 0)) {
                if (this.f4164f) {
                    strPurgeData = "Npu,FP32," + strPurgeData + ",3";
                } else {
                    strPurgeData = "Cpu,INT8," + strPurgeData + ",2";
                }
            }
        } else {
            strPurgeData = null;
        }
        if (strPurgeData == null || strPurgeData.length() == 0) {
            m2.j("MicroMsg.WeChatClsManager.MobileOCRReport", "Nothing to report", null);
        } else {
            m2.j("MicroMsg.WeChatClsManager.MobileOCRReport", "report MobileOCR data using protocal 28950, data: " + strPurgeData, null);
            ql3.f.INSTANCE.kvStat((int) 28950, strPurgeData);
        }
        return true;
    }
}
