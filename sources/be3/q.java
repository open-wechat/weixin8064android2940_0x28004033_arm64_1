package be3;

import android.graphics.RectF;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.YTBizPalmRegister;
import java.security.NoSuchAlgorithmException;
import rd5.t0;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f14776e;

    public q(y yVar, byte[] bArr) {
        this.f14775d = yVar;
        this.f14776e = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        YTBizPalmRegister.Result resultProcess;
        this.f14775d.f14809i.set(true);
        y yVar = this.f14775d;
        Size size = yVar.f14808h;
        if (size == null) {
            yVar.f14809i.set(false);
            return;
        }
        try {
            YTBizPalmRegister yTBizPalmRegister = yVar.f14806f;
            resultProcess = yTBizPalmRegister != null ? yTBizPalmRegister.process(this.f14776e, size.getWidth(), size.getHeight()) : null;
        } catch (Exception e16) {
            m2.e("MicroMsg.PalmPrintCameraSettingUIC", "[setPreviewCallback] verify failed\uff1a " + e16.getMessage(), null);
            if (!this.f14775d.f14811n.get()) {
                m2.e("MicroMsg.PalmPrintCameraSettingUIC", "[setPreviewCallback] verify failed, final exit", null);
                ae3.g.f2712a.i(this.f14775d.getActivity(), 80012, "ERR_PALM_SDK_VERIFY", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            }
        }
        if (resultProcess == null) {
            this.f14775d.f14809i.set(false);
            return;
        }
        ((t0) t0.f344539d).B(new n(this.f14775d, resultProcess));
        y yVar2 = this.f14775d;
        RectF rectF = resultProcess.palmRect;
        yVar2.getClass();
        if (rectF != null) {
            if (rectF.left > 0.0f) {
                if (rectF.bottom > 0.0f) {
                    double d16 = yVar2.f14818u;
                    if (d16 > 0.0d) {
                        double d17 = yVar2.f14819v;
                        if (d17 > 0.0d) {
                            float f16 = 2;
                            yVar2.f14816s = (float) ((r6 + ((rectF.right - r6) / f16)) * d16);
                            float f17 = rectF.top;
                            yVar2.f14817t = (float) ((f17 + ((r8 - f17) / f16)) * d17);
                        }
                    }
                }
            }
        }
        y yVar3 = this.f14775d;
        if (!yVar3.f14815r && resultProcess.isFirstPalm) {
            yVar3.f14815r = true;
            yVar3.f14820w = System.currentTimeMillis();
            ((t0) t0.f344539d).B(new o(this.f14775d));
            y yVar4 = this.f14775d;
            kotlinx.coroutines.l.d(yVar4.f14804d, null, null, new p(yVar4, null), 3, null);
        }
        if (resultProcess.isQualifiedPalm) {
            this.f14775d.f14821x = System.currentTimeMillis();
        }
        if (resultProcess.tipCode == YTBizPalmRegister.Tip.YT_TIP_PIPELINE_SUCCESS) {
            y.B3(this.f14775d);
        }
        this.f14775d.f14809i.set(false);
    }
}
