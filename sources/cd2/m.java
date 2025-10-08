package cd2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class m implements o65.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f22999d;

    public m(r rVar) {
        this.f22999d = rVar;
    }

    @Override // o65.e
    public void a(SurfaceTexture surfaceTexture) {
        m2.j("LivePullDownView", "liveEffectView onSurfaceDestroy", null);
        r rVar = this.f22999d;
        rVar.f23013m = null;
        TXLivePlayer tXLivePlayer = rVar.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.setSurface(null);
        }
    }

    @Override // o65.e
    public void b(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("LivePullDownView", "liveEffectView onSurfaceAvailable width:" + i16 + " height:" + i17, null);
        r rVar = this.f22999d;
        rVar.f23013m = surfaceTexture;
        TXLivePlayer tXLivePlayer = rVar.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.setSurface(new Surface(rVar.f23013m));
        }
    }

    @Override // o65.e
    public void c(SurfaceTexture surfaceTexture) {
        m2.j("LivePullDownView", "liveEffectView onSurfaceUpdate", null);
    }
}
