package pz1;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class j implements Camera.PreviewCallback {
    public j(m mVar) {
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        com.tencent.mm.plugin.facedetect.model.v.b().c(bArr);
    }
}
