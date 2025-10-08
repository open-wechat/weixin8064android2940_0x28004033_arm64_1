package xc5;

import android.graphics.SurfaceTexture;
import com.tencent.stubs.logger.Log;

/* loaded from: classes13.dex */
public class t extends l {

    /* renamed from: e */
    public final e0 f422503e;

    /* renamed from: f */
    public final SurfaceTexture f422504f;

    public t(e0 e0Var, SurfaceTexture surfaceTexture) {
        this.f422503e = e0Var;
        this.f422504f = surfaceTexture;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            this.f422497d = false;
            if (!((c) this.f422503e).f422472b || ((c) this.f422503e).f422473c) {
                return null;
            }
            Log.i("CameraTask.DefaultStartPreviewTask", "do start preview");
            ((c) this.f422503e).m(this.f422504f);
            return null;
        } catch (Exception e16) {
            Log.e("CameraTask.DefaultStartPreviewTask", "start preview failed! %s", e16.getMessage());
            Log.e("CameraTask.DefaultStartPreviewTask", e16, "startPreview exception");
            this.f422497d = true;
            return null;
        }
    }
}
