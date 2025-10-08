package pz1;

import android.graphics.Rect;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceDetectCameraView f331886d;

    public a(FaceDetectCameraView faceDetectCameraView) {
        this.f331886d = faceDetectCameraView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceDetectCameraView faceDetectCameraView = this.f331886d;
        Rect rect = faceDetectCameraView.f94572v;
        long j16 = faceDetectCameraView.f94563m;
        synchronized (faceDetectCameraView) {
            m2.j("MicroMsg.FaceDetectCameraView", "hy: request clear queue", null);
            com.tencent.mm.plugin.facedetect.model.y.f94506f.removeCallbacksAndMessages(null);
            faceDetectCameraView.f94572v = rect;
            faceDetectCameraView.H();
            ((m) faceDetectCameraView.f94576z).c(j16);
        }
        faceDetectCameraView.f94567q = false;
    }
}
