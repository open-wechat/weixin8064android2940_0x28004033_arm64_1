package nz1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class t implements pz1.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceDetectUI f315573a;

    public t(FaceDetectUI faceDetectUI) {
        this.f315573a = faceDetectUI;
    }

    @Override // pz1.z
    public void a(int i16) {
        m2.j("MicroMsg.FaceDetectUI", "onPreviewInitDone: %d", Integer.valueOf(i16));
        FaceDetectUI faceDetectUI = this.f315573a;
        if (i16 == 0) {
            int i17 = FaceDetectUI.A;
            faceDetectUI.getClass();
            if (oz1.s.e().f323253h) {
                oz1.s.e().g(faceDetectUI.f94544r.getCameraRotation(), faceDetectUI.f94544r.getCameraPreivewWidth(), faceDetectUI.f94544r.getCameraPreviewHeight(), false, 0, faceDetectUI.f94544r.getCameraBestWidth(), faceDetectUI.f94544r.getCameraPreviewHeight(), true, false);
            }
            faceDetectUI.f94544r.d(false, faceDetectUI.f94535f);
            x3.i(new u(faceDetectUI), 500L);
            return;
        }
        if (i16 == 1) {
            int i18 = FaceDetectUI.A;
            faceDetectUI.L6(4, 90016, "preview error", faceDetectUI.getString(R.string.jio));
        } else if (i16 == 2) {
            String string = faceDetectUI.getString(R.string.hh8);
            int i19 = FaceDetectUI.A;
            faceDetectUI.L6(4, 90008, "camera permission not granted", string);
        }
    }
}
