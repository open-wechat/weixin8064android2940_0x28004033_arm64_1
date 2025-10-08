package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import aq2.a;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.vlog.model.x;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import eo.h;
import f12.o2;
import gk3.c;
import gk3.f;
import java.lang.reflect.Field;
import jb0.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import l65.w;
import oe2.s4;
import org.chromium.base.BaseSwitches;
import p65.g;
import pp2.k4;
import pp2.ma;
import sb5.m;
import wq4.c40;
import wq4.d40;
import wq4.q04;
import wq4.t95;
import xm2.c7;
import xm2.e7;
import xm2.ha;
import xm2.i9;
import xm2.ia;
import xm2.j9;
import xm2.pa;
import y72.n;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b-\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0016\u0012\u0006\u0010n\u001a\u00020m\u0012\u0006\u0010p\u001a\u00020o\u0012\u0006\u0010q\u001a\u00020\t\u00a2\u0006\u0004\br\u0010sB\u0019\b\u0016\u0012\u0006\u0010n\u001a\u00020m\u0012\u0006\u0010p\u001a\u00020o\u00a2\u0006\u0004\br\u0010tJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0005H\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0005H\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0005H\u0016J\n\u0010(\u001a\u0004\u0018\u00010'H\u0016J\n\u0010*\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+H\u0016J\u0010\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H\u0016J\u0010\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u000201H\u0016J\u0010\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0005H\u0016J\u0012\u00108\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u000106H\u0016J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u000209H\u0016J\u0012\u0010>\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010<H\u0016J\n\u0010@\u001a\u0004\u0018\u00010?H\u0016R$\u0010G\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010J\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010I\u001a\u0004\bO\u0010K\"\u0004\bP\u0010MR\"\u0010T\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bQ\u0010I\u001a\u0004\bR\u0010K\"\u0004\bS\u0010MR\"\u0010V\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bU\u0010I\u001a\u0004\bV\u0010K\"\u0004\bW\u0010MR$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010g\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bd\u0010I\u001a\u0004\be\u0010K\"\u0004\bf\u0010MR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u0010I\u001a\u0004\b\u0006\u0010K\"\u0004\bi\u0010MR\"\u0010k\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bj\u0010I\u001a\u0004\bk\u0010K\"\u0004\bl\u0010M\u00a8\u0006u"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderVLogCompositionPlayView;", "Lcom/tencent/mm/videocomposition/play/VideoCompositionPlayView;", "Lxm2/i9;", "", "getPlayStart", "", "isShowFullscreen", "Loh5/f0;", "setFullscreen", "", "tag", "setContextTag", "getContextTag", "Lxm2/j9;", "getVideoAdapter", "isFull", "setFullScreenEnjoy", "getCurrentPlaySecond", "getCurrentPlayMs", "getVideoDuration", "getVideoDurationMs", "getVideoViewFocused", "Landroid/view/View;", "getVideoView", "getCurrentStartPlayMs", "getIsShouldPlayResume", "getIsNeverStart", "Landroid/view/ViewParent;", "getParentView", "shouldPlayResume", "setIsShouldPlayResume", "focused", "setVideoViewFocused", "isPreview", "setPreview", "isInterceptDetach", "setInterceptDetach", "mute", "setMute", "", "getVideoMediaId", "Lxm2/ha;", "getVideoMediaInfo", "Lpp2/ma;", "_callback", "setIMMVideoViewCallback", "Landroid/graphics/SurfaceTexture;", "texture", "setCustomSurfaceTexture", "Lcom/tencent/mm/pluginsdk/ui/k1;", "scaleType", "setScaleType", "isShow", "setIsShowBasicControls", "Lxm2/pa;", "lifecycle", "setVideoPlayLifecycle", "Lxm2/ia;", "muteListener", "setVideoMuteListener", "Laq2/a;", "videoPlayTrace", "setFinderVideoPlayTrace", "", "getPlayer", "r", "Lxm2/ha;", "getMediaInfo", "()Lxm2/ha;", "setMediaInfo", "(Lxm2/ha;)V", "mediaInfo", "s", "Z", "isViewFocused", "()Z", "setViewFocused", "(Z)V", "t", "isShouldPlayResume", "setShouldPlayResume", "u", "get_isPreviewing", "set_isPreviewing", "_isPreviewing", BaseSwitches.V, "isNeverStart", "setNeverStart", "w", "Lxm2/ia;", "getMuteListener", "()Lxm2/ia;", "setMuteListener", "(Lxm2/ia;)V", "x", "Lxm2/pa;", "getLifecycle", "()Lxm2/pa;", "setLifecycle", "(Lxm2/pa;)V", "J", "B", "setPreloadedView", "isPreloadedView", "L", "setShowFullscreen", "M", "isInterceptedDetach", "setInterceptedDetach", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderVLogCompositionPlayView extends VideoCompositionPlayView implements i9 {
    public String A;
    public q04 B;
    public boolean C;
    public boolean D;
    public boolean E;
    public c F;
    public EffectManager G;
    public long H;
    public int I;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public boolean isPreloadedView;
    public boolean K;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isShowFullscreen;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean isInterceptedDetach;
    public Object N;
    public Object P;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public ha mediaInfo;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean isViewFocused;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean isShouldPlayResume;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public boolean _isPreviewing;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public volatile boolean isNeverStart;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public ia muteListener;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public pa lifecycle;

    /* renamed from: y, reason: collision with root package name */
    public h1 f122910y;

    /* renamed from: z, reason: collision with root package name */
    public final String f122911z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVLogCompositionPlayView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.isViewFocused = true;
        this.isNeverStart = true;
        this.f122911z = String.valueOf(hashCode());
        this.A = String.valueOf(hashCode());
        this.C = true;
        this.I = -1;
        setPlayerCallback(new c7(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getPlayStart() {
        w composition = getComposition();
        if (composition != null) {
            return composition.j();
        }
        return 0L;
    }

    @Override // xm2.o9
    /* renamed from: B, reason: from getter */
    public boolean getIsPreloadedView() {
        return this.isPreloadedView;
    }

    @Override // xm2.o9
    public n C(long j16, long j17) {
        return null;
    }

    @Override // xm2.o9
    public boolean D() {
        return false;
    }

    @Override // xm2.o9
    public void E() {
    }

    @Override // pp2.k4
    public boolean H(Integer num) {
        Rect rect = null;
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " startOrPlay, " + this.f199976m + ", " + isPlaying(), null);
        boolean z16 = this.isNeverStart;
        if (!this.f199976m) {
            setFirstFrame(true);
        }
        if (getComposition() == null) {
            c cVar = this.F;
            if (cVar != null) {
                ((f) cVar).a();
            }
            this.F = null;
            EffectManager effectManager = this.G;
            if (effectManager != null) {
                effectManager.k();
            }
            this.G = null;
            q04 q04Var = this.B;
            c40 c40Var = q04Var != null ? (c40) q04Var.getCustom(21) : null;
            if (c40Var != null) {
                ((o2) ((v) n0.c(v.class))).getClass();
                c cVarE = x.e(c40Var);
                this.F = cVarE;
                ((f) cVarE).e();
                EffectManager effectManager2 = new EffectManager();
                this.G = effectManager2;
                d40 d40Var = c40Var.f396131i;
                if (d40Var.f397073z == null && d40Var.A == null) {
                    if (this.isShowFullscreen) {
                        d40 d40Var2 = c40Var.f396131i;
                        rect = new Rect(0, 0, d40Var2.f397055e, d40Var2.f397056f);
                    }
                } else if (this.isShowFullscreen) {
                    rect = new Rect();
                    v vVar = (v) n0.c(v.class);
                    t95 t95Var = c40Var.f396131i.f397073z.f400228d;
                    ((o2) vVar).getClass();
                    x.f(t95Var, rect);
                } else {
                    rect = new Rect();
                    v vVar2 = (v) n0.c(v.class);
                    t95 t95Var2 = c40Var.f396131i.A.f400228d;
                    ((o2) vVar2).getClass();
                    x.f(t95Var2, rect);
                }
                v vVar3 = (v) n0.c(v.class);
                c cVar2 = this.F;
                o.d(cVar2);
                l(((o2) vVar3).Ma(c40Var, effectManager2, cVar2, rect, c40Var.f396131i.f397062o));
            }
        } else if (!isPlaying()) {
            i();
        }
        return z16;
    }

    @Override // xm2.o9
    public boolean I() {
        return false;
    }

    @Override // pp2.k4
    public boolean a(double d16, boolean z16) {
        j(((long) (d16 * 1000)) + getPlayStart());
        if (z16) {
            k4.o(this, null, 1, null);
        }
        return true;
    }

    @Override // pp2.k4
    public void b() {
    }

    @Override // pp2.k4
    public void c() {
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " onUIDestroy", null);
        this.isViewFocused = false;
        this.E = false;
        this.isNeverStart = true;
        this.C = true;
        this.isViewFocused = false;
        g();
        c cVar = this.F;
        if (cVar != null) {
            ((f) cVar).a();
        }
        EffectManager effectManager = this.G;
        if (effectManager != null) {
            effectManager.k();
        }
    }

    @Override // com.tencent.mm.videocomposition.play.VideoCompositionPlayView
    public void d() {
        h1 h1Var;
        Size size = null;
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " createPlayer", null);
        super.d();
        h1 h1Var2 = this.f122910y;
        String str = this.f122911z;
        if (h1Var2 != null) {
            h1Var2.n(str, this.A);
        }
        w composition = getComposition();
        if (composition != null) {
            Rect rect = composition.f296260g;
            size = rect.isEmpty() ? new Size(composition.f296257d, composition.f296258e) : new Size(rect.width(), rect.height());
        }
        if (size == null || (h1Var = this.f122910y) == null) {
            return;
        }
        h1Var.J(str, this.A, size.getWidth(), size.getHeight());
    }

    @Override // android.view.View
    public void destroyDrawingCache() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.destroyDrawingCache();
        if (this.isInterceptedDetach) {
            s();
        }
    }

    @Override // xm2.o9
    /* renamed from: getContextTag, reason: from getter */
    public int getI() {
        return this.I;
    }

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    @Override // pp2.k4
    public long getCurrentPlayMs() {
        g player = getPlayer();
        return (player != null ? player.a() : 0L) - getPlayStart();
    }

    @Override // pp2.k4
    public int getCurrentPlaySecond() {
        g player = getPlayer();
        return ((int) ((player != null ? player.a() : 0L) - getPlayStart())) / 1000;
    }

    @Override // pp2.k4
    public long getCurrentStartPlayMs() {
        return 0L;
    }

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ m getEventDetector() {
        return null;
    }

    @Override // xm2.o9
    public boolean getIsNeverStart() {
        return this.isNeverStart;
    }

    @Override // xm2.o9
    public boolean getIsShouldPlayResume() {
        return this.isShouldPlayResume;
    }

    public final pa getLifecycle() {
        return this.lifecycle;
    }

    public final ha getMediaInfo() {
        return this.mediaInfo;
    }

    public final ia getMuteListener() {
        return this.muteListener;
    }

    @Override // xm2.o9
    public ViewParent getParentView() {
        return getParent();
    }

    @Override // xm2.o9
    public Object getPlayer() {
        return getPlayer();
    }

    @Override // xm2.o9
    public j9 getVideoAdapter() {
        return null;
    }

    @Override // pp2.k4
    public int getVideoDuration() {
        w composition = getComposition();
        return ((int) (composition != null ? composition.h() - composition.j() : 0L)) / 1000;
    }

    @Override // pp2.k4
    public long getVideoDurationMs() {
        w composition = getComposition();
        if (composition != null) {
            return composition.h() - composition.j();
        }
        return 0L;
    }

    @Override // xm2.o9
    public String getVideoMediaId() {
        ha haVar = this.mediaInfo;
        if (haVar != null) {
            return haVar.f424937c;
        }
        return null;
    }

    @Override // xm2.o9
    /* renamed from: getVideoMediaInfo */
    public ha getF118002p() {
        return this.mediaInfo;
    }

    @Override // pp2.k4
    public View getVideoView() {
        return this;
    }

    @Override // pp2.k4
    /* renamed from: getVideoViewFocused, reason: from getter */
    public boolean getIsViewFocused() {
        return this.isViewFocused;
    }

    public final boolean get_isPreviewing() {
        return this._isPreviewing;
    }

    @Override // xm2.o9
    public void h() {
    }

    @Override // com.tencent.mm.videocomposition.play.VideoCompositionPlayView
    public void l(w composition) {
        pa paVar;
        o.g(composition, "composition");
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " start", null);
        if (!this.isViewFocused) {
            m2.s("MicroMsg.FinderVLogCompositionPlayView", "isViewFocused=" + this.isViewFocused, null);
            return;
        }
        if (this.isNeverStart && (paVar = this.lifecycle) != null) {
            ha haVar = this.mediaInfo;
            pa.l(paVar, haVar != null ? haVar.f424938d : null, haVar, 0, null, 8, null);
        }
        if (this.f199976m) {
            if (!isPlaying()) {
                i();
            }
        } else if (this.K) {
            m2.j("MicroMsg.FinderVLogCompositionPlayView", "in hdr check, just return", null);
            return;
        } else if (h.b(23)) {
            this.K = true;
            l.d(y0.b(), null, null, new e7(composition, this, null), 3, null);
        } else {
            super.l(composition);
        }
        this.isNeverStart = false;
    }

    @Override // xm2.o9
    /* renamed from: m */
    public boolean getF118006t() {
        return this._isPreviewing;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.isInterceptedDetach) {
            r();
        }
        super.onAttachedToWindow();
        if (this.isInterceptedDetach) {
            s();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.isInterceptedDetach) {
            r();
            return;
        }
        try {
            super.onDetachedFromWindow();
        } catch (Exception e16) {
            m2.n("MicroMsg.FinderVLogCompositionPlayView", e16, "unkown error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.videocomposition.play.VideoCompositionPlayView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        this.H = getCurrentPlayMs();
        c cVar = this.F;
        if (cVar != null) {
            ((f) cVar).a();
        }
        this.F = null;
        EffectManager effectManager = this.G;
        if (effectManager != null) {
            effectManager.k();
        }
        this.G = null;
        setComposition(null);
        super.onSurfaceTextureDestroyed(surface);
        setPlayer(null);
        return false;
    }

    @Override // com.tencent.mm.videocomposition.play.VideoCompositionPlayView, pp2.k4
    public boolean pause() {
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + "  pause", null);
        super.pause();
        h1 h1Var = this.f122910y;
        if (h1Var != null) {
            h1Var.h(this.f122911z, this.A);
        }
        pa paVar = this.lifecycle;
        if (paVar == null) {
            return true;
        }
        pa.f(paVar, this.B, null, 2, null);
        return true;
    }

    @Override // pp2.k4
    public boolean play() {
        g player;
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " play", null);
        if (getComposition() == null) {
            k4.o(this, null, 1, null);
            j(this.H);
        } else if (!this.f199976m && (player = getPlayer()) != null) {
            player.c();
        }
        h1 h1Var = this.f122910y;
        if (h1Var != null) {
            h1Var.k(this.f122911z, this.A);
        }
        pa paVar = this.lifecycle;
        if (paVar != null) {
            paVar.x(this.B);
        }
        return true;
    }

    public final void r() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.FinderVLogCompositionPlayView", "hookInnerDetach", null);
            Field declaredField = TextureView.class.getDeclaredField("mLayer");
            declaredField.setAccessible(true);
            this.N = declaredField.get(this);
            declaredField.set(this, null);
            Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
            declaredField2.setAccessible(true);
            this.P = declaredField2.get(this);
            declaredField2.set(this, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.FinderVLogCompositionPlayView", e16, "", new Object[0]);
        }
    }

    public final void s() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.FinderVLogCompositionPlayView", "unHookInnerDetach", null);
            if (this.N != null) {
                Field declaredField = TextureView.class.getDeclaredField("mLayer");
                declaredField.setAccessible(true);
                declaredField.set(this, this.N);
                this.N = null;
            }
            if (this.P != null) {
                Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
                declaredField2.setAccessible(true);
                declaredField2.set(this, this.P);
                this.P = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FinderVLogCompositionPlayView", e16, "", new Object[0]);
        }
    }

    @Override // xm2.o9
    public void setContextTag(int i16) {
        this.I = i16;
    }

    @Override // pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        o.g(texture, "texture");
    }

    @Override // xm2.o9
    public void setFinderVideoPlayTrace(a aVar) {
    }

    @Override // xm2.o9
    public void setFullScreenEnjoy(boolean z16) {
    }

    @Override // xm2.i9
    public void setFullscreen(boolean z16) {
        this.isShowFullscreen = z16;
    }

    @Override // pp2.k4
    public void setIMMVideoViewCallback(ma _callback) {
        o.g(_callback, "_callback");
        this.f122910y = _callback;
    }

    public void setInterceptDetach(boolean z16) {
        this.isInterceptedDetach = z16;
    }

    public final void setInterceptedDetach(boolean z16) {
        this.isInterceptedDetach = z16;
    }

    @Override // xm2.o9
    public void setIsShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    @Override // xm2.o9
    public void setIsShowBasicControls(boolean z16) {
    }

    public final void setLifecycle(pa paVar) {
        this.lifecycle = paVar;
    }

    public final void setMediaInfo(ha haVar) {
        this.mediaInfo = haVar;
    }

    @Override // pp2.k4
    public void setMute(boolean z16) {
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + "  setMute:" + z16, null);
        f(z16);
        ia iaVar = this.muteListener;
        if (iaVar != null) {
            iaVar.g(z16);
        }
    }

    public final void setMuteListener(ia iaVar) {
        this.muteListener = iaVar;
    }

    public final void setNeverStart(boolean z16) {
        this.isNeverStart = z16;
    }

    @Override // xm2.o9
    public void setPreloadedView(boolean z16) {
        this.isPreloadedView = z16;
    }

    public void setPreview(boolean z16) {
        this._isPreviewing = z16;
    }

    @Override // xm2.o9
    public void setScaleType(k1 scaleType) {
        o.g(scaleType, "scaleType");
    }

    public final void setShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    public final void setShowFullscreen(boolean z16) {
        this.isShowFullscreen = z16;
    }

    @Override // xm2.o9
    public void setVideoMuteListener(ia muteListener) {
        o.g(muteListener, "muteListener");
        this.muteListener = muteListener;
    }

    @Override // xm2.o9
    public void setVideoPlayLifecycle(pa paVar) {
        this.lifecycle = paVar;
    }

    @Override // pp2.k4
    public void setVideoViewFocused(boolean z16) {
        this.isViewFocused = z16;
    }

    public final void setViewFocused(boolean z16) {
        this.isViewFocused = z16;
    }

    public final void set_isPreviewing(boolean z16) {
        this._isPreviewing = z16;
    }

    @Override // com.tencent.mm.videocomposition.play.VideoCompositionPlayView, pp2.k4
    public void stop() {
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " stop", null);
        super.stop();
        pa paVar = this.lifecycle;
        if (paVar != null) {
            pa.v(paVar, this.mediaInfo, null, 2, null);
        }
        this.isNeverStart = true;
        this.C = true;
        this.isViewFocused = false;
    }

    @Override // xm2.o9
    public void u() {
    }

    @Override // xm2.o9
    public void v(s4 video, boolean z16, FeedData feedData) {
        o.g(video, "video");
        o.g(feedData, "feedData");
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + " setVideoMedia video:" + video + ", isLocal:" + z16, null);
        this.B = video.e();
        String strM = video.m();
        this.A = strM;
        this.mediaInfo = new ha("", "", strM, this.B, video, feedData);
    }

    @Override // pp2.k4
    public boolean w(double d16, boolean z16, int i16) {
        a(d16, z16);
        return true;
    }

    @Override // pp2.k4
    /* renamed from: x, reason: from getter */
    public boolean getE() {
        return this.E;
    }

    @Override // xm2.o9
    public int z() {
        m2.j("MicroMsg.FinderVLogCompositionPlayView", hashCode() + "  pauseWithCancel", null);
        this.mediaInfo = null;
        super.pause();
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVLogCompositionPlayView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.isViewFocused = true;
        this.isNeverStart = true;
        this.f122911z = String.valueOf(hashCode());
        this.A = String.valueOf(hashCode());
        this.C = true;
        this.I = -1;
        setPlayerCallback(new c7(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVLogCompositionPlayView(Context context) {
        super(context);
        o.g(context, "context");
        this.isViewFocused = true;
        this.isNeverStart = true;
        this.f122911z = String.valueOf(hashCode());
        this.A = String.valueOf(hashCode());
        this.C = true;
        this.I = -1;
        setPlayerCallback(new c7(this));
    }
}
