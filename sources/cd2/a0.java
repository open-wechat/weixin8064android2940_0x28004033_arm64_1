package cd2;

import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class a0 extends xh0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f22964d;

    public a0(d0 d0Var) {
        this.f22964d = d0Var;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        if (i16 == 2009) {
            int i17 = bundle != null ? bundle.getInt("EVT_PARAM1") : 0;
            int i18 = bundle != null ? bundle.getInt("EVT_PARAM2") : 0;
            d0 d0Var = this.f22964d;
            TXLivePlayer tXLivePlayer = d0Var.f22973h;
            if (tXLivePlayer != null) {
                tXLivePlayer.setSurfaceSize(i17, i18);
            }
            SurfaceTexture surfaceTexture = d0Var.f22974i;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(i17, i18);
            }
            d0Var.f22975m.a(i17, i18, 0);
            m2.j("AbsTXLivePlayListener", "PLAY_EVT_CHANGE_RESOLUTION width:" + i17 + " height:" + i18, null);
        }
    }
}
