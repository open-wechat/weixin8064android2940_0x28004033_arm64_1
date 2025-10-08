package o51;

import android.content.Context;
import android.os.Bundle;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.jsplugin.pusher.V2TXLivePusherJSAdapter;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class r1 implements l {

    /* renamed from: a, reason: collision with root package name */
    public final V2TXLivePusherJSAdapter f316618a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f316619b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f316620c = false;

    public r1(Context context) {
        this.f316618a = new V2TXLivePusherJSAdapter(context);
    }

    @Override // o51.l
    public void c(V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame) {
        this.f316618a.sendCustomVideoFrame(v2TXLiveVideoFrame);
    }

    @Override // o51.l
    public void d(TXLivePusher.ITXSnapshotListener iTXSnapshotListener) {
        this.f316618a.setSnapshotListener(iTXSnapshotListener);
    }

    @Override // o51.l
    public k1 e(boolean z16) {
        boolean zIsPushing = this.f316618a.isPushing();
        this.f316619b = zIsPushing;
        if (!zIsPushing) {
            return new k1();
        }
        this.f316620c = z16;
        return z16 ? g("stop", null) : g("pause", null);
    }

    @Override // o51.l
    public k1 f(Bundle bundle) {
        return new k1(this.f316618a.updateLivePusher(bundle));
    }

    @Override // o51.l
    public k1 g(String str, JSONObject jSONObject) {
        return new k1(this.f316618a.operateLivePusher(str, jSONObject));
    }

    @Override // o51.l
    public void i(TXLivePusher.OnBGMNotify onBGMNotify) {
        this.f316618a.setBGMNotifyListener(onBGMNotify);
    }

    @Override // o51.l
    public k1 j() {
        return this.f316619b ? this.f316620c ? g("start", null) : g("resume", null) : new k1();
    }

    @Override // o51.l
    public k1 k() {
        return new k1(this.f316618a.unInitLivePusher());
    }

    @Override // o51.l
    public void l(TXLivePusher.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        this.f316618a.setAudioVolumeListener(iTXAudioVolumeEvaluationListener);
    }

    @Override // o51.l
    public void m(int i16) {
        this.f316618a.notifyOrientationChanged(i16);
    }

    @Override // o51.l
    public k1 n(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        return new k1(this.f316618a.initLivePusher(tXCloudVideoView, bundle));
    }

    @Override // o51.l
    public void o(boolean z16) {
        this.f316618a.enableCustomVideoCapture(z16);
    }

    @Override // o51.l
    public void setPushListener(ITXLivePushListener iTXLivePushListener) {
        this.f316618a.setPushListener(iTXLivePushListener);
    }
}
