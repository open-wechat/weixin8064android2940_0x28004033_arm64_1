package nz1;

import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f315575d;

    public v(w wVar) {
        this.f315575d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f315575d.f315577e;
        if (zVar != null) {
            x xVar = (x) zVar;
            xVar.getClass();
            m2.j("MicroMsg.FaceDetectUI", "set result and return to FaceDetectPrepareUI", null);
            FaceDetectUI faceDetectUI = xVar.f315579a;
            faceDetectUI.f94550x = true;
            faceDetectUI.K6(0, 0, "collect data ok", null);
        }
    }
}
