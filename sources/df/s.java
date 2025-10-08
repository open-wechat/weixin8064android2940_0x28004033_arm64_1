package df;

import android.os.Bundle;
import android.util.Log;
import android.view.Surface;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.tav.core.AssetExtension;
import o51.k1;
import o51.p1;

/* loaded from: classes14.dex */
public class s extends p1 implements a {
    @Override // df.a
    public void a() {
        ITXLivePlayListener iTXLivePlayListener = this.f316604b;
        if (iTXLivePlayListener != null) {
            iTXLivePlayListener.onPlayEvent(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE, new Bundle());
        }
    }

    @Override // df.a
    public void b() {
        ITXLivePlayListener iTXLivePlayListener = this.f316604b;
        if (iTXLivePlayListener != null) {
            iTXLivePlayListener.onPlayEvent(6000, new Bundle());
        }
    }

    @Override // df.a
    public k1 c() {
        return this.f316603a.isPlaying() ? r("stop", null) : new k1();
    }

    @Override // df.a
    public k1 d(Bundle bundle) {
        f(bundle);
        return new k1(this.f316603a.initLivePlayer(bundle));
    }

    public final void f(Bundle bundle) {
        if (bundle == null || bundle.containsKey(V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY)) {
            return;
        }
        m2.j("TXLivePlayerJSAdapterV2SameLayerSupport", "canStartPlayWorkaround, put true", null);
        bundle.putBoolean(V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY, true);
    }

    @Override // df.a
    public boolean isMuted() {
        return this.f316603a.isMuted();
    }

    @Override // df.a
    public boolean isPlaying() {
        return this.f316603a.isPlaying();
    }

    @Override // o51.p1, o51.k
    public k1 j() {
        return r(AssetExtension.SCENE_PLAY, null);
    }

    @Override // o51.p1, o51.k
    public k1 l(Bundle bundle) {
        f(bundle);
        return super.l(bundle);
    }

    @Override // o51.p1, o51.k
    public k1 o(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        f(bundle);
        return super.o(tXCloudVideoView, bundle);
    }

    @Override // df.a
    public k1 setSurface(Surface surface) {
        m2.j("TXLivePlayerJSAdapterV2SameLayerSupport", "setSurface: " + surface + ", stack: " + Log.getStackTraceString(new Throwable()), null);
        return new k1(this.f316603a.setSurface(surface));
    }

    @Override // df.a
    public k1 setSurfaceSize(int i16, int i17) {
        return new k1(this.f316603a.setSurfaceSize(i16, i17));
    }
}
