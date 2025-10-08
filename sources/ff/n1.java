package ff;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class n1 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f228572a;

    public n1(Context context) {
        this.f228572a = new o1(context);
    }

    @Override // ff.o
    public void a() {
        this.f228572a.a();
    }

    @Override // ff.o
    public void b() {
        this.f228572a.b();
    }

    @Override // o51.l
    public void c(V2TXLiveDef.V2TXLiveVideoFrame videoFrame) {
        kotlin.jvm.internal.o.g(videoFrame, "videoFrame");
        this.f228572a.c(videoFrame);
    }

    @Override // o51.l
    public void d(TXLivePusher.ITXSnapshotListener iTXSnapshotListener) {
        this.f228572a.d(iTXSnapshotListener);
    }

    @Override // o51.l
    public o51.k1 e(boolean z16) {
        return this.f228572a.e(z16);
    }

    @Override // o51.l
    public o51.k1 f(Bundle bundle) {
        return this.f228572a.f(bundle);
    }

    @Override // o51.l
    public o51.k1 g(String str, JSONObject jSONObject) {
        return this.f228572a.g(str, jSONObject);
    }

    @Override // ff.o
    public int getMaxZoom() {
        return this.f228572a.getMaxZoom();
    }

    @Override // ff.o
    public o51.k1 h(Bundle bundle) {
        return this.f228572a.h(bundle);
    }

    @Override // o51.l
    public void i(TXLivePusher.OnBGMNotify onBGMNotify) {
        this.f228572a.i(onBGMNotify);
    }

    @Override // ff.o
    public boolean isPushing() {
        return this.f228572a.isPushing();
    }

    @Override // o51.l
    public o51.k1 j() {
        return this.f228572a.j();
    }

    @Override // o51.l
    public o51.k1 k() {
        return this.f228572a.k();
    }

    @Override // o51.l
    public void l(TXLivePusher.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        this.f228572a.l(iTXAudioVolumeEvaluationListener);
    }

    @Override // o51.l
    public void m(int i16) {
        this.f228572a.m(i16);
    }

    @Override // o51.l
    public o51.k1 n(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        return this.f228572a.n(tXCloudVideoView, bundle);
    }

    @Override // o51.l
    public void o(boolean z16) {
        this.f228572a.o(z16);
    }

    @Override // ff.o
    public o51.k1 setFocusPosition(float f16, float f17) {
        return this.f228572a.setFocusPosition(f16, f17);
    }

    @Override // o51.l
    public void setPushListener(ITXLivePushListener iTXLivePushListener) {
        this.f228572a.setPushListener(iTXLivePushListener);
    }

    @Override // ff.o
    public o51.k1 setSurface(Surface surface) {
        return this.f228572a.setSurface(surface);
    }

    @Override // ff.o
    public o51.k1 setSurfaceSize(int i16, int i17) {
        return this.f228572a.setSurfaceSize(i16, i17);
    }

    @Override // ff.o
    public o51.k1 setZoom(int i16) {
        return this.f228572a.setZoom(i16);
    }
}
