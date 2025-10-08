package v71;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import c71.g1;
import c71.h1;
import c71.m1;
import c71.o1;
import c71.s1;

/* loaded from: classes14.dex */
public class c implements o1 {

    /* renamed from: d */
    public final b f379584d;

    public c(Context context) {
        this.f379584d = new b(context);
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        return this.f379584d.a(d16, z16);
    }

    @Override // c71.o1
    public void c() {
        this.f379584d.c();
    }

    @Override // c71.o1
    public boolean d(float f16) {
        this.f379584d.d(f16);
        return false;
    }

    @Override // c71.o1
    public void e() {
        this.f379584d.e();
    }

    @Override // c71.o1
    public boolean f(double d16) {
        return this.f379584d.f(d16);
    }

    @Override // c71.o1
    public void g() {
        this.f379584d.g();
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        return this.f379584d.getCacheTimeSec();
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        return this.f379584d.getCurrPosMs();
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        return this.f379584d.getCurrPosSec();
    }

    @Override // c71.o1
    public int getPlayerType() {
        return this.f379584d.getPlayerType();
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        return this.f379584d.getVideoDurationSec();
    }

    @Override // c71.o1
    public View getView() {
        return this.f379584d;
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.f379584d.i(z16, str, i16);
    }

    @Override // c71.o1
    public boolean isPlaying() {
        return this.f379584d.isPlaying();
    }

    @Override // c71.o1
    public boolean j() {
        return this.f379584d.j();
    }

    @Override // c71.o1
    public void l() {
        this.f379584d.l();
    }

    @Override // c71.o1
    public boolean pause() {
        return this.f379584d.pause();
    }

    @Override // c71.o1
    public boolean play() {
        return this.f379584d.play();
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        this.f379584d.setCover(bitmap);
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
        this.f379584d.setFullDirection(i16);
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f379584d.setIMMVideoViewCallback(h1Var);
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        this.f379584d.setIsShowBasicControls(z16);
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        this.f379584d.setMute(z16);
    }

    @Override // c71.o1
    public void setScaleType(m1 m1Var) {
        this.f379584d.setScaleType(m1Var);
    }

    @Override // c71.o1
    public void setVideoContext(s1 s1Var) {
        this.f379584d.setVideoContext(s1Var);
    }

    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        this.f379584d.setVideoFooterView(g1Var);
    }

    @Override // c71.o1
    public void setVideoSource(int i16) {
        this.f379584d.setVideoSource(i16);
    }

    @Override // c71.o1
    public void start() {
        this.f379584d.start();
    }

    @Override // c71.o1
    public void stop() {
        this.f379584d.stop();
    }
}
