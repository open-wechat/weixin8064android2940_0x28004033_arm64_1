package oz1;

import com.tencent.mm.plugin.facedetect.model.FaceContextData;
import com.tencent.mm.plugin.facedetect.model.FaceDetectReporter;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f323198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f323199e;

    public c(d dVar, int i16) {
        this.f323199e = dVar;
        this.f323198d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceContextData faceContextData;
        FaceContextData faceContextData2;
        try {
            try {
                w63.m mVar = this.f323199e.f323200d.f323246a;
                if (mVar != null) {
                    mVar.reset();
                }
            } catch (Exception e16) {
                s sVar = this.f323199e.f323200d;
                Object[] objArr = {e16.getMessage()};
                s sVar2 = s.f323243r;
                sVar.i("MicroMsg.FaceVideoRecorder", "hy: onError, reset mediaRecorder error: %s", objArr);
            }
            s.c(this.f323199e.f323200d);
            synchronized (this.f323199e.f323200d.f323247b) {
                this.f323199e.f323200d.f323249d = q.INITIALIZED;
            }
            synchronized (FaceContextData.class) {
                faceContextData = FaceContextData.f94413e;
            }
            if (faceContextData != null) {
                synchronized (FaceContextData.class) {
                    faceContextData2 = FaceContextData.f94413e;
                }
                FaceDetectReporter.d(faceContextData2.f94414d, 2, this.f323198d);
            }
        } catch (Throwable th6) {
            s.c(this.f323199e.f323200d);
            throw th6;
        }
    }
}
