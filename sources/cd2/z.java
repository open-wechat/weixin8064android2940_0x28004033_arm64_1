package cd2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class z implements o65.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f23036d;

    public z(d0 d0Var) {
        this.f23036d = d0Var;
    }

    @Override // o65.e
    public void a(SurfaceTexture surfaceTexture) {
        m2.j("LivePullDownView", "liveEffectView onSurfaceDestroy", null);
        d0 d0Var = this.f23036d;
        d0Var.f22974i = null;
        TXLivePlayer tXLivePlayer = d0Var.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setSurface(null);
        }
    }

    @Override // o65.e
    public void b(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("LivePullDownView", "liveEffectView onSurfaceAvailable width:" + i16 + " height:" + i17, null);
        d0 d0Var = this.f23036d;
        d0Var.f22974i = surfaceTexture;
        TXLivePlayer tXLivePlayer = d0Var.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setSurface(new Surface(d0Var.f22974i));
        }
    }

    @Override // o65.e
    public void c(SurfaceTexture surfaceTexture) {
        m2.j("LivePullDownView", "liveEffectView onSurfaceUpdate", null);
    }
}
