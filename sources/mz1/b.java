package mz1;

import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.t0;
import com.tencent.mm.plugin.facedetect.model.y;
import com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b implements t0 {

    /* renamed from: a */
    public final /* synthetic */ FaceDetectProcessService f307816a;

    public b(FaceDetectProcessService faceDetectProcessService) {
        this.f307816a = faceDetectProcessService;
    }

    public void a(FaceProNative.FaceResult faceResult) {
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(faceResult == null);
        objArr[1] = Integer.valueOf(faceResult != null ? faceResult.result : -1);
        m2.j("MicroMsg.FaceDetectProcessService", "release out result == null:%b, result: %d", objArr);
        if (faceResult != null && faceResult.result == 0) {
            y.f94506f.postToWorker(new a(this, faceResult));
        } else {
            m2.j("MicroMsg.FaceDetectProcessService", "release out data not valid", null);
            this.f307816a.j(1, faceResult != null ? faceResult.result : -1);
        }
    }
}
