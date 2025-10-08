package hd1;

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

    /* renamed from: d */
    public final b f260618d;

    public c(Context context) {
        o.g(context, "context");
        this.f260618d = new b(context);
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        return this.f260618d.a(d16, z16);
    }

    @Override // c71.o1
    public void c() {
        this.f260618d.c();
    }

    @Override // c71.o1
    public boolean d(float f16) {
        this.f260618d.d(f16);
        return false;
    }

    @Override // c71.o1
    public void e() {
        this.f260618d.e();
    }

    @Override // c71.o1
    public boolean f(double d16) {
        return this.f260618d.f(d16);
    }

    @Override // c71.o1
    public void g() {
        this.f260618d.g();
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        return this.f260618d.getCacheTimeSec();
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        return this.f260618d.getCurrPosMs();
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        return this.f260618d.getCurrPosSec();
    }

    @Override // c71.o1
    public int getPlayerType() {
        return this.f260618d.getPlayerType();
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        return this.f260618d.getVideoDurationSec();
    }

    @Override // c71.o1
    public View getView() {
        return this.f260618d.getView();
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.f260618d.i(z16, str, i16);
    }

    @Override // c71.o1
    public boolean isPlaying() {
        return this.f260618d.isPlaying();
    }

    @Override // c71.o1
    public boolean j() {
        return this.f260618d.j();
    }

    @Override // c71.o1
    public void l() {
        this.f260618d.l();
    }

    @Override // c71.o1
    public boolean pause() {
        return this.f260618d.pause();
    }

    @Override // c71.o1
    public boolean play() {
        return this.f260618d.play();
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        this.f260618d.setCover(bitmap);
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
        this.f260618d.setFullDirection(i16);
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f260618d.setIMMVideoViewCallback(h1Var);
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        this.f260618d.setIsShowBasicControls(z16);
    }

    @Override // c71.o1
    public void setMinBufferDuration(long j16) {
        this.f260618d.setMinBufferDuration(j16);
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        this.f260618d.setMute(z16);
    }

    @Override // c71.o1
    public void setScaleType(m1 m1Var) {
        this.f260618d.setScaleType(m1Var);
    }

    @Override // c71.o1
    public void setVideoContext(s1 p06) {
        o.g(p06, "p0");
        this.f260618d.setVideoContext(p06);
    }

    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        this.f260618d.setVideoFooterView(g1Var);
    }

    @Override // c71.o1
    public void setVideoSource(int i16) {
        this.f260618d.setVideoSource(i16);
    }

    @Override // c71.o1
    public void start() {
        this.f260618d.start();
    }

    @Override // c71.o1
    public void stop() {
        this.f260618d.stop();
    }
}
