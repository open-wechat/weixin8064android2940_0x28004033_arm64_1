package uz1;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class b implements Camera.PreviewCallback {

    /* renamed from: d */
    public final /* synthetic */ Camera.PreviewCallback f377018d;

    /* renamed from: e */
    public final /* synthetic */ q f377019e;

    public b(q qVar, Camera.PreviewCallback previewCallback) {
        this.f377019e = qVar;
        this.f377018d = previewCallback;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        x3.h(new a(this));
        Camera.PreviewCallback previewCallback = this.f377018d;
        if (previewCallback != null) {
            previewCallback.onPreviewFrame(bArr, camera);
        }
        camera.addCallbackBuffer(bArr);
    }
}
