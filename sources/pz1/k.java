package pz1;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.plugin.facedetect.model.FaceCharacteristicsResult;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f331898d;

    public k(l lVar) {
        this.f331898d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        FaceDetectCameraView faceDetectCameraView = this.f331898d.f331899a.f331903d;
        long j16 = faceDetectCameraView.f94564n;
        long j17 = jElapsedRealtime - j16;
        if (j16 < 0 || j17 > faceDetectCameraView.f94563m) {
            faceDetectCameraView.f94564n = jElapsedRealtime;
            byte[] bArr = faceDetectCameraView.A;
            synchronized (faceDetectCameraView.f94570t) {
                if (!faceDetectCameraView.f94569s) {
                    m2.s("MicroMsg.FaceDetectCameraView", "hy: not requesting scanning. stop send msg", null);
                    return;
                }
                if (bArr != null && !faceDetectCameraView.B) {
                    faceDetectCameraView.B = true;
                    com.tencent.mm.plugin.facedetect.model.y yVar = com.tencent.mm.plugin.facedetect.model.y.INSTANCE;
                    int iB = ((m) faceDetectCameraView.f94576z).b();
                    int iA = ((m) faceDetectCameraView.f94576z).a();
                    m mVar = (m) faceDetectCameraView.f94576z;
                    synchronized (mVar.f331903d.f94571u) {
                        i16 = mVar.f331900a.f94486g;
                    }
                    FaceCharacteristicsResult faceCharacteristicsResultB = yVar.f94508d.f94510i.b(bArr, iB, iA, 1, i16);
                    faceDetectCameraView.B = false;
                    Message messageObtainMessage = FaceDetectCameraView.C.obtainMessage();
                    messageObtainMessage.what = 1;
                    messageObtainMessage.obj = faceCharacteristicsResultB;
                    messageObtainMessage.sendToTarget();
                }
            }
        }
    }
}
