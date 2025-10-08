package pz1;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.facedetect.model.n0;
import java.util.List;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f331897d;

    public i(m mVar) {
        this.f331897d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f331897d.f331903d.f94571u) {
            n0 n0Var = this.f331897d.f331900a;
            if (n0Var == null) {
                return;
            }
            n0Var.c(null);
            com.tencent.mm.plugin.facedetect.model.v vVarB = com.tencent.mm.plugin.facedetect.model.v.b();
            vVarB.getClass();
            synchronized (com.tencent.mm.plugin.facedetect.model.v.f94503c) {
                List list = vVarB.f94504a;
                if (list != null) {
                    list.clear();
                }
            }
            SurfaceTexture surfaceTexture = this.f331897d.f331903d.f94562i;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            this.f331897d.f331900a.b();
            m mVar = this.f331897d;
            mVar.f331900a = null;
            mVar.f331903d.f94566p = false;
        }
    }
}
