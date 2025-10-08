package com.tencent.mm.plugin.appbrand.jsapi.video.videoview;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import c71.m1;
import c71.s1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import m71.e;
import t71.e0;

/* loaded from: classes14.dex */
public abstract class BaseVideoView extends AbstractVideoView {
    public boolean D;
    public String E;
    public int F;
    public int G;
    public final Rect H;
    public boolean I;

    public BaseVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = 0;
        this.H = new Rect();
        this.I = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public boolean a(double d16, boolean z16) {
        if (!j()) {
            return super.a(d16, z16);
        }
        m("MicroMsg.Video.BaseVideoView", "it is live, don't seek ", new Object[0]);
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView
    public e0 b(Context context) {
        return t(context);
    }

    @Override // c71.o1
    public boolean d(float f16) {
        k("MicroMsg.Video.BaseVideoView", "set play rate [%f]", Float.valueOf(f16));
        e0 e0Var = this.f78771o;
        if (!(e0Var instanceof AbstractVideoTextureView)) {
            return false;
        }
        AbstractVideoTextureView abstractVideoTextureView = (AbstractVideoTextureView) e0Var;
        if (f16 <= 0.0f) {
            abstractVideoTextureView.getClass();
            return false;
        }
        abstractVideoTextureView.P = f16;
        e eVar = abstractVideoTextureView.f78746g;
        if (eVar == null) {
            return false;
        }
        eVar.e(f16);
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public void e() {
        super.e();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public void g() {
        Surface surface;
        boolean z16 = this.f78764e;
        super.g();
        e0 e0Var = this.f78771o;
        if (e0Var == null || !(e0Var instanceof AbstractVideoTextureView)) {
            return;
        }
        if (this.f78772p) {
            play();
            return;
        }
        boolean localVisibleRect = getLocalVisibleRect(this.H);
        k("MicroMsg.Video.BaseVideoView", "onUIResume, oldIsUIAvailable: %b, isShown: %b", Boolean.valueOf(z16), Boolean.valueOf(localVisibleRect));
        if (z16 || !localVisibleRect) {
            return;
        }
        AbstractVideoTextureView abstractVideoTextureView = (AbstractVideoTextureView) this.f78771o;
        if (abstractVideoTextureView.f78746g == null || !abstractVideoTextureView.f78747h || (surface = abstractVideoTextureView.f78745f) == null || !surface.isValid()) {
            return;
        }
        abstractVideoTextureView.e("flush surface start time[%d] ", Integer.valueOf(abstractVideoTextureView.getCurrentPosition()));
        abstractVideoTextureView.f78742J = true;
        abstractVideoTextureView.f78746g.c(0.0f, 0.0f);
        abstractVideoTextureView.f78746g.start();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public int getCacheTimeSec() {
        try {
            if (this.f78771o instanceof AbstractVideoTextureView) {
                return (int) (super.getVideoDurationSec() * ((((AbstractVideoTextureView) r1).getDownloadPercent() * 1.0f) / 100.0f));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Video.BaseVideoView", e16, this.f78780x + " get cache time sec error", new Object[0]);
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public int getVideoDurationSec() {
        int i16 = this.F;
        return i16 <= 0 ? super.getVideoDurationSec() : i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView
    public int getVideoSource() {
        return this.G;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView
    public void h() {
        super.h();
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.D = z16;
        this.E = str;
        this.F = i16;
    }

    @Override // c71.o1
    public boolean j() {
        e0 e0Var = this.f78771o;
        boolean z16 = (e0Var == null || x8.K0(e0Var.getVideoPath()) || !this.f78779w) ? false : true;
        e0 e0Var2 = this.f78771o;
        int duration = e0Var2 != null ? e0Var2.getDuration() : 0;
        if (this.D) {
            return true;
        }
        return z16 && duration <= 0;
    }

    @Override // c71.o1
    public void l() {
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            k("MicroMsg.Video.BaseVideoView", "preloadVideo url:%s, path:%s", this.E, e0Var.getVideoPath());
            if (x8.K0(this.f78771o.getVideoPath())) {
                this.f78771o.setVideoPath(this.E);
                this.f78776t = false;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, t71.z
    public void onCompletion() {
        if (j()) {
            k("MicroMsg.Video.BaseVideoView", "it is live video, do not completion", new Object[0]);
            stop();
            start();
        } else {
            super.onCompletion();
            if (this.I) {
                a(0.0d, true);
            }
        }
    }

    public void setLoop(boolean z16) {
        this.I = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public void setScaleType(m1 m1Var) {
        e0 e0Var = this.f78771o;
        if (e0Var instanceof AbstractVideoTextureView) {
            ((AbstractVideoTextureView) e0Var).setScaleType(m1Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public void setVideoContext(s1 s1Var) {
        super.setVideoContext(s1Var);
        e0 e0Var = this.f78771o;
        if (e0Var instanceof AbstractVideoTextureView) {
            ((AbstractVideoTextureView) e0Var).setVideoContext(s1Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView, c71.o1
    public void setVideoSource(int i16) {
        this.G = i16;
    }

    @Override // c71.o1
    public void start() {
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            String videoPath = e0Var.getVideoPath();
            boolean z16 = x8.f182599a;
            k("MicroMsg.Video.BaseVideoView", "start path [%s] [%s]", videoPath, new c4());
            if (!x8.K0(this.f78771o.getVideoPath())) {
                this.f78776t = true;
                play();
            } else {
                this.f78771o.setVideoPath(this.E);
                this.f78776t = true;
                o();
            }
        }
    }

    public abstract e0 t(Context context);

    public void u(int i16, int i17) {
        k("MicroMsg.Video.BaseVideoView", "onInfo [%d %d]", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 701) {
            o();
        } else if (i16 == 702) {
            super.h();
        }
    }

    public BaseVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = 0;
        this.H = new Rect();
        this.I = false;
    }

    public BaseVideoView(Context context) {
        super(context, null);
        this.G = 0;
        this.H = new Rect();
        this.I = false;
    }
}
