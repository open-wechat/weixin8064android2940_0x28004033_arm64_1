package u71;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import c71.g1;
import c71.h1;
import c71.m1;
import c71.o1;
import c71.s1;

/* loaded from: classes14.dex */
public class g implements o1 {

    /* renamed from: d, reason: collision with root package name */
    public final e f370719d;

    public g(Context context) {
        this.f370719d = new e(context);
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        return this.f370719d.a(d16, z16);
    }

    @Override // c71.o1
    public void c() {
        this.f370719d.c();
    }

    @Override // c71.o1
    public boolean d(float f16) {
        this.f370719d.d(f16);
        return false;
    }

    @Override // c71.o1
    public void e() {
        this.f370719d.e();
    }

    @Override // c71.o1
    public boolean f(double d16) {
        return this.f370719d.f(d16);
    }

    @Override // c71.o1
    public void g() {
        this.f370719d.g();
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        return this.f370719d.getCacheTimeSec();
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        return this.f370719d.getCurrPosMs();
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        return this.f370719d.getCurrPosSec();
    }

    @Override // c71.o1
    public int getPlayerType() {
        return this.f370719d.getPlayerType();
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        return this.f370719d.getVideoDurationSec();
    }

    @Override // c71.o1
    public View getView() {
        return this.f370719d;
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.f370719d.i(z16, str, i16);
    }

    @Override // c71.o1
    public boolean isPlaying() {
        return this.f370719d.isPlaying();
    }

    @Override // c71.o1
    public boolean j() {
        return this.f370719d.j();
    }

    @Override // c71.o1
    public void l() {
        this.f370719d.l();
    }

    @Override // c71.o1
    public boolean pause() {
        return this.f370719d.pause();
    }

    @Override // c71.o1
    public boolean play() {
        return this.f370719d.play();
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        this.f370719d.setCover(bitmap);
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
        this.f370719d.setFullDirection(i16);
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f370719d.setIMMVideoViewCallback(h1Var);
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        this.f370719d.setIsShowBasicControls(z16);
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        this.f370719d.setMute(z16);
    }

    @Override // c71.o1
    public void setScaleType(m1 m1Var) {
        this.f370719d.setScaleType(m1Var);
    }

    @Override // c71.o1
    public void setVideoContext(s1 s1Var) {
        this.f370719d.setVideoContext(s1Var);
    }

    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        this.f370719d.setVideoFooterView(g1Var);
    }

    @Override // c71.o1
    public void setVideoSource(int i16) {
        this.f370719d.setVideoSource(i16);
    }

    @Override // c71.o1
    public void start() {
        this.f370719d.start();
    }

    @Override // c71.o1
    public void stop() {
        this.f370719d.stop();
    }
}
