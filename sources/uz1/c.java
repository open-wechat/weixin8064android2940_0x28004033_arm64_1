package uz1;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements Camera.PreviewCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f377020d;

    public c(q qVar) {
        this.f377020d = qVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        q qVar = this.f377020d;
        if (qVar.N) {
            if (qVar.f377049q && this.f377020d.f377050r && this.f377020d.G == 2) {
                rz1.j.f351087a.a(bArr, camera);
                return;
            }
            return;
        }
        if (qVar.f377038J != null) {
            if (qVar.M) {
                int i16 = qVar.L.get();
                q qVar2 = this.f377020d;
                if (i16 >= qVar2.K) {
                    m2.j("MicroMsg.FaceReflectCam", "drop frame  %d", Integer.valueOf(qVar2.L.get()));
                    return;
                }
            }
            q qVar3 = this.f377020d;
            qVar3.f377038J.postToWorker(qVar3.M ? new n(qVar3, bArr, camera) : new o(qVar3, bArr, camera));
        }
    }
}
