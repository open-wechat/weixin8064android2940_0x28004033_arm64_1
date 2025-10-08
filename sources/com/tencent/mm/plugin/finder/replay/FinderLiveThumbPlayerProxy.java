package com.tencent.mm.plugin.finder.replay;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b42.a;
import b74.s;
import bv4.n0;
import cl2.z;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.thumbplayer.view.MMTextureView;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import d74.b;
import di5.p;
import dz0.w8;
import j42.w;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import na0.c0;
import o32.g;
import oa0.q;
import oa0.t;
import oe2.s4;
import oh5.n;
import pp2.ma;
import sb5.d;
import sb5.f;
import sb5.k;
import sb5.m;
import wq4.q04;
import wq4.q51;
import xj2.a2;
import xj2.b2;
import xj2.w1;
import xj2.x1;
import xj2.z1;
import xm2.f5;
import xm2.ha;
import xm2.ia;
import xm2.j9;
import xm2.o9;
import xm2.pa;
import y00.v0;
import y64.c;
import y64.f0;

@Metadata(d1 = {"\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0084\u0001\u0095\u0001B!\b\u0016\u0012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001\u0012\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001\u00a2\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001B*\b\u0016\u0012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001\u0012\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001\u0012\u0007\u0010\u0093\u0001\u001a\u00020\u0006\u00a2\u0006\u0006\b\u0091\u0001\u0010\u0094\u0001J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\b\u0010!\u001a\u00020\u001eH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u000eH\u0016J\b\u0010'\u001a\u00020\u000eH\u0016J\n\u0010)\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u000eH\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u000eH\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u000eH\u0016J\n\u00100\u001a\u0004\u0018\u00010#H\u0016J\u0010\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\u000eH\u0016J\u0010\u00104\u001a\u00020\b2\u0006\u00103\u001a\u00020\u000eH\u0016J\u0010\u00107\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208H\u0016J\u0006\u0010;\u001a\u00020\u0006J\u0010\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u000eH\u0016J\u0010\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u000eH\u0016J\u0010\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020@H\u0016J\u0012\u0010E\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020FH\u0016J\u0012\u0010K\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016J\n\u0010M\u001a\u0004\u0018\u00010LH\u0016J\u0006\u0010N\u001a\u00020\u0004J\u000e\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020OR\"\u0010X\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010_\u001a\u00020O8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010a\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b`\u0010S\u001a\u0004\ba\u0010U\"\u0004\bb\u0010WR\"\u0010d\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bc\u0010S\u001a\u0004\bd\u0010U\"\u0004\be\u0010WR$\u0010m\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR6\u0010v\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\b\u0018\u00010n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010D\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0083\u0001\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R,\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R&\u0010\u008b\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008b\u0001\u0010S\u001a\u0005\b\u008b\u0001\u0010U\"\u0005\b\u008c\u0001\u0010W\u00a8\u0006\u0096\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/FinderLiveThumbPlayerProxy;", "Lxm2/o9;", "Landroid/widget/FrameLayout;", "Lb42/a;", "", "getProxyState", "", "status", "Loh5/f0;", "setBgPrepareStatus", "key", "setDecryptionKey", "Lxm2/ha;", "getVideoMediaInfo", "", "isFull", "setFullScreenEnjoy", "Lsb5/m;", "getEventDetector", "Lsb5/k;", "getEventDetectorAdapter", "Landroid/graphics/Bitmap;", "getBitmap", "getVideoMediaId", "tag", "setContextTag", "Lxm2/j9;", "getVideoAdapter", "getContextTag", "getCurrentPlaySecond", "", "getCurrentPlayMs", "getVideoDuration", "getVideoDurationMs", "getVideoViewFocused", "Landroid/view/View;", "getVideoView", "getCurrentStartPlayMs", "getIsShouldPlayResume", "getIsNeverStart", "Landroid/view/ViewParent;", "getParentView", "shouldPlayResume", "setIsShouldPlayResume", "focused", "setVideoViewFocused", "isPreview", "setPreview", "getPlayerView", "isInterceptDetach", "setInterceptDetach", "isMute", "setMute", "Lpp2/ma;", "_callback", "setIMMVideoViewCallback", "Lcom/tencent/mm/pluginsdk/ui/k1;", "scaleType", "setScaleType", "getScaleType", "isShow", "setIsShowBasicControls", "loop", "setLoop", "Landroid/graphics/SurfaceTexture;", "texture", "setCustomSurfaceTexture", "Lxm2/pa;", "lifecycle", "setVideoPlayLifecycle", "Lxm2/ia;", "muteListener", "setVideoMuteListener", "Laq2/a;", "videoPlayTrace", "setFinderVideoPlayTrace", "", "getPlayer", "getFTPPTag", "", "ratio", "setPlaySpeed", "C", "Z", "B", "()Z", "setPreloadedView", "(Z)V", "isPreloadedView", "G", "F", "getPlaySpeedRatio", "()F", "setPlaySpeedRatio", "(F)V", "playSpeedRatio", "I", "isViewFocused", "setViewFocused", "J", "isShouldPlayResume", "setShouldPlayResume", "Lcom/tencent/mm/pluginsdk/ui/h1;", "K", "Lcom/tencent/mm/pluginsdk/ui/h1;", "getVideoViewCallback", "()Lcom/tencent/mm/pluginsdk/ui/h1;", "setVideoViewCallback", "(Lcom/tencent/mm/pluginsdk/ui/h1;)V", "videoViewCallback", "Lkotlin/Function2;", "Lcom/tencent/thumbplayer/api/TPPlayerMsg$TPVideoSeiInfo;", "L", "Ldi5/p;", "getSeiInfoCallback", "()Ldi5/p;", "setSeiInfoCallback", "(Ldi5/p;)V", "seiInfoCallback", "M", "Lxm2/pa;", "getLifecycle", "()Lxm2/pa;", "setLifecycle", "(Lxm2/pa;)V", "N", "Lxm2/ia;", "getOnMuteListener", "()Lxm2/ia;", "setOnMuteListener", "(Lxm2/ia;)V", "onMuteListener", "Lxj2/w1;", "onPlayerStopListener", "Lxj2/w1;", "getOnPlayerStopListener", "()Lxj2/w1;", "setOnPlayerStopListener", "(Lxj2/w1;)V", "isStartCdn", "setStartCdn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xj2/x1", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class FinderLiveThumbPlayerProxy extends FrameLayout implements o9, a {
    public static final HashSet P = new HashSet();
    public final d A;
    public aq2.a B;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isPreloadedView;
    public boolean D;
    public boolean E;
    public final b74.a F;

    /* renamed from: G, reason: from kotlin metadata */
    public float playSpeedRatio;
    public boolean H;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isViewFocused;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean isShouldPlayResume;

    /* renamed from: K, reason: from kotlin metadata */
    public h1 videoViewCallback;

    /* renamed from: L, reason: from kotlin metadata */
    public p seiInfoCallback;

    /* renamed from: M, reason: from kotlin metadata */
    public pa lifecycle;

    /* renamed from: N, reason: from kotlin metadata */
    public ia onMuteListener;

    /* renamed from: d */
    public String f117993d;

    /* renamed from: e */
    public final boolean f117994e;

    /* renamed from: f */
    public c f117995f;

    /* renamed from: g */
    public x1 f117996g;

    /* renamed from: h */
    public b f117997h;

    /* renamed from: i */
    public Surface f117998i;

    /* renamed from: m */
    public SurfaceTexture f117999m;

    /* renamed from: n */
    public volatile int f118000n;

    /* renamed from: o */
    public volatile boolean f118001o;

    /* renamed from: p */
    public ha f118002p;

    /* renamed from: q */
    public String f118003q;

    /* renamed from: r */
    public boolean f118004r;

    /* renamed from: s */
    public boolean f118005s;

    /* renamed from: t */
    public boolean f118006t;

    /* renamed from: u */
    public int f118007u;

    /* renamed from: v */
    public s f118008v;

    /* renamed from: w */
    public e4 f118009w;

    /* renamed from: x */
    public final q3 f118010x;

    /* renamed from: y */
    public Runnable f118011y;

    /* renamed from: z */
    public int f118012z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveThumbPlayerProxy(Context context) {
        super(context);
        o.g(context, "context");
        this.f117993d = "FTPP.FinderLiveThumbPlayerProxy";
        a20 a20Var = a20.f118939a;
        this.f117994e = ((Number) ((g) ((n) a20.I2).getValue()).p()).intValue() == 1 && ((Boolean) ((n) a20.B).getValue()).booleanValue();
        this.f118004r = true;
        this.f118010x = new q3(Looper.getMainLooper());
        this.f118012z = -1;
        this.A = new d(new f(this).b());
        new AtomicBoolean(true);
        this.F = new b74.a();
        this.playSpeedRatio = 1.0f;
        i();
    }

    public static final String d(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy) {
        return finderLiveThumbPlayerProxy.getProxyState();
    }

    private final String getProxyState() {
        boolean z16 = this.isViewFocused;
        float alpha = getAlpha();
        Surface surface = this.f117998i;
        Boolean boolValueOf = surface != null ? Boolean.valueOf(surface.isValid()) : null;
        int i16 = this.f118000n;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append('-');
        sb6.append(alpha);
        sb6.append('-');
        sb6.append(boolValueOf);
        sb6.append('-');
        sb6.append(i16);
        return sb6.toString();
    }

    public final void setBgPrepareStatus(int i16) {
        m2.j(getFTPPTag(), "setBgPrepareStatus " + i16 + ' ' + getProxyState(), null);
        this.f118007u = i16;
    }

    @Override // xm2.o9
    /* renamed from: B, reason: from getter */
    public boolean getIsPreloadedView() {
        return this.isPreloadedView;
    }

    @Override // xm2.o9
    public y72.n C(long j16, long j17) {
        return null;
    }

    @Override // xm2.o9
    public boolean D() {
        m2.j(getFTPPTag(), "prepareToPlay()  " + getProxyState(), null);
        if (k()) {
            if (this.f118000n != 2) {
                return false;
            }
            M(1);
            return true;
        }
        ha haVar = this.f118002p;
        if (haVar == null) {
            return false;
        }
        p(haVar.f424937c, haVar.f424936b, null, 102);
        return true;
    }

    @Override // xm2.o9
    public void E() {
    }

    @Override // pp2.k4
    public boolean H(Integer num) {
        m2.j(getFTPPTag(), "replay_step3-1:startOrPlay() " + getProxyState(), null);
        this.F.h();
        if (!this.isViewFocused) {
            m2.j(getFTPPTag(), "replay_step3-1-1:startOrPlay() return for isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        aq2.a aVar = this.B;
        if (aVar != null) {
            aVar.c("startOrPlay");
        }
        if (this.f118004r) {
            m2.j(getFTPPTag(), "replay_step3-1-1:startOrPlay() first time to play", null);
            pa paVar = this.lifecycle;
            if (paVar != null) {
                ha haVar = this.f118002p;
                paVar.j(haVar != null ? haVar.f424938d : null, this.f118008v);
            }
            pa paVar2 = this.lifecycle;
            if (paVar2 != null) {
                ha haVar2 = this.f118002p;
                pa.l(paVar2, haVar2 != null ? haVar2.f424938d : null, haVar2, this.f118007u, null, 8, null);
            }
            this.f118004r = false;
            g0.INSTANCE.B(1505L, 252L, 1L);
        }
        if (!k()) {
            ha haVar3 = this.f118002p;
            if (haVar3 == null) {
                return false;
            }
            p(haVar3.f424937c, haVar3.f424936b, num, 101);
            return true;
        }
        m2.j(getFTPPTag(), "replay_step3-1-1:startOrPlay() return for currentPlayState:" + this.f118000n, null);
        l(3);
        return false;
    }

    @Override // xm2.o9
    public boolean I() {
        return false;
    }

    public final boolean K() {
        m2.j(getFTPPTag(), "prepareToPlay()  " + getProxyState(), null);
        this.E = true;
        return D();
    }

    public final boolean M(int i16) {
        m2.j(getFTPPTag(), "replay_step3-3:prepareVideo(),source:" + i16, null);
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        ((f0) cVar).setPlayerOptionalParam(f5.f424907a.a());
        Surface surface = this.f117998i;
        if (surface != null) {
            if (!surface.isValid()) {
                surface = null;
            }
            if (surface != null) {
                c cVar2 = this.f117995f;
                if (cVar2 == null) {
                    o.o("player");
                    throw null;
                }
                ((f0) cVar2).setSurface(surface);
            }
        }
        aq2.a aVar = this.B;
        if (aVar != null) {
            aVar.c("prepareAsync");
        }
        c cVar3 = this.f117995f;
        if (cVar3 == null) {
            o.o("player");
            throw null;
        }
        ((f0) cVar3).prepareAsync();
        f(3);
        return true;
    }

    public final void N(int i16, int i17) {
        m2.j(getFTPPTag(), "resizeTextureView width:" + i16 + ",height:" + i17, null);
        Object obj = this.f117997h;
        if (obj == null) {
            o.o("textureView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = ((View) obj).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i17;
            Object obj2 = this.f117997h;
            if (obj2 != null) {
                ((View) obj2).requestLayout();
            } else {
                o.o("textureView");
                throw null;
            }
        }
    }

    public final void O(ha haVar) {
        e4 e4Var;
        m2.j(getFTPPTag(), "startProgressTimer " + getProxyState(), null);
        boolean z16 = false;
        if (this.f118009w == null) {
            e4 e4Var2 = new e4(Looper.getMainLooper(), (d4) new a2(this, haVar), true);
            this.f118009w = e4Var2;
            e4Var2.setLogging(false);
        }
        e4 e4Var3 = this.f118009w;
        if (e4Var3 != null && e4Var3.e()) {
            z16 = true;
        }
        if (!z16 || (e4Var = this.f118009w) == null) {
            return;
        }
        e4Var.c(0L, 20L);
    }

    public final void P() {
        m2.j(getFTPPTag(), "stopProgressTimer :" + this.f118009w + ' ' + getProxyState(), null);
        ha haVar = this.f118002p;
        if (haVar != null) {
            v.V(new b2(this, haVar, getCurrentPlayMs(), getVideoDurationMs()));
        }
        e4 e4Var = this.f118009w;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // pp2.k4
    public boolean a(double d16, boolean z16) {
        return w(d16, z16, 3);
    }

    @Override // pp2.k4
    public void b() {
        m2.j(getFTPPTag(), "release FinderThumbPlayerProxy " + hashCode() + ' ' + getProxyState(), null);
        this.f118008v = null;
        m2.j(getFTPPTag(), "releaseSurface " + getProxyState() + ", isReusing = " + this.D + ", detach = true", null);
        boolean z16 = this.D;
        if (this.f117998i != null) {
            c cVar = this.f117995f;
            if (cVar == null) {
                o.o("player");
                throw null;
            }
            ((f0) cVar).setSurface(null);
            Surface surface = this.f117998i;
            if (surface != null) {
                surface.release();
            }
            Object obj = this.f117997h;
            if (obj == null) {
                o.o("textureView");
                throw null;
            }
            ((MMTextureView) obj).h();
            this.f117998i = null;
            this.f117999m = null;
        }
        v.N("FTPP.FinderLiveThumbPlayerProxy", new z1(this));
        P.remove(Integer.valueOf(hashCode()));
        this.onMuteListener = null;
    }

    @Override // pp2.k4
    public void c() {
        m2.j(getFTPPTag(), "onUIDestroy " + getProxyState() + " isReUser:" + this.D, null);
        stop();
        this.videoViewCallback = null;
        this.seiInfoCallback = null;
        this.E = false;
    }

    public final void f(int i16) {
        m2.j(getFTPPTag(), "changePlayerState from:" + this.f118000n + " to:" + i16, null);
        if (i16 == 4 && this.f118000n != 3) {
            m2.s(getFTPPTag(), "changePlayerState from:" + this.f118000n + " to:" + i16 + " return for error state.", null);
            return;
        }
        this.f118000n = i16;
        int i17 = this.f118000n;
        b74.a aVar = this.F;
        aVar.f12943g = i17;
        ha haVar = this.f118002p;
        if (haVar == null) {
            m2.j(getFTPPTag(), "FTPP.handlePlayerStateChange() return for null", null);
            return;
        }
        if (i17 == 5) {
            h1 h1Var = this.videoViewCallback;
            if (h1Var != null) {
                h1Var.k("", haVar.f424937c);
            }
            pa paVar = this.lifecycle;
            if (paVar != null) {
                ha haVar2 = this.f118002p;
                paVar.x(haVar2 != null ? haVar2.f424938d : null);
            }
            ha haVar3 = this.f118002p;
            if (haVar3 != null) {
                O(haVar3);
            }
        } else if (i17 == 6) {
            h1 h1Var2 = this.videoViewCallback;
            if (h1Var2 != null) {
                h1Var2.h("", haVar.f424937c);
            }
            pa paVar2 = this.lifecycle;
            if (paVar2 != null) {
                ha haVar4 = this.f118002p;
                paVar2.G(haVar4 != null ? haVar4.f424938d : null, aVar.a());
            }
            P();
        }
        if (i17 == 1 || i17 == 9) {
            m2.j(getFTPPTag(), "FTPP.handlePlayerStateChange() player stop or idle " + getProxyState(), null);
        }
    }

    public final void g(String str) {
        if (this.f118001o) {
            return;
        }
        if (o.b(str, "startInternal")) {
            if (this.f118007u != 2) {
                m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + str + " return for " + this.f118007u, null);
                return;
            }
            m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered rendered for " + this.f118007u, null);
            pa paVar = this.lifecycle;
            if (paVar != null) {
                ha haVar = this.f118002p;
                q04 q04Var = haVar != null ? haVar.f424938d : null;
                c cVar = this.f117995f;
                if (cVar == null) {
                    o.o("player");
                    throw null;
                }
                paVar.C(q04Var, ((f0) cVar).f432413h);
            }
            this.f118001o = true;
            return;
        }
        if (!o.b(str, "onFirstFrameRendered")) {
            m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + str + " return for " + this.f118007u, null);
            return;
        }
        int i16 = this.f118007u;
        if (i16 == 0) {
            m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered onFirstFrameRendered " + getProxyState(), null);
            pa paVar2 = this.lifecycle;
            if (paVar2 != null) {
                ha haVar2 = this.f118002p;
                q04 q04Var2 = haVar2 != null ? haVar2.f424938d : null;
                c cVar2 = this.f117995f;
                if (cVar2 == null) {
                    o.o("player");
                    throw null;
                }
                paVar2.C(q04Var2, ((f0) cVar2).f432413h);
            }
            this.f118001o = true;
            return;
        }
        if (i16 != 1) {
            m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + str + " return for " + this.f118007u, null);
            return;
        }
        m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered background prepared first frame " + getProxyState(), null);
        setBgPrepareStatus(2);
        pa paVar3 = this.lifecycle;
        if (paVar3 != null) {
            ha haVar3 = this.f118002p;
            paVar3.d(haVar3 != null ? haVar3.f424938d : null);
        }
    }

    @Override // xm2.o9
    public Bitmap getBitmap() {
        Object obj = this.f117997h;
        if (obj != null) {
            return ((TextureView) obj).getBitmap();
        }
        o.o("textureView");
        throw null;
    }

    @Override // xm2.o9
    /* renamed from: getContextTag, reason: from getter */
    public int getF118012z() {
        return this.f118012z;
    }

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    @Override // pp2.k4
    public long getCurrentPlayMs() {
        c cVar = this.f117995f;
        if (cVar != null) {
            return ((f0) cVar).getCurrentPositionMs();
        }
        o.o("player");
        throw null;
    }

    @Override // pp2.k4
    public int getCurrentPlaySecond() {
        c cVar = this.f117995f;
        if (cVar != null) {
            return (int) (((f0) cVar).getCurrentPositionMs() / 1000);
        }
        o.o("player");
        throw null;
    }

    @Override // pp2.k4
    public long getCurrentStartPlayMs() {
        return 0L;
    }

    @Override // xm2.o9
    public m getEventDetector() {
        return this;
    }

    @Override // sb5.m
    public k getEventDetectorAdapter() {
        return this.A;
    }

    public final String getFTPPTag() {
        return "FTPP." + this.f117993d + '.' + this.isViewFocused;
    }

    @Override // xm2.o9
    public boolean getIsNeverStart() {
        return !k();
    }

    @Override // xm2.o9
    public boolean getIsShouldPlayResume() {
        return this.isShouldPlayResume;
    }

    public final pa getLifecycle() {
        return this.lifecycle;
    }

    public final ia getOnMuteListener() {
        return this.onMuteListener;
    }

    public final w1 getOnPlayerStopListener() {
        return null;
    }

    @Override // xm2.o9
    public ViewParent getParentView() {
        return getParent();
    }

    public final float getPlaySpeedRatio() {
        return this.playSpeedRatio;
    }

    @Override // xm2.o9
    public Object getPlayer() {
        c cVar = this.f117995f;
        if (cVar != null) {
            return cVar;
        }
        o.o("player");
        throw null;
    }

    @Override // b42.a
    public View getPlayerView() {
        return this;
    }

    public final int getScaleType() {
        b bVar = this.f117997h;
        if (bVar != null) {
            return bVar.getF164561h();
        }
        o.o("textureView");
        throw null;
    }

    public final p getSeiInfoCallback() {
        return this.seiInfoCallback;
    }

    @Override // xm2.o9
    public j9 getVideoAdapter() {
        return null;
    }

    @Override // pp2.k4
    public int getVideoDuration() {
        c cVar = this.f117995f;
        if (cVar != null) {
            return (int) (((f0) cVar).getDurationMs() / 1000);
        }
        o.o("player");
        throw null;
    }

    @Override // pp2.k4
    public long getVideoDurationMs() {
        c cVar = this.f117995f;
        if (cVar != null) {
            return ((f0) cVar).getDurationMs();
        }
        o.o("player");
        throw null;
    }

    @Override // xm2.o9
    public String getVideoMediaId() {
        String str;
        ha haVar = this.f118002p;
        return (haVar == null || (str = haVar.f424937c) == null) ? "" : str;
    }

    @Override // xm2.o9
    /* renamed from: getVideoMediaInfo, reason: from getter */
    public ha getF118002p() {
        return this.f118002p;
    }

    @Override // pp2.k4
    public View getVideoView() {
        return this;
    }

    public final h1 getVideoViewCallback() {
        return this.videoViewCallback;
    }

    @Override // pp2.k4
    /* renamed from: getVideoViewFocused, reason: from getter */
    public boolean getIsViewFocused() {
        return this.isViewFocused;
    }

    @Override // xm2.o9
    public void h() {
    }

    public final void i() {
        HashSet hashSet = P;
        hashSet.add(Integer.valueOf(hashCode()));
        m2.j("FTPP.FinderLiveThumbPlayerProxy", "create FinderThumbPlayerProxy " + hashCode() + ' ' + hashSet, null);
        q qVar = (q) n0.c(q.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        this.f117995f = ((na0.q) qVar).aa(context);
        this.f117996g = new x1(this);
        this.f118008v = new s(this.f117994e ? 1 : 0);
        this.F.k();
        t tVar = (t) n0.c(t.class);
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        ((c0) tVar).getClass();
        MMThumbPlayerTextureView mMThumbPlayerTextureView = new MMThumbPlayerTextureView(context2);
        this.f117997h = mMThumbPlayerTextureView;
        mMThumbPlayerTextureView.setOpaqueInfo(true);
        b bVar = this.f117997h;
        if (bVar == null) {
            o.o("textureView");
            throw null;
        }
        x1 x1Var = this.f117996g;
        if (x1Var == null) {
            o.o("playerListener");
            throw null;
        }
        bVar.setTextureListenerCallback(x1Var);
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        x1 x1Var2 = this.f117996g;
        if (x1Var2 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar).setOnErrorListener(x1Var2);
        c cVar2 = this.f117995f;
        if (cVar2 == null) {
            o.o("player");
            throw null;
        }
        x1 x1Var3 = this.f117996g;
        if (x1Var3 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar2).setOnPreparedListener(x1Var3);
        c cVar3 = this.f117995f;
        if (cVar3 == null) {
            o.o("player");
            throw null;
        }
        x1 x1Var4 = this.f117996g;
        if (x1Var4 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar3).setOnVideoSizeChangedListener(x1Var4);
        c cVar4 = this.f117995f;
        if (cVar4 == null) {
            o.o("player");
            throw null;
        }
        x1 x1Var5 = this.f117996g;
        if (x1Var5 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar4).f432422q = x1Var5;
        if (cVar4 == null) {
            o.o("player");
            throw null;
        }
        if (x1Var5 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar4).setOnInfoListener(x1Var5);
        c cVar5 = this.f117995f;
        if (cVar5 == null) {
            o.o("player");
            throw null;
        }
        x1 x1Var6 = this.f117996g;
        if (x1Var6 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar5).setOnCompletionListener(x1Var6);
        c cVar6 = this.f117995f;
        if (cVar6 == null) {
            o.o("player");
            throw null;
        }
        x1 x1Var7 = this.f117996g;
        if (x1Var7 == null) {
            o.o("playerListener");
            throw null;
        }
        ((f0) cVar6).setOnSeekCompleteListener(x1Var7);
        f(1);
    }

    @Override // b42.a
    public boolean isMute() {
        c cVar = this.f117995f;
        if (cVar != null) {
            return ((f0) cVar).f432407b;
        }
        o.o("player");
        throw null;
    }

    @Override // pp2.k4
    public boolean isPlaying() {
        return this.f118000n == 5;
    }

    public final boolean j() {
        int i16 = this.f118000n;
        return i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7;
    }

    public final boolean k() {
        switch (this.f118000n) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public final boolean l(int i16) {
        boolean z16;
        m2.j(getFTPPTag(), "playWithSource() source=" + i16 + ' ' + getProxyState() + ' ', null);
        if (!this.isViewFocused) {
            m2.j(getFTPPTag(), "playWithSource() return for isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        switch (this.f118000n) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                z16 = true;
                break;
            default:
                z16 = false;
                break;
        }
        if (!z16) {
            m2.j(getFTPPTag(), "playWithSource() return for currentState:" + this.f118000n, null);
            return false;
        }
        boolean zIsPlaying = isPlaying();
        if (zIsPlaying && i16 != -1) {
            m2.j(getFTPPTag(), "playWithSource() return for isPlaying:" + zIsPlaying, null);
            return false;
        }
        if (j()) {
            Surface surface = this.f117998i;
            if (surface != null) {
                if (!surface.isValid()) {
                    surface = null;
                }
                if (surface != null) {
                    m2.j(getFTPPTag(), "startInternal() " + getProxyState(), null);
                    g("startInternal");
                    setBgPrepareStatus(0);
                    aq2.a aVar = this.B;
                    if (aVar != null) {
                        aVar.c("start");
                    }
                    c cVar = this.f117995f;
                    if (cVar == null) {
                        o.o("player");
                        throw null;
                    }
                    ((f0) cVar).start();
                    f(5);
                    ha haVar = this.f118002p;
                    if (haVar != null) {
                        O(haVar);
                    }
                }
            }
        } else {
            if (!(this.f118000n == 3)) {
                M(0);
            }
        }
        c cVar2 = this.f117995f;
        if (cVar2 != null) {
            ((f0) cVar2).resumeDownload();
            return true;
        }
        o.o("player");
        throw null;
    }

    @Override // xm2.o9
    /* renamed from: m, reason: from getter */
    public boolean getF118006t() {
        return this.f118006t;
    }

    public final void p(String mediaId, String str, Integer num, int i16) {
        if (TextUtils.isEmpty(str)) {
            m2.s(getFTPPTag(), "replay_step3-1-1:prepareHls(), return for online url:" + str, null);
            return;
        }
        m2.j(getFTPPTag(), "replay_step3-2:prepareHls(),offsetSec:" + num + ", " + getProxyState() + ",url:" + str + ",decryptionKey:" + this.f118003q, null);
        TPVideoInfo.Builder builder = new TPVideoInfo.Builder();
        builder.fileId(mediaId);
        builder.downloadParam(new TPDownloadParamData(0));
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        o.g(mediaId, "mediaId");
        ((f0) cVar).f432414i = mediaId;
        c cVar2 = this.f117995f;
        if (cVar2 == null) {
            o.o("player");
            throw null;
        }
        ((f0) cVar2).setVideoInfo(builder.build());
        if (num != null) {
            int iIntValue = num.intValue();
            c cVar3 = this.f117995f;
            if (cVar3 == null) {
                o.o("player");
                throw null;
            }
            ((f0) cVar3).setPlayerOptionalParam(new TPOptionalParam().buildLong(100, iIntValue * 1000));
        }
        String str2 = this.f118003q;
        if (str2 != null) {
            c cVar4 = this.f117995f;
            if (cVar4 == null) {
                o.o("player");
                throw null;
            }
            ((f0) cVar4).setPlayerOptionalParam(new TPOptionalParam().buildQueueString(453, new String[]{str2}));
        }
        c cVar5 = this.f117995f;
        if (cVar5 == null) {
            o.o("player");
            throw null;
        }
        ((f0) cVar5).setDataSource(str);
        f(2);
        M(i16);
    }

    @Override // pp2.k4
    public boolean pause() {
        pa paVar;
        if (!k()) {
            m2.j(getFTPPTag(), "pause() return for state:" + this.f118000n, null);
            return false;
        }
        m2.j(getFTPPTag(), "pause()  " + getProxyState(), null);
        if (isPlaying()) {
            c cVar = this.f117995f;
            if (cVar == null) {
                o.o("player");
                throw null;
            }
            ((f0) cVar).pause();
            c cVar2 = this.f117995f;
            if (cVar2 == null) {
                o.o("player");
                throw null;
            }
            ((f0) cVar2).pauseDownload();
            f(6);
        } else {
            if ((this.f118000n == 3) && !this.isViewFocused) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                stop();
                m2.j(getFTPPTag(), "pause() preparing stop cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
            }
        }
        P();
        ha haVar = this.f118002p;
        if (haVar != null && (paVar = this.lifecycle) != null) {
            paVar.G(haVar.f424938d, this.F.a());
        }
        return true;
    }

    @Override // pp2.k4
    public boolean play() {
        m2.j(getFTPPTag(), "play()", null);
        return l(0);
    }

    @Override // xm2.o9
    public void setContextTag(int i16) {
        this.f118012z = i16;
    }

    @Override // pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        o.g(texture, "texture");
    }

    public final void setDecryptionKey(String key) {
        o.g(key, "key");
        m2.j(getFTPPTag(), "setDecryptionKey ".concat(key), null);
        this.f118003q = key;
    }

    @Override // xm2.o9
    public void setFinderVideoPlayTrace(aq2.a aVar) {
        this.B = aVar;
    }

    @Override // xm2.o9
    public void setFullScreenEnjoy(boolean z16) {
        this.H = z16;
    }

    @Override // pp2.k4
    public void setIMMVideoViewCallback(ma _callback) {
        o.g(_callback, "_callback");
        this.videoViewCallback = _callback;
    }

    public void setInterceptDetach(boolean z16) {
        b bVar = this.f117997h;
        if (bVar != null) {
            bVar.setInterceptDetach(z16);
        } else {
            o.o("textureView");
            throw null;
        }
    }

    @Override // xm2.o9
    public void setIsShouldPlayResume(boolean z16) {
        m2.j(getFTPPTag(), "setIsShouldPlayResume() " + z16 + ' ' + getProxyState(), null);
        this.isShouldPlayResume = z16;
    }

    @Override // xm2.o9
    public void setIsShowBasicControls(boolean z16) {
    }

    public final void setLifecycle(pa paVar) {
        this.lifecycle = paVar;
    }

    @Override // pp2.k4
    public void setLoop(boolean z16) {
        c cVar = this.f117995f;
        if (cVar != null) {
            ((f0) cVar).setLoopback(z16);
        } else {
            o.o("player");
            throw null;
        }
    }

    @Override // pp2.k4
    public void setMute(boolean z16) {
        c cVar = this.f117995f;
        if (cVar != null) {
            ((f0) cVar).setOutputMute(z16);
        } else {
            o.o("player");
            throw null;
        }
    }

    public final void setOnMuteListener(ia iaVar) {
        this.onMuteListener = iaVar;
    }

    public final void setOnPlayerStopListener(w1 w1Var) {
    }

    public final void setPlaySpeed(float f16) {
        FeedData feedData;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("setPlaySpeed: ratio = ");
        sb6.append(f16);
        sb6.append(", mediaId = ");
        ha haVar = this.f118002p;
        sb6.append(haVar != null ? haVar.f424937c : null);
        sb6.append(", feedId = ");
        ha haVar2 = this.f118002p;
        sb6.append(v.t((haVar2 == null || (feedData = haVar2.f424940f) == null) ? 0L : feedData.getFeedId()));
        m2.j(fTPPTag, sb6.toString(), null);
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        cVar.setPlaySpeedRatio(f16);
        this.playSpeedRatio = f16;
        pa paVar = this.lifecycle;
        if (paVar != null) {
            paVar.b(f16);
        }
    }

    public final void setPlaySpeedRatio(float f16) {
        this.playSpeedRatio = f16;
    }

    @Override // xm2.o9
    public void setPreloadedView(boolean z16) {
        this.isPreloadedView = z16;
    }

    public void setPreview(boolean z16) {
        this.f118006t = z16;
    }

    @Override // xm2.o9
    public void setScaleType(k1 scaleType) {
        o.g(scaleType, "scaleType");
        int iOrdinal = scaleType.ordinal();
        if (iOrdinal == 2) {
            b bVar = this.f117997h;
            if (bVar != null) {
                bVar.setScaleType(1);
                return;
            } else {
                o.o("textureView");
                throw null;
            }
        }
        if (iOrdinal == 3) {
            b bVar2 = this.f117997h;
            if (bVar2 != null) {
                bVar2.setScaleType(0);
                return;
            } else {
                o.o("textureView");
                throw null;
            }
        }
        if (iOrdinal != 4) {
            return;
        }
        b bVar3 = this.f117997h;
        if (bVar3 != null) {
            bVar3.setScaleType(3);
        } else {
            o.o("textureView");
            throw null;
        }
    }

    public final void setSeiInfoCallback(p pVar) {
        this.seiInfoCallback = pVar;
    }

    public final void setShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    public final void setStartCdn(boolean z16) {
    }

    @Override // xm2.o9
    public void setVideoMuteListener(ia muteListener) {
        o.g(muteListener, "muteListener");
        this.onMuteListener = muteListener;
    }

    @Override // xm2.o9
    public void setVideoPlayLifecycle(pa paVar) {
        this.lifecycle = paVar;
    }

    public final void setVideoViewCallback(h1 h1Var) {
        this.videoViewCallback = h1Var;
    }

    @Override // pp2.k4
    public void setVideoViewFocused(boolean z16) {
        m2.j(getFTPPTag(), "setVideoViewFocused " + z16 + ' ' + getProxyState(), null);
        this.isViewFocused = z16;
    }

    public final void setViewFocused(boolean z16) {
        this.isViewFocused = z16;
    }

    @Override // pp2.k4
    public void stop() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j(getFTPPTag(), "stop " + getProxyState(), null);
        if (!k()) {
            m2.j(getFTPPTag(), "stop return for isStartPlay onPlayerStopListener:null. " + getProxyState(), null);
        }
        pa paVar = this.lifecycle;
        if (paVar != null) {
            paVar.A(this.f118002p, this.F.a());
        }
        f(8);
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        cVar.stop();
        f(9);
        c cVar2 = this.f117995f;
        if (cVar2 == null) {
            o.o("player");
            throw null;
        }
        ((f0) cVar2).reset();
        f(1);
        b bVar = this.f117997h;
        if (bVar == null) {
            o.o("textureView");
            throw null;
        }
        MMThumbPlayerTextureView mMThumbPlayerTextureView = (MMThumbPlayerTextureView) bVar;
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "reset cropRect=" + mMThumbPlayerTextureView.f164566p, null);
        mMThumbPlayerTextureView.f164566p = new Rect();
        this.F.k();
        P();
        this.f118004r = true;
        this.f118001o = false;
        setBgPrepareStatus(0);
        m2.j(getFTPPTag(), "stop end time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    @Override // android.view.View
    public String toString() {
        return getFTPPTag();
    }

    @Override // xm2.o9
    public void u() {
    }

    @Override // xm2.o9
    public void v(s4 video, boolean z16, FeedData feedData) {
        q51 q51Var;
        o.g(video, "video");
        o.g(feedData, "feedData");
        aq2.a aVar = this.B;
        if (aVar != null) {
            aVar.c("setMediaInfo");
        }
        q04 q04VarE = video.e();
        String string = q04VarE.getString(0);
        String str = string == null ? "" : string;
        String string2 = video.e().getString(9);
        this.f118002p = new ha("", str, string2 == null ? "" : string2, q04VarE, video, feedData);
        String string3 = q04VarE.getString(9);
        String str2 = string3 != null ? string3 : "";
        String strValueOf = String.valueOf(hashCode());
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        int iHashCode = cVar.hashCode();
        boolean z17 = this.isViewFocused;
        float alpha = getAlpha();
        Surface surface = this.f117998i;
        Boolean boolValueOf = surface != null ? Boolean.valueOf(surface.isValid()) : null;
        int i16 = this.f118000n;
        int position = feedData.getPosition();
        String strT = v.t(feedData.getFeedId());
        String description = feedData.getDescription();
        String nickName = feedData.getNickName();
        this.f117993d = position + '.' + w.k(description, 0, 0, 3, null) + '.' + w.k(strValueOf, 0, 0, 3, null);
        m2.j(getFTPPTag(), "initFTPPTag pos:" + position + " mediaId:" + str2 + " feedId:" + strT + " nickName:" + nickName + " description:" + description + " viewFocus:" + z17 + "finderThumbPlayerProxyHashCode:" + strValueOf + " playerHashCode:" + iHashCode + " viewFocus:" + this.isViewFocused + " viewAlpha:" + alpha + " surfaceIsValid:" + boolValueOf + " playerState:" + i16, null);
        ha haVar = this.f118002p;
        o.d(haVar);
        Object obj = this.f117997h;
        if (obj == null) {
            o.o("textureView");
            throw null;
        }
        if (((View) obj).getParent() != null) {
            Object obj2 = this.f117997h;
            if (obj2 == null) {
                o.o("textureView");
                throw null;
            }
            removeView((View) obj2);
        }
        Size sizeG = z.g(haVar.f424939e.e(), this.H);
        v0 v0Var = (v0) n0.c(v0.class);
        Context context = getContext();
        o.f(context, "getContext(...)");
        oh5.o oVarDa = ((w8) v0Var).da(context, sizeG.getWidth(), sizeG.getHeight());
        int iIntValue = ((Number) oVarDa.f319916e).intValue();
        int iIntValue2 = ((Number) oVarDa.f319917f).intValue();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Object obj3 = this.f117997h;
        if (obj3 == null) {
            o.o("textureView");
            throw null;
        }
        addView((View) obj3, layoutParams);
        b bVar = this.f117997h;
        if (bVar == null) {
            o.o("textureView");
            throw null;
        }
        ((MMThumbPlayerTextureView) bVar).m(iIntValue, iIntValue2);
        q04 q04Var = haVar.f424938d;
        if (q04Var != null && (q51Var = (q51) q04Var.getCustom(34)) != null) {
            b bVar2 = this.f117997h;
            if (bVar2 == null) {
                o.o("textureView");
                throw null;
            }
            bVar2.setCropRect(new Rect((int) q51Var.getFloat(0), (int) q51Var.getFloat(1), (int) q51Var.getFloat(2), (int) q51Var.getFloat(3)));
            b bVar3 = this.f117997h;
            if (bVar3 == null) {
                o.o("textureView");
                throw null;
            }
            float f16 = q04Var.getFloat(4);
            float f17 = q04Var.getFloat(5);
            MMThumbPlayerTextureView mMThumbPlayerTextureView = (MMThumbPlayerTextureView) bVar3;
            mMThumbPlayerTextureView.f164564n = f16;
            mMThumbPlayerTextureView.f164565o = f17;
        }
        m2.j(getFTPPTag(), "initTextureView(), containerWidth:" + iIntValue + " containerHeight:" + iIntValue2 + ' ' + getProxyState(), null);
        this.F.k();
        b74.a aVar2 = this.F;
        ha haVar2 = this.f118002p;
        o.d(haVar2);
        String mediaId = haVar2.f424937c;
        aVar2.getClass();
        o.g(mediaId, "mediaId");
        aVar2.f12940d = mediaId;
        this.F.h();
    }

    @Override // pp2.k4
    public boolean w(double d16, boolean z16, int i16) {
        if (!k() || !j()) {
            return false;
        }
        m2.j(getFTPPTag(), "seekTo " + d16 + ' ' + z16, null);
        c cVar = this.f117995f;
        if (cVar == null) {
            o.o("player");
            throw null;
        }
        ((f0) cVar).seekTo(fi5.d.a(d16 * 1000), i16);
        if (!z16) {
            return true;
        }
        play();
        return true;
    }

    @Override // pp2.k4
    /* renamed from: x, reason: from getter */
    public boolean getF118001o() {
        return this.f118001o;
    }

    @Override // xm2.o9
    public int z() {
        m2.j(getFTPPTag(), "pauseWithCancel " + getProxyState(), null);
        this.F.g();
        pause();
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveThumbPlayerProxy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f117993d = "FTPP.FinderLiveThumbPlayerProxy";
        a20 a20Var = a20.f118939a;
        this.f117994e = ((Number) ((g) ((n) a20.I2).getValue()).p()).intValue() == 1 && ((Boolean) ((n) a20.B).getValue()).booleanValue();
        this.f118004r = true;
        this.f118010x = new q3(Looper.getMainLooper());
        this.f118012z = -1;
        this.A = new d(new f(this).b());
        new AtomicBoolean(true);
        this.F = new b74.a();
        this.playSpeedRatio = 1.0f;
        i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveThumbPlayerProxy(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f117993d = "FTPP.FinderLiveThumbPlayerProxy";
        a20 a20Var = a20.f118939a;
        this.f117994e = ((Number) ((g) ((n) a20.I2).getValue()).p()).intValue() == 1 && ((Boolean) ((n) a20.B).getValue()).booleanValue();
        this.f118004r = true;
        this.f118010x = new q3(Looper.getMainLooper());
        this.f118012z = -1;
        this.A = new d(new f(this).b());
        new AtomicBoolean(true);
        this.F = new b74.a();
        this.playSpeedRatio = 1.0f;
        i();
    }
}
