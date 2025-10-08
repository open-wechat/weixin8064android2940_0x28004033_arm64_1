package cd2;

import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class n extends xh0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f23000d;

    public n(r rVar) {
        this.f23000d = rVar;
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
            r rVar = this.f23000d;
            TXLivePlayer tXLivePlayer = rVar.f23012i;
            if (tXLivePlayer != null) {
                tXLivePlayer.setSurfaceSize(i17, i18);
            }
            SurfaceTexture surfaceTexture = rVar.f23013m;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(i17, i18);
            }
            rVar.f23016p.a(i17, i18, 0);
            m2.j("AbsTXLivePlayListener", "PLAY_EVT_CHANGE_RESOLUTION width:" + i17 + " height:" + i18, null);
        }
    }
}
