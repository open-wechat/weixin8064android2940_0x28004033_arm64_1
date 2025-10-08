package o51;

import android.content.Context;
import android.os.Bundle;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class o1 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f316598a;

    public o1(Context context) {
        this.f316598a = new p1(context);
    }

    @Override // o51.k
    public k1 j() {
        return this.f316598a.j();
    }

    @Override // o51.k
    public k1 k() {
        return this.f316598a.k();
    }

    @Override // o51.k
    public k1 l(Bundle bundle) {
        return this.f316598a.l(bundle);
    }

    @Override // o51.k
    public void m(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        this.f316598a.m(iTXSnapshotListener);
    }

    @Override // o51.k
    public void n(TXLivePlayer.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        this.f316598a.n(iTXAudioVolumeEvaluationListener);
    }

    @Override // o51.k
    public k1 o(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        return this.f316598a.o(tXCloudVideoView, bundle);
    }

    @Override // o51.k
    public k1 q(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.w0 pauseType) {
        kotlin.jvm.internal.o.g(pauseType, "pauseType");
        return this.f316598a.q(lVar, pauseType);
    }

    @Override // o51.k
    public k1 r(String str, JSONObject jSONObject) {
        return this.f316598a.r(str, jSONObject);
    }

    @Override // o51.k
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        this.f316598a.setPlayListener(iTXLivePlayListener);
    }
}
