package qg2;

import ah0.v;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import vi0.g0;
import xh0.t;
import xh0.w;
import xm2.w3;

/* loaded from: classes3.dex */
public final class c implements dc5.f {

    /* renamed from: d, reason: collision with root package name */
    public final a f336895d;

    /* renamed from: e, reason: collision with root package name */
    public w f336896e;

    /* renamed from: f, reason: collision with root package name */
    public w3 f336897f;

    /* renamed from: g, reason: collision with root package name */
    public final int f336898g;

    /* renamed from: h, reason: collision with root package name */
    public final int f336899h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f336900i;

    public c(a config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f336895d = config;
        this.f336898g = -1;
        this.f336899h = -1;
    }

    public final w3 a() {
        w3 w3Var = this.f336897f;
        if (w3Var != null) {
            return w3Var;
        }
        kotlin.jvm.internal.o.o("renderView");
        throw null;
    }

    @Override // dc5.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w d() {
        m2.s("FinderLivePreloadVideoView", "disConnectPlayer player:" + this.f336896e, null);
        w wVar = this.f336896e;
        this.f336896e = null;
        v.A(a());
        return wVar;
    }

    @Override // dc5.f
    public View e() {
        ViewGroup viewGroup = this.f336895d.f336890a;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("sourceView");
        throw null;
    }

    @Override // dc5.f
    public long getBindFeedId() {
        return this.f336895d.f336893d;
    }

    @Override // dc5.f
    public View getCoverView() {
        return a();
    }

    @Override // dc5.f
    public Object getLivePlayer() {
        return this.f336896e;
    }

    @Override // dc5.f
    public int getPlayStatus() {
        return 0;
    }

    @Override // dc5.f
    public String getStreamId() {
        g0 g0Var = g0.f381988a;
        w wVar = this.f336896e;
        return g0Var.d(wVar != null ? ((t) wVar).f423681m : null);
    }

    @Override // dc5.f
    public TextureView getTextureView() {
        return a().getVideoView();
    }

    @Override // dc5.f
    /* renamed from: getVideoHeight */
    public int getA() {
        int i16 = this.f336899h;
        if (i16 > 0) {
            return i16;
        }
        ViewGroup viewGroup = this.f336895d.f336890a;
        if (viewGroup != null) {
            return viewGroup.getMeasuredHeight();
        }
        kotlin.jvm.internal.o.o("sourceView");
        throw null;
    }

    @Override // dc5.f
    /* renamed from: getVideoRatioWH */
    public float getB() {
        return 0.0f;
    }

    @Override // dc5.f
    /* renamed from: getVideoWidth */
    public int getF122983z() {
        int i16 = this.f336898g;
        if (i16 > 0) {
            return i16;
        }
        ViewGroup viewGroup = this.f336895d.f336890a;
        if (viewGroup != null) {
            return viewGroup.getMeasuredWidth();
        }
        kotlin.jvm.internal.o.o("sourceView");
        throw null;
    }

    @Override // dc5.f
    /* renamed from: i */
    public boolean getIsPauseToRemovePlayer() {
        return this.f336900i;
    }

    @Override // dc5.f
    /* renamed from: isMute */
    public boolean getF122970m() {
        return false;
    }

    @Override // dc5.f
    public boolean isPlaying() {
        w wVar = this.f336896e;
        return wVar != null && ((t) wVar).u();
    }

    @Override // dc5.f
    /* renamed from: j */
    public boolean getF122981x() {
        return false;
    }

    @Override // dc5.f
    public Object k() {
        this.f336900i = true;
        return d();
    }

    @Override // dc5.f
    public void l(di5.a aVar, di5.a aVar2, p pVar, di5.l lVar) {
    }

    @Override // dc5.f
    public View p() {
        return a();
    }

    @Override // dc5.f
    public boolean pause() {
        m2.j("FinderLivePreloadVideoView", "pause", null);
        w wVar = this.f336896e;
        if (wVar != null) {
            w.y(wVar, false, 1, null);
        }
        return true;
    }

    @Override // dc5.f
    public void release() {
        m2.j("FinderLivePreloadVideoView", "release", null);
        w wVar = this.f336896e;
        if (wVar != null) {
            w.s(wVar, true, false, false, 6, null);
        }
        w wVar2 = this.f336896e;
        if (wVar2 != null) {
            w.L(wVar2, null, null, 2, null);
        }
        v.A(a());
    }

    @Override // dc5.f
    public void resume() {
        m2.j("FinderLivePreloadVideoView", "resume", null);
    }

    @Override // dc5.f
    public void setMute(boolean z16) {
        w wVar = this.f336896e;
        if (wVar != null) {
            ((t) wVar).D(z16);
        }
    }

    @Override // dc5.f
    public void stop() {
        m2.j("FinderLivePreloadVideoView", "stop", null);
        release();
    }
}
