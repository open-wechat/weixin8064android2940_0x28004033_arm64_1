package o51;

import android.content.Context;
import android.os.Bundle;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q1 implements l {

    /* renamed from: a */
    public final /* synthetic */ l f316614a;

    public q1(Context context) {
        this.f316614a = new r1(context);
    }

    @Override // o51.l
    public void d(TXLivePusher.ITXSnapshotListener iTXSnapshotListener) {
        this.f316614a.d(iTXSnapshotListener);
    }

    @Override // o51.l
    public k1 e(boolean z16) {
        return this.f316614a.e(z16);
    }

    @Override // o51.l
    public k1 f(Bundle bundle) {
        return this.f316614a.f(bundle);
    }

    @Override // o51.l
    public k1 g(String str, JSONObject jSONObject) {
        return this.f316614a.g(str, jSONObject);
    }

    @Override // o51.l
    public void i(TXLivePusher.OnBGMNotify onBGMNotify) {
        this.f316614a.i(onBGMNotify);
    }

    @Override // o51.l
    public k1 j() {
        return this.f316614a.j();
    }

    @Override // o51.l
    public k1 k() {
        return this.f316614a.k();
    }

    @Override // o51.l
    public void l(TXLivePusher.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        this.f316614a.l(iTXAudioVolumeEvaluationListener);
    }

    @Override // o51.l
    public void m(int i16) {
        this.f316614a.m(i16);
    }

    @Override // o51.l
    public k1 n(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        return this.f316614a.n(tXCloudVideoView, bundle);
    }

    @Override // o51.l
    public void setPushListener(ITXLivePushListener iTXLivePushListener) {
        this.f316614a.setPushListener(iTXLivePushListener);
    }
}
