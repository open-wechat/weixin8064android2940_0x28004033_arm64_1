package pz1;

import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.t0;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t0 f331912d;

    /* renamed from: e */
    public final /* synthetic */ FaceDetectView f331913e;

    public s(FaceDetectView faceDetectView, t0 t0Var) {
        this.f331913e = faceDetectView;
        this.f331912d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iEngineReleaseCurrMotion;
        FaceProNative.FaceResult faceResultL;
        this.f331913e.f94583d.G();
        if (this.f331912d != null) {
            synchronized (this.f331913e.f94583d) {
                com.tencent.mm.plugin.facedetect.model.y.f94506f.removeCallbacksAndMessages(null);
                com.tencent.mm.plugin.facedetect.model.y yVar = com.tencent.mm.plugin.facedetect.model.y.INSTANCE;
                FaceProNative faceProNative = yVar.f94508d.f94510i.f94509a;
                if (faceProNative == null) {
                    m2.e("MicroMsg.FaceDetectNativeManager", "hy: init motion no instance", null);
                    iEngineReleaseCurrMotion = -3;
                } else {
                    iEngineReleaseCurrMotion = faceProNative.engineReleaseCurrMotion();
                }
                faceResultL = yVar.f94508d.l();
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(iEngineReleaseCurrMotion);
                objArr[1] = Integer.valueOf(faceResultL != null ? faceResultL.result : ShareConstants.ERROR_LOAD_GET_INTENT_FAIL);
                m2.j("MicroMsg.FaceDetectCameraView", "hy: motionResult: %d, finalResult: %d", objArr);
            }
            ((mz1.b) this.f331912d).a(faceResultL);
        }
    }
}
