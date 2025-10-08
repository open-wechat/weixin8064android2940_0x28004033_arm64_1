package u71;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import c71.g1;
import c71.h1;
import c71.m1;
import c71.o1;
import c71.s1;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class c implements o1 {

    /* renamed from: d, reason: collision with root package name */
    public final o1 f370717d;

    public c(Context context) {
        this.f370717d = new b(context);
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        return this.f370717d.a(d16, z16);
    }

    @Override // c71.o1
    public void c() {
        this.f370717d.c();
    }

    @Override // c71.o1
    public boolean d(float f16) {
        return this.f370717d.d(f16);
    }

    @Override // c71.o1
    public void e() {
        this.f370717d.e();
    }

    @Override // c71.o1
    public boolean f(double d16) {
        return this.f370717d.f(d16);
    }

    @Override // c71.o1
    public void g() {
        this.f370717d.g();
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        return this.f370717d.getCacheTimeSec();
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        return this.f370717d.getCurrPosMs();
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        return this.f370717d.getCurrPosSec();
    }

    @Override // c71.o1
    public int getPlayerType() {
        return this.f370717d.getPlayerType();
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        return this.f370717d.getVideoDurationSec();
    }

    @Override // c71.o1
    public View getView() {
        return this.f370717d.getView();
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.f370717d.i(z16, str, i16);
    }

    @Override // c71.o1
    public boolean isPlaying() {
        return this.f370717d.isPlaying();
    }

    @Override // c71.o1
    public boolean j() {
        return this.f370717d.j();
    }

    @Override // c71.o1
    public void l() {
        this.f370717d.l();
    }

    @Override // c71.o1
    public boolean pause() {
        return this.f370717d.pause();
    }

    @Override // c71.o1
    public boolean play() {
        return this.f370717d.play();
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        this.f370717d.setCover(bitmap);
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
        this.f370717d.setFullDirection(i16);
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f370717d.setIMMVideoViewCallback(h1Var);
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        this.f370717d.setIsShowBasicControls(z16);
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        this.f370717d.setMute(z16);
    }

    @Override // c71.o1
    public void setScaleType(m1 m1Var) {
        this.f370717d.setScaleType(m1Var);
    }

    @Override // c71.o1
    public void setVideoContext(s1 videoContext) {
        o.g(videoContext, "videoContext");
        this.f370717d.setVideoContext(videoContext);
    }

    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        this.f370717d.setVideoFooterView(g1Var);
    }

    @Override // c71.o1
    public void setVideoSource(int i16) {
        this.f370717d.setVideoSource(i16);
    }

    @Override // c71.o1
    public void start() {
        this.f370717d.start();
    }

    @Override // c71.o1
    public void stop() {
        this.f370717d.stop();
    }
}
