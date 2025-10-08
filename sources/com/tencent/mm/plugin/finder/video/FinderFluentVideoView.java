package com.tencent.mm.plugin.finder.video;

import ah0.v;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import b74.i;
import b74.p;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.api.TPOptionalParam;
import di5.a;
import di5.l;
import dz0.w8;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import pp2.ma;
import pp2.q6;
import vs4.c;
import xm2.ha;
import xm2.o0;
import xm2.p0;
import xm2.r0;
import xm2.u8;
import y64.f0;
import zm2.e;
import zm2.f;
import zm2.h;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u00a2\u0006\u0004\b\u001a\u0010\u001dJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0016J\u001e\u0010\f\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nH\u0016J\u0018\u0010\r\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0016R*\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderFluentVideoView;", "Lcom/tencent/mm/plugin/finder/video/FinderAutoSeekTPProxy;", "Lpp2/q6;", "Landroid/view/Surface;", "surface", "Loh5/f0;", "setRenderSurface", "Lkotlin/Function0;", "callback", "setFirstVideoFrameRenderedAfterSurfaceChange", "Lkotlin/Function1;", "", "setFluentSwitchCompleteCallback", "setPlayStopCallback", "", "value", "d2", "Z", "isFluentView", "()Z", "setFluentView", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class FinderFluentVideoView extends FinderAutoSeekTPProxy implements q6 {
    public final int W1;
    public final f X1;
    public boolean Y1;
    public boolean Z1;

    /* renamed from: a2 */
    public boolean f122745a2;

    /* renamed from: b2 */
    public boolean f122746b2;

    /* renamed from: c2 */
    public boolean f122747c2;

    /* renamed from: d2, reason: from kotlin metadata */
    public boolean isFluentView;

    /* renamed from: e2 */
    public boolean f122749e2;

    /* renamed from: f2 */
    public a f122750f2;

    /* renamed from: g2 */
    public l f122751g2;

    /* renamed from: h2 */
    public a f122752h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFluentVideoView(Context context) {
        super(context);
        o.g(context, "context");
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((g) ((n) a20.Nb).getValue()).p()).intValue();
        this.W1 = iIntValue;
        if (iIntValue == 2) {
            String str = z.f182616a;
            if (c.a()) {
                f fVar = new f();
                fVar.d();
                this.X1 = fVar;
            } else {
                try {
                    f fVar2 = new f();
                    fVar2.d();
                    this.X1 = fVar2;
                } catch (Throwable th6) {
                    f fVar3 = this.X1;
                    if (fVar3 != null) {
                        fVar3.c();
                    }
                    this.X1 = null;
                    m2.e("FinderFluentVideoView", "create FinderGLRender " + th6, null);
                }
            }
        }
        setLifecycle(new o0(this));
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean H(Integer num) {
        ma videoViewCallback;
        ha mediaSource;
        u8 lifecycle;
        u8 lifecycle2;
        if (!this.Y1) {
            return super.H(num);
        }
        setFirstStart(true);
        boolean zH = super.H(num);
        if (this.Z1) {
            aq2.a l16 = getL();
            if (l16 != null) {
                l16.c("onPrepared");
            }
            ma videoViewCallback2 = getVideoViewCallback();
            if (videoViewCallback2 != null) {
                ha mediaSource2 = getMediaSource();
                videoViewCallback2.n("", mediaSource2 != null ? mediaSource2.f424937c : null);
            }
            ha mediaSource3 = getMediaSource();
            if (mediaSource3 != null && (lifecycle2 = getLifecycle()) != null) {
                lifecycle2.w(new p(mediaSource3.f424940f.getExpectId(), ((f0) getPlayer()).f432413h, SystemClock.uptimeMillis()));
            }
        }
        if (this.f122747c2) {
            ma videoViewCallback3 = getVideoViewCallback();
            if (videoViewCallback3 != null) {
                ha mediaSource4 = getMediaSource();
                videoViewCallback3.k("", mediaSource4 != null ? mediaSource4.f424937c : null);
            }
            u8 lifecycle3 = getLifecycle();
            if (lifecycle3 != null) {
                ha mediaSource5 = getMediaSource();
                lifecycle3.x(mediaSource5 != null ? mediaSource5.f424938d : null);
            }
        }
        if (this.f122746b2) {
            aq2.a l17 = getL();
            if (l17 != null) {
                l17.b("onRendered");
            }
            u8 lifecycle4 = getLifecycle();
            if (lifecycle4 != null) {
                ha mediaSource6 = getMediaSource();
                lifecycle4.C(mediaSource6 != null ? mediaSource6.f424938d : null, ((f0) getPlayer()).f432413h);
            }
            u8 lifecycle5 = getLifecycle();
            if (lifecycle5 != null) {
                ha mediaSource7 = getMediaSource();
                lifecycle5.H(mediaSource7 != null ? mediaSource7.f424938d : null, 0L, getL());
            }
        }
        if (this.f122745a2 && (mediaSource = getMediaSource()) != null && (lifecycle = getLifecycle()) != null) {
            lifecycle.c(new i(mediaSource.f424940f.getExpectId(), SystemClock.uptimeMillis()));
        }
        if (this.isBuffering && (videoViewCallback = getVideoViewCallback()) != null) {
            videoViewCallback.H5("", getVideoMediaId(), Boolean.valueOf(this.isSeeking));
        }
        this.Y1 = false;
        return zH;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
    public void K() {
        ((f0) getPlayer()).setPlayerOptionalParam(new TPOptionalParam().buildInt(451, 0));
        ((f0) getPlayer()).setPlayerOptionalParam(new TPOptionalParam().buildBoolean(101, true));
        ((f0) getPlayer()).setPlayerOptionalParam(new TPOptionalParam().buildString(452, "assets/shaders"));
        int i16 = this.W1;
        if (i16 == 0 || i16 == 1) {
            ((f0) getPlayer()).setPlayerOptionalParam(new TPOptionalParam().buildBoolean(445, true));
        }
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
    public void P() {
        v.T(0L, new p0(this));
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderAutoSeekTPProxy, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    public void k0() {
        FeedData feedData;
        m2.j(getFTPPTag(), "quitFluent", null);
        this.Y1 = false;
        w8 w8Var = (w8) n0.c(w8.class);
        StringBuilder sb6 = new StringBuilder();
        ha mediaSource = getMediaSource();
        sb6.append(v.t((mediaSource == null || (feedData = mediaSource.f424940f) == null) ? 0L : feedData.getFeedId()));
        sb6.append('_');
        sb6.append(hashCode());
        w8Var.Ba(sb6.toString());
    }

    public void l0() {
        Object renderView = getRenderView();
        View view = renderView instanceof View ? (View) renderView : null;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            Object renderView2 = getRenderView();
            viewGroup.removeView(renderView2 instanceof View ? (View) renderView2 : null);
            Object renderView3 = getRenderView();
            viewGroup.addView(renderView3 instanceof View ? (View) renderView3 : null);
        }
        Surface surface = getSurface();
        if (surface != null) {
            surface.release();
        }
        setSurface(null);
        setCurrSurfaceTexture(null);
    }

    @Override // pp2.q6
    public void setFirstVideoFrameRenderedAfterSurfaceChange(a aVar) {
        this.f122750f2 = aVar;
    }

    @Override // pp2.q6
    public void setFluentSwitchCompleteCallback(l lVar) {
        this.f122751g2 = lVar;
    }

    @Override // pp2.q6
    public void setFluentView(boolean z16) {
        this.isFluentView = z16;
    }

    public void setPlayStopCallback(a aVar) {
        this.f122752h2 = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.q6
    public void setRenderSurface(Surface surface) throws InterruptedException {
        setSurface(surface);
        int i16 = this.W1;
        if (i16 != 0 && i16 != 2) {
            ((f0) getPlayer()).switchHdrModeWithSurface(surface, 1);
            return;
        }
        oh5.f0 f0Var = null;
        Surface surface2 = null;
        if (surface == null) {
            ((f0) getPlayer()).setSurface(null);
            return;
        }
        f fVar = this.X1;
        if (fVar != null) {
            if (fVar != null) {
                fVar.f446301b.post(new e(fVar, new r0(this), surface));
            }
            if (!this.f122749e2) {
                y64.c player = getPlayer();
                if (fVar != null) {
                    fVar.f446307h.await();
                    h hVar = fVar.f446306g;
                    o.d(hVar);
                    surface2 = hVar.f446321f;
                }
                ((f0) player).setSurface(surface2);
                this.f122749e2 = true;
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            super.setRenderSurface(surface);
        }
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderAutoSeekTPProxy, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public void stop() {
        super.stop();
        a aVar = this.f122752h2;
        if (aVar != null) {
            aVar.invoke();
        }
        f fVar = this.X1;
        if (fVar != null) {
            fVar.c();
        }
        this.f122751g2 = null;
        this.f122752h2 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFluentVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((g) ((n) a20.Nb).getValue()).p()).intValue();
        this.W1 = iIntValue;
        if (iIntValue == 2) {
            String str = z.f182616a;
            if (c.a()) {
                f fVar = new f();
                fVar.d();
                this.X1 = fVar;
            } else {
                try {
                    f fVar2 = new f();
                    fVar2.d();
                    this.X1 = fVar2;
                } catch (Throwable th6) {
                    f fVar3 = this.X1;
                    if (fVar3 != null) {
                        fVar3.c();
                    }
                    this.X1 = null;
                    m2.e("FinderFluentVideoView", "create FinderGLRender " + th6, null);
                }
            }
        }
        setLifecycle(new o0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFluentVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((g) ((n) a20.Nb).getValue()).p()).intValue();
        this.W1 = iIntValue;
        if (iIntValue == 2) {
            String str = z.f182616a;
            if (c.a()) {
                f fVar = new f();
                fVar.d();
                this.X1 = fVar;
            } else {
                try {
                    f fVar2 = new f();
                    fVar2.d();
                    this.X1 = fVar2;
                } catch (Throwable th6) {
                    f fVar3 = this.X1;
                    if (fVar3 != null) {
                        fVar3.c();
                    }
                    this.X1 = null;
                    m2.e("FinderFluentVideoView", "create FinderGLRender " + th6, null);
                }
            }
        }
        setLifecycle(new o0(this));
    }
}
