package pz1;

import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;

/* loaded from: classes13.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceDetectView f331909d;

    public q(FaceDetectView faceDetectView) {
        this.f331909d = faceDetectView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceDetectView faceDetectView = this.f331909d;
        if (faceDetectView.f94588i != null && !faceDetectView.f94591o) {
            ((FaceDetectUI) this.f331909d.f94588i).M6(0, "");
        }
        this.f331909d.getClass();
    }
}
