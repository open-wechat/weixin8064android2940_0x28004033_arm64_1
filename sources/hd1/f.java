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
public final class f implements o1 {

    /* renamed from: d */
    public final /* synthetic */ e f260619d;

    public f(Context context) {
        o.g(context, "context");
        this.f260619d = new e(context);
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        return this.f260619d.a(d16, z16);
    }

    @Override // c71.o1
    public void c() {
        this.f260619d.c();
    }

    @Override // c71.o1
    public boolean d(float f16) {
        this.f260619d.d(f16);
        return false;
    }

    @Override // c71.o1
    public void e() {
        this.f260619d.e();
    }

    @Override // c71.o1
    public boolean f(double d16) {
        return this.f260619d.f(d16);
    }

    @Override // c71.o1
    public void g() {
        this.f260619d.g();
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        return this.f260619d.getCacheTimeSec();
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        return this.f260619d.getCurrPosMs();
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        return this.f260619d.getCurrPosSec();
    }

    @Override // c71.o1
    public int getPlayerType() {
        return this.f260619d.getPlayerType();
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        return this.f260619d.getVideoDurationSec();
    }

    @Override // c71.o1
    public View getView() {
        return this.f260619d.getView();
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.f260619d.i(z16, str, i16);
    }

    @Override // c71.o1
    public boolean isPlaying() {
        return this.f260619d.isPlaying();
    }

    @Override // c71.o1
    public boolean j() {
        return this.f260619d.j();
    }

    @Override // c71.o1
    public void l() {
        this.f260619d.l();
    }

    @Override // c71.o1
    public boolean pause() {
        return this.f260619d.pause();
    }

    @Override // c71.o1
    public boolean play() {
        return this.f260619d.play();
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        this.f260619d.setCover(bitmap);
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
        this.f260619d.setFullDirection(i16);
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f260619d.setIMMVideoViewCallback(h1Var);
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        this.f260619d.setIsShowBasicControls(z16);
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        this.f260619d.setMute(z16);
    }

    @Override // c71.o1
    public void setScaleType(m1 m1Var) {
        this.f260619d.setScaleType(m1Var);
    }

    @Override // c71.o1
    public void setVideoContext(s1 p06) {
        o.g(p06, "p0");
        this.f260619d.setVideoContext(p06);
    }

    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        this.f260619d.setVideoFooterView(g1Var);
    }

    @Override // c71.o1
    public void setVideoSource(int i16) {
        this.f260619d.setVideoSource(i16);
    }

    @Override // c71.o1
    public void start() {
        this.f260619d.start();
    }

    @Override // c71.o1
    public void stop() {
        this.f260619d.stop();
    }
}
