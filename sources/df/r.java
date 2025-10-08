package df;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import o51.k1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f210894a;

    public r(Context context) {
        this.f210894a = new s(context);
    }

    @Override // df.a
    public void a() {
        this.f210894a.a();
    }

    @Override // df.a
    public void b() {
        this.f210894a.b();
    }

    @Override // df.a
    public k1 c() {
        return this.f210894a.c();
    }

    @Override // df.a
    public k1 d(Bundle bundle) {
        return this.f210894a.d(bundle);
    }

    @Override // o51.k
    public boolean i() {
        return this.f210894a.i();
    }

    @Override // df.a
    public boolean isMuted() {
        return this.f210894a.isMuted();
    }

    @Override // df.a
    public boolean isPlaying() {
        return this.f210894a.isPlaying();
    }

    @Override // o51.k
    public k1 j() {
        return this.f210894a.j();
    }

    @Override // o51.k
    public k1 k() {
        return this.f210894a.k();
    }

    @Override // o51.k
    public k1 l(Bundle bundle) {
        return this.f210894a.l(bundle);
    }

    @Override // o51.k
    public void m(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        this.f210894a.m(iTXSnapshotListener);
    }

    @Override // o51.k
    public void n(TXLivePlayer.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        this.f210894a.n(iTXAudioVolumeEvaluationListener);
    }

    @Override // o51.k
    public k1 o(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        return this.f210894a.o(tXCloudVideoView, bundle);
    }

    @Override // o51.k
    public void p(boolean z16, TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        this.f210894a.p(z16, iTXSnapshotListener);
    }

    @Override // o51.k
    public k1 q(com.tencent.mm.plugin.appbrand.jsapi.l lVar, w0 pauseType) {
        kotlin.jvm.internal.o.g(pauseType, "pauseType");
        return this.f210894a.q(lVar, pauseType);
    }

    @Override // o51.k
    public k1 r(String str, JSONObject jSONObject) {
        return this.f210894a.r(str, jSONObject);
    }

    @Override // o51.k
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        this.f210894a.setPlayListener(iTXLivePlayListener);
    }

    @Override // df.a
    public k1 setSurface(Surface surface) {
        return this.f210894a.setSurface(surface);
    }

    @Override // df.a
    public k1 setSurfaceSize(int i16, int i17) {
        return this.f210894a.setSurfaceSize(i16, i17);
    }
}
