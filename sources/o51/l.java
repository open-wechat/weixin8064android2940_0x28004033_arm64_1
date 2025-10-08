package o51;

import android.os.Bundle;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface l {
    void c(V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame);

    void d(TXLivePusher.ITXSnapshotListener iTXSnapshotListener);

    k1 e(boolean z16);

    k1 f(Bundle bundle);

    k1 g(String str, JSONObject jSONObject);

    void i(TXLivePusher.OnBGMNotify onBGMNotify);

    k1 j();

    k1 k();

    void l(TXLivePusher.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener);

    void m(int i16);

    k1 n(TXCloudVideoView tXCloudVideoView, Bundle bundle);

    void o(boolean z16);

    void setPushListener(ITXLivePushListener iTXLivePushListener);
}
