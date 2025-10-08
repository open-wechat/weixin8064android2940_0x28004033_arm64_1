package o51;

import android.os.Bundle;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface k {
    boolean i();

    k1 j();

    k1 k();

    k1 l(Bundle bundle);

    void m(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener);

    void n(TXLivePlayer.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener);

    k1 o(TXCloudVideoView tXCloudVideoView, Bundle bundle);

    void p(boolean z16, TXLivePlayer.ITXSnapshotListener iTXSnapshotListener);

    k1 q(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.w0 w0Var);

    k1 r(String str, JSONObject jSONObject);

    void setPlayListener(ITXLivePlayListener iTXLivePlayListener);
}
