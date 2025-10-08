package ai0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import yh0.o;

/* loaded from: classes13.dex */
public class c extends a {

    /* renamed from: k, reason: collision with root package name */
    public final Surface f3631k;

    public c(o oVar, SurfaceTexture surfaceTexture, int i16, int i17) {
        super(oVar);
        this.f3631k = new Surface(surfaceTexture);
        l(i16, i17);
    }

    @Override // ai0.b
    public Surface getSurface() {
        return this.f3631k;
    }

    @Override // ai0.b
    public void reset() {
    }

    @Override // ai0.b
    public void startPlay() {
    }

    @Override // ai0.b
    public void stopPlay(boolean z16) {
    }

    public c(o oVar, Surface surface, int i16, int i17) {
        super(oVar);
        this.f3631k = surface;
        l(i16, i17);
    }
}
