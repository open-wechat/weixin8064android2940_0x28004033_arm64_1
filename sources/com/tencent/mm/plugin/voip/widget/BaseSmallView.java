package com.tencent.mm.plugin.voip.widget;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.plugin.voip.video.camera.prev.CaptureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import rd5.t0;

/* loaded from: classes13.dex */
public abstract class BaseSmallView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public WindowManager f167046d;

    /* renamed from: e, reason: collision with root package name */
    public int f167047e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f167048f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f167049g;

    public BaseSmallView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new PointF();
        new Point();
        new Point();
        new Point();
        this.f167047e = -1;
        this.f167049g = new b(this);
        this.f167046d = (WindowManager) context.getSystemService("window");
        new q3();
        new Point(this.f167046d.getDefaultDisplay().getWidth(), this.f167046d.getDefaultDisplay().getHeight());
    }

    public void c(boolean z16) {
        ((t0) t0.f344539d).A("resumeIcon");
        ((t0) t0.f344539d).k(this.f167049g, 2000L, "resumeIcon");
    }

    public boolean d() {
        ((t0) t0.f344539d).A("resumeIcon");
        return true;
    }

    public void e(int i16) {
    }

    public void f() {
    }

    public void g() {
        ((t0) t0.f344539d).A("resumeIcon");
        ((t0) t0.f344539d).k(this.f167049g, 2000L, "resumeIcon");
    }

    @Deprecated
    public OpenGlRender getBeautyData() {
        return null;
    }

    @Deprecated
    public OpenGlRender getSpatioTemporalFilterData() {
        return null;
    }

    public void h(int i16, int i17) {
    }

    public void i(boolean z16) {
    }

    public void j() {
        this.f167046d = null;
    }

    public void k(String str) {
    }

    public void l(String str) {
    }

    @Override // android.view.View
    public void onAnimationEnd() {
    }

    @Deprecated
    public void setCaptureView(CaptureView captureView) {
    }

    public void setConnectSec(long j16) {
    }

    @Deprecated
    public void setHWDecMode(int i16) {
    }

    @Deprecated
    public void setSpatiotemporalDenosing(int i16) {
    }

    public void setStatus(int i16) {
    }

    public void setVoicePlayDevice(int i16) {
        ((t0) t0.f344539d).A("resumeIcon");
        ((t0) t0.f344539d).k(this.f167049g, 2000L, "resumeIcon");
    }

    @Deprecated
    public void setVoipBeauty(int i16) {
    }

    public void setVoipUIListener(com.tencent.mm.plugin.voip.ui.g gVar) {
        m2.j("MicroMsg.Voip.BaseSmallView", "hwViewSmall setVoipUIListener, before initHWView", null);
        this.f167048f = new WeakReference(gVar);
    }
}
