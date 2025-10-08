package com.tencent.mm.plugin.sns.ad.widget.alphavideo;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.tencent.live2.impl.V2TXLiveDefInner;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPOptionalParam;
import f4.a;
import java.util.Objects;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kv3.b;
import kv3.e;
import kv3.f;
import kv3.g;
import kv3.h;
import kv3.i;
import kv3.j;
import kv3.l;
import kv3.m;
import kv3.n;
import kv3.p;
import kv3.r;
import kv3.t;
import kv3.u;
import kv3.v;
import kv3.w;
import kv3.x;
import kv3.z;
import rd5.t0;
import y64.c;
import y64.f0;

/* loaded from: classes4.dex */
public class AdAlphaPlayerView extends FrameLayout implements z {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f153693u = 0;

    /* renamed from: d, reason: collision with root package name */
    public v f153694d;

    /* renamed from: e, reason: collision with root package name */
    public c f153695e;

    /* renamed from: f, reason: collision with root package name */
    public TextureView f153696f;

    /* renamed from: g, reason: collision with root package name */
    public u f153697g;

    /* renamed from: h, reason: collision with root package name */
    public String f153698h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f153699i;

    /* renamed from: m, reason: collision with root package name */
    public int f153700m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f153701n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f153702o;

    /* renamed from: p, reason: collision with root package name */
    public a f153703p;

    /* renamed from: q, reason: collision with root package name */
    public String f153704q;

    /* renamed from: r, reason: collision with root package name */
    public ITPPlayerListener.IOnInfoListener f153705r;

    /* renamed from: s, reason: collision with root package name */
    public t f153706s;

    /* renamed from: t, reason: collision with root package name */
    public final e4 f153707t;

    public AdAlphaPlayerView(Context context) {
        super(context);
        this.f153701n = false;
        this.f153702o = false;
        this.f153704q = "";
        this.f153707t = new e4(new i(this), true);
    }

    public static /* synthetic */ u a(AdAlphaPlayerView adAlphaPlayerView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        u uVar = adAlphaPlayerView.f153697g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        return uVar;
    }

    private c getPlayer() {
        SnsMethodCalculate.markStartTimeMs("getPlayer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        c cVar = this.f153695e;
        if (cVar == null) {
            this.f153695e = b();
        } else {
            try {
                ((f0) cVar).reset();
            } catch (Throwable th6) {
                m2.e("AdAlphaPlayerView", "getPlayer() called " + th6, th6);
                this.f153695e = b();
            }
        }
        try {
            setDataSource(this.f153695e);
        } catch (Throwable th7) {
            w.c("AdAlphaPlayerView", "init player failed", th7);
            x.a().b(new p(this));
        }
        c cVar2 = this.f153695e;
        SnsMethodCalculate.markEndTimeMs("getPlayer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        return cVar2;
    }

    private void setDataSource(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setDataSource", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("setDataSource", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        } else {
            if (TextUtils.isEmpty(this.f153698h)) {
                SnsMethodCalculate.markEndTimeMs("setDataSource", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                return;
            }
            ((f0) cVar).setDataSource(this.f153698h);
            SnsMethodCalculate.markEndTimeMs("setDataSource", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        }
    }

    public final c b() {
        SnsMethodCalculate.markStartTimeMs("createPlayer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        Context context = getContext();
        o.g(context, "context");
        f0 f0Var = new f0(context, null);
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(203, 1L));
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildQueueInt(204, new int[]{102}));
        f0Var.f432422q = new j(this, f0Var);
        g0.INSTANCE.y(1913, 2);
        f0Var.setOnErrorListener(new l(this));
        f0Var.setOnCompletionListener(new m(this));
        f0Var.setOnVideoSizeChangedListener(new n(this));
        f0Var.setOnInfoListener(new kv3.o(this));
        f0Var.setOutputMute(true);
        f0Var.setLoopback(this.f153699i);
        SnsMethodCalculate.markEndTimeMs("createPlayer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        return f0Var;
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("onOpenGLComponentsInit", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        w.e("AdAlphaPlayerView", "onOpenGLComponentsInit");
        final c player = getPlayer();
        if (player == null) {
            SnsMethodCalculate.markEndTimeMs("onOpenGLComponentsInit", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("initSurface", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        try {
            v vVar = this.f153694d;
            vVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getVideoTexture", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
            SurfaceTexture surfaceTexture = vVar.f294311x;
            SnsMethodCalculate.markEndTimeMs("getVideoTexture", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
            Surface surface = new Surface(surfaceTexture);
            f0 f0Var = (f0) player;
            f0Var.setSurface(surface);
            f0Var.setOnPreparedListener(new b(this, f0Var));
            f0Var.prepareAsync();
        } catch (Throwable th6) {
            x.a().b(new kv3.c(this));
            w.c("AdAlphaPlayerView", "start the video failed!", th6);
        }
        SnsMethodCalculate.markEndTimeMs("initSurface", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        u uVar = this.f153697g;
        if (uVar != null) {
            ((com.tencent.mm.plugin.sns.ui.widget.f0) uVar).getClass();
            SnsMethodCalculate.markStartTimeMs("onOpenGLInit", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
            SnsMethodCalculate.markEndTimeMs("onOpenGLInit", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
        }
        ((t0) t0.f344539d).B(new Runnable() { // from class: kv3.a$$a
            @Override // java.lang.Runnable
            public final void run() {
                y64.c cVar = player;
                int i16 = AdAlphaPlayerView.f153693u;
                AdAlphaPlayerView adAlphaPlayerView = this.f294272d;
                adAlphaPlayerView.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$onOpenGLComponentsInit$0", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                adAlphaPlayerView.setAlpha(1.0f);
                if (adAlphaPlayerView.f153702o) {
                    try {
                        ((f0) cVar).start();
                    } catch (Throwable unused) {
                    }
                }
                SnsMethodCalculate.markEndTimeMs("lambda$onOpenGLComponentsInit$0", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            }
        });
        SnsMethodCalculate.markEndTimeMs("onOpenGLComponentsInit", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        w.e("AdAlphaPlayerView", "prepare");
        u uVar = this.f153697g;
        if (uVar != null) {
            ((com.tencent.mm.plugin.sns.ui.widget.f0) uVar).b(2);
        }
        SnsMethodCalculate.markStartTimeMs("createSurface", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        TextureView textureView = new TextureView(getContext());
        textureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textureView.setOpaque(false);
        SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        this.f153696f = textureView;
        Objects.toString(textureView.getSurfaceTexture());
        this.f153696f.setSurfaceTextureListener(new r(this));
        addView(this.f153696f, 0);
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        w.e("AdAlphaPlayerView", "resumeAd");
        this.f153702o = true;
        u uVar = this.f153697g;
        if (uVar != null) {
            ((com.tencent.mm.plugin.sns.ui.widget.f0) uVar).b(2);
        }
        try {
            c cVar = this.f153695e;
            if (cVar != null) {
                ((f0) cVar).start();
            }
            SnsMethodCalculate.markStartTimeMs("startTimer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            ((t0) t0.f344539d).B(new g(this));
            SnsMethodCalculate.markEndTimeMs("startTimer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            v vVar = this.f153694d;
            if (vVar != null) {
                vVar.e();
            }
        } catch (Throwable th6) {
            w.c("AdAlphaPlayerView", "resume failed", th6);
        }
        SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("safeReleasePlayer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        x.a().b(new e(this));
        v vVar = this.f153694d;
        if (vVar != null) {
            vVar.d();
        }
        if (this.f153695e != null) {
            ((t0) t0.f344539d).g(new f(this));
        }
        SnsMethodCalculate.markEndTimeMs("safeReleasePlayer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        u uVar = this.f153697g;
        if (uVar != null) {
            ((com.tencent.mm.plugin.sns.ui.widget.f0) uVar).b(4);
        }
        try {
            h();
            f();
        } catch (Throwable th6) {
            w.d("AdAlphaPlayerView", th6);
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public kotlinx.coroutines.flow.m2 getOnFrameRenderedFlow() {
        SnsMethodCalculate.markStartTimeMs("getOnFrameRenderedFlow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        v vVar = this.f153694d;
        if (vVar == null) {
            SnsMethodCalculate.markEndTimeMs("getOnFrameRenderedFlow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            return null;
        }
        vVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getOnFrameRenderedFlow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        h2 h2Var = vVar.C;
        SnsMethodCalculate.markEndTimeMs("getOnFrameRenderedFlow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        SnsMethodCalculate.markEndTimeMs("getOnFrameRenderedFlow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        return h2Var;
    }

    public void h() {
        SnsMethodCalculate.markStartTimeMs("stopTimer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        ((t0) t0.f344539d).B(new h(this));
        SnsMethodCalculate.markEndTimeMs("stopTimer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        w.e("AdAlphaPlayerView", "onDetachedFromWindow");
        super.onDetachedFromWindow();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        w.e("AdAlphaPlayerView", "onSizeChanged w:" + i16 + " h:" + i17);
        super.onSizeChanged(i16, i17, i18, i19);
        v vVar = this.f153694d;
        if (vVar != null) {
            vVar.getClass();
            SnsMethodCalculate.markStartTimeMs(V2TXLiveDefInner.TXLivePropertyKey.kV2SetSurfaceSize, "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
            vVar.f294279i = i16;
            vVar.f294280m = i17;
            SnsMethodCalculate.markEndTimeMs(V2TXLiveDefInner.TXLivePropertyKey.kV2SetSurfaceSize, "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        }
        SnsMethodCalculate.markEndTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public void setOnPrepared(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setOnPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        this.f153703p = aVar;
        SnsMethodCalculate.markEndTimeMs("setOnPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public void setOnProgressListener(t tVar) {
        SnsMethodCalculate.markStartTimeMs("setOnProgressListener", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        this.f153706s = tVar;
        SnsMethodCalculate.markEndTimeMs("setOnProgressListener", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public void setPrepared(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        this.f153701n = z16;
        SnsMethodCalculate.markEndTimeMs("setPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
    }

    public AdAlphaPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153701n = false;
        this.f153702o = false;
        this.f153704q = "";
        this.f153707t = new e4(new i(this), true);
    }
}
