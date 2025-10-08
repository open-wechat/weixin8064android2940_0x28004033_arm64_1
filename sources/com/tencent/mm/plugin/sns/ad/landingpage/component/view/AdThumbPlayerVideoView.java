package com.tencent.mm.plugin.sns.ad.landingpage.component.view;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.MMTextureView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.j8;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.s3;
import com.tencent.mm.pluginsdk.ui.tools.t3;
import com.tencent.mm.pluginsdk.ui.tools.v3;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import d74.d;
import di5.l;
import eo.h;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import ks3.e;
import ks3.f;
import ks3.n;
import ks3.o;
import ks3.p;
import ks3.q;
import ks3.r;
import ks3.s;
import ks3.t;
import ks3.w;
import q64.a;
import t64.k;
import t64.u;
import y64.c;
import y64.f0;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005XCJYZB'\b\u0007\u0012\u0006\u0010R\u001a\u00020Q\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010S\u0012\b\b\u0002\u0010U\u001a\u00020\u001e\u00a2\u0006\u0004\bV\u0010WJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004H\u0016J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0012\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0004H\u0016J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0004H\u0016J\b\u0010(\u001a\u00020\u0015H\u0016J\b\u0010*\u001a\u00020)H\u0016J\u0010\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0004H\u0016J\u0010\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0004H\u0016R\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010>\u001a\u0002062\u0006\u00107\u001a\u0002068\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010B\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b?\u00100\u001a\u0004\b@\u00102\"\u0004\bA\u00104R$\u0010D\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010K\u001a\u0004\u0018\u00010J2\b\u00107\u001a\u0004\u0018\u00010J8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P\u00a8\u0006["}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/landingpage/component/view/AdThumbPlayerVideoView;", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTextureView;", "Lcom/tencent/mm/pluginsdk/ui/tools/w3;", "Ld74/d;", "", "autoFixRotation", "Loh5/f0;", "setAutoFixRotation", "Lcom/tencent/mm/pluginsdk/ui/tools/v3;", "callback", "setOneTimeVideoTextureUpdateCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/t3;", "setOnSeekCompleteCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/s3;", "setOnInfoCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/u3;", "setOnSurfaceCallback", "", ConstantsKinda.INTENT_LITEAPP_PATH, "setVideoPath", "getVideoPath", "", "getPlayerBufferedDurationMs", "Lt64/u;", "downloader", "setResourceDownloader", "loop", "setLoop", "Lcom/tencent/mm/pluginsdk/ui/tools/r3;", "setVideoCallback", "", "getCurrentPosition", "getDuration", "Landroid/graphics/Bitmap;", "bmp", "setThumb", "forceScale", "setForceScaleFullScreen", "isTrue", "setPlayProgressCallback", "getLastSurfaceUpdateTime", "", "getLastProgresstime", "mute", "setMute", "enableDolby", "setDolbyEnable", "D", "Z", "getNeedReuseSurface", "()Z", "setNeedReuseSurface", "(Z)V", "needReuseSurface", "Lcom/tencent/mm/pluginsdk/ui/k1;", "value", "F", "Lcom/tencent/mm/pluginsdk/ui/k1;", "getScaleType", "()Lcom/tencent/mm/pluginsdk/ui/k1;", "setScaleType", "(Lcom/tencent/mm/pluginsdk/ui/k1;)V", "scaleType", "H", "c", "setOnlineVideo", "isOnlineVideo", "Lks3/e;", "loopStartCallback", "Lks3/e;", "getLoopStartCallback", "()Lks3/e;", "setLoopStartCallback", "(Lks3/e;)V", "Lks3/f;", "progressListener", "Lks3/f;", "getProgressListener", "()Lks3/f;", "setProgressListener", "(Lks3/f;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ks3/d", "ks3/n", "ks3/o", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdThumbPlayerVideoView extends MMTextureView implements w3, d {
    public static final /* synthetic */ int I = 0;
    public boolean A;
    public boolean B;
    public int C;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean needReuseSurface;
    public q2 E;

    /* renamed from: F, reason: from kotlin metadata */
    public k1 scaleType;
    public final CopyOnWriteArrayList G;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean isOnlineVideo;

    /* renamed from: h */
    public final String f153294h;

    /* renamed from: i */
    public c f153295i;

    /* renamed from: m */
    public String f153296m;

    /* renamed from: n */
    public boolean f153297n;

    /* renamed from: o */
    public Double f153298o;

    /* renamed from: p */
    public final n f153299p;

    /* renamed from: q */
    public final ks3.d f153300q;

    /* renamed from: r */
    public final o f153301r;

    /* renamed from: s */
    public boolean f153302s;

    /* renamed from: t */
    public long f153303t;

    /* renamed from: u */
    public int f153304u;

    /* renamed from: v */
    public final j8 f153305v;

    /* renamed from: w */
    public int f153306w;

    /* renamed from: x */
    public int f153307x;

    /* renamed from: y */
    public Runnable f153308y;

    /* renamed from: z */
    public boolean f153309z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdThumbPlayerVideoView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private static /* synthetic */ void getState$annotations() {
        SnsMethodCalculate.markStartTimeMs("getState$annotations", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("getState$annotations", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public static final /* synthetic */ ks3.d k(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$getCallbacks$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        ks3.d dVar = adThumbPlayerVideoView.f153300q;
        SnsMethodCalculate.markEndTimeMs("access$getCallbacks$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return dVar;
    }

    public static final /* synthetic */ Runnable l(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$getDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        Runnable runnable = adThumbPlayerVideoView.f153308y;
        SnsMethodCalculate.markEndTimeMs("access$getDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return runnable;
    }

    public static final /* synthetic */ boolean m(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$getShouldPlayAfterSeek$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = adThumbPlayerVideoView.f153297n;
        SnsMethodCalculate.markEndTimeMs("access$getShouldPlayAfterSeek$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    public static final /* synthetic */ String n(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        String str = adThumbPlayerVideoView.f153294h;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return str;
    }

    public static final /* synthetic */ void o(AdThumbPlayerVideoView adThumbPlayerVideoView, l lVar) {
        SnsMethodCalculate.markStartTimeMs("access$report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.r(lVar);
        SnsMethodCalculate.markEndTimeMs("access$report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        String str = "seekTo: time=" + d16 + ", afterSeekPlay=" + z16 + ", isPrepared=" + e();
        String str2 = this.f153294h;
        m2.j(str2, str, null);
        this.f153297n = z16;
        o oVar = this.f153301r;
        oVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        Surface surface = oVar.f293987e;
        SnsMethodCalculate.markEndTimeMs("getSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        if (surface == null) {
            this.f153298o = Double.valueOf(d16);
            m2.s(str2, "surface is not ready, post execute seek operation", null);
            SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        this.f153298o = null;
        boolean z17 = x8.f182599a;
        this.f153303t = System.currentTimeMillis();
        int currentPosition = getCurrentPosition();
        c cVar = this.f153295i;
        if (cVar != null) {
            ((f0) cVar).seekTo((int) d16, z16 ? 3 : 1);
        }
        r(new r(currentPosition, d16));
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean b(Context context, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        start();
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return true;
    }

    @Override // d74.d
    /* renamed from: c */
    public boolean getIsOnlineVideo() {
        SnsMethodCalculate.markStartTimeMs("isOnlineVideo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = this.isOnlineVideo;
        SnsMethodCalculate.markEndTimeMs("isOnlineVideo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    @Override // d74.d
    public void d(c74.d reporter) {
        SnsMethodCalculate.markStartTimeMs("addReporter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        this.G.addIfAbsent(reporter);
        SnsMethodCalculate.markEndTimeMs("addReporter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("isPrepared", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        int i16 = this.f153304u;
        boolean z16 = i16 == 4 || i16 == 5 || i16 == 6;
        SnsMethodCalculate.markEndTimeMs("isPrepared", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        a(d16, false);
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void g() {
        SnsMethodCalculate.markStartTimeMs("clearReporters", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        this.G.clear();
        SnsMethodCalculate.markEndTimeMs("clearReporters", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        c cVar = this.f153295i;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return 0;
        }
        int currentPositionMs = (int) ((f0) cVar).getCurrentPositionMs();
        SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return currentPositionMs;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        SnsMethodCalculate.markStartTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        c cVar = this.f153295i;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return 0;
        }
        int durationMs = (int) ((f0) cVar).getDurationMs();
        SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return durationMs;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        SnsMethodCalculate.markStartTimeMs("getLastProgresstime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("getLastProgresstime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return 0.0d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public long getLastSurfaceUpdateTime() {
        SnsMethodCalculate.markStartTimeMs("getLastSurfaceUpdateTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        o oVar = this.f153301r;
        oVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getSurfaceUpdateTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        long j16 = oVar.f293986d;
        SnsMethodCalculate.markEndTimeMs("getSurfaceUpdateTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        SnsMethodCalculate.markEndTimeMs("getLastSurfaceUpdateTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return j16;
    }

    public final e getLoopStartCallback() {
        SnsMethodCalculate.markStartTimeMs("getLoopStartCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("getLoopStartCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return null;
    }

    public final boolean getNeedReuseSurface() {
        SnsMethodCalculate.markStartTimeMs("getNeedReuseSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = this.needReuseSurface;
        SnsMethodCalculate.markEndTimeMs("getNeedReuseSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    public final long getPlayerBufferedDurationMs() {
        SnsMethodCalculate.markStartTimeMs("getPlayerBufferedDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        c cVar = this.f153295i;
        long playerBufferedDurationMs = cVar != null ? ((f0) cVar).getPlayerBufferedDurationMs() : 0L;
        SnsMethodCalculate.markEndTimeMs("getPlayerBufferedDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return playerBufferedDurationMs;
    }

    public final f getProgressListener() {
        SnsMethodCalculate.markStartTimeMs("getProgressListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("getProgressListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return null;
    }

    @Override // d74.d
    public k1 getScaleType() {
        SnsMethodCalculate.markStartTimeMs("getScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        k1 k1Var = this.scaleType;
        SnsMethodCalculate.markEndTimeMs("getScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return k1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /* renamed from: getVideoPath */
    public String getF164603m() {
        SnsMethodCalculate.markStartTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        String str = this.f153296m;
        SnsMethodCalculate.markEndTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return str;
    }

    @Override // d74.d
    /* renamed from: getVideoSpeedRatio */
    public /* bridge */ /* synthetic */ float getF() {
        return 1.0f;
    }

    @Override // d74.d
    public boolean isInitialized() {
        SnsMethodCalculate.markStartTimeMs("isInitialized", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = this.f153295i != null;
        SnsMethodCalculate.markEndTimeMs("isInitialized", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    @Override // d74.d
    /* renamed from: isMuted */
    public boolean getF164616z() {
        SnsMethodCalculate.markStartTimeMs("isMuted", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = this.f153309z;
        SnsMethodCalculate.markEndTimeMs("isMuted", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = this.f153304u == 5;
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "onDetach()", null);
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = "onMeasure"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r10.f153307x
            r3 = 1
            if (r2 == 0) goto Lc8
            int r2 = r10.f153306w
            if (r2 != 0) goto L13
            goto Lc8
        L13:
            int r11 = android.view.View.getDefaultSize(r3, r11)
            int r12 = android.view.View.getDefaultSize(r3, r12)
            int r2 = r10.f153307x
            int r4 = r10.f153306w
            com.tencent.mm.pluginsdk.ui.tools.j8 r5 = r10.f153305v
            r5.a(r11, r12, r2, r4)
            int r2 = r5.f181289g
            int r4 = r5.f181290h
            java.lang.String r5 = "rotateVideoSurface"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            boolean r5 = r10.B
            if (r5 == 0) goto Lc1
            java.lang.String r5 = "tryFixRotate"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            android.util.Size r6 = new android.util.Size
            r6.<init>(r2, r4)
            int r7 = r10.C
            r8 = 90
            if (r7 == r8) goto L4a
            r8 = 270(0x10e, float:3.78E-43)
            if (r7 != r8) goto Lb2
        L4a:
            float r4 = (float) r4
            float r2 = (float) r2
            float r6 = r4 / r2
            if (r11 <= r12) goto L5a
            android.util.Size r11 = new android.util.Size
            float r4 = r4 * r6
            int r12 = (int) r4
            float r2 = r2 * r6
            int r2 = (int) r2
            r11.<init>(r12, r2)
            goto L63
        L5a:
            android.util.Size r11 = new android.util.Size
            float r4 = r4 / r6
            int r12 = (int) r4
            float r2 = r2 / r6
            int r2 = (int) r2
            r11.<init>(r12, r2)
        L63:
            android.graphics.Matrix r12 = new android.graphics.Matrix
            r12.<init>()
            android.graphics.Matrix r2 = r10.getMatrix()
            r12.set(r2)
            int r2 = r11.getWidth()
            float r2 = (float) r2
            r4 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r4
            int r7 = r11.getHeight()
            float r7 = (float) r7
            float r7 = r7 / r4
            float r4 = r10.getScaleX()
            r8 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            r9 = 0
            if (r4 != 0) goto L8a
            r4 = r3
            goto L8b
        L8a:
            r4 = r9
        L8b:
            if (r4 == 0) goto L98
            float r4 = r10.getScaleY()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L96
            r9 = r3
        L96:
            if (r9 != 0) goto La3
        L98:
            float r4 = r10.getScaleX()
            float r8 = r10.getScaleY()
            r12.setScale(r4, r8, r2, r7)
        La3:
            int r4 = r10.C
            float r4 = (float) r4
            r12.postRotate(r4, r2, r7)
            float r3 = (float) r3
            float r3 = r3 / r6
            r12.postScale(r6, r3, r2, r7)
            r10.setTransform(r12)
            r6 = r11
        Lb2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            int r11 = r6.getWidth()
            int r12 = r6.getHeight()
            r10.setMeasuredDimension(r11, r12)
            goto Lc4
        Lc1:
            r10.setMeasuredDimension(r2, r4)
        Lc4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        Lc8:
            r10.setMeasuredDimension(r3, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView.onMeasure(int, int):void");
    }

    public final c p() {
        SnsMethodCalculate.markStartTimeMs("createPlayer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        boolean z16 = false;
        if (!(this.f153295i == null)) {
            IllegalStateException illegalStateException = new IllegalStateException("Previous player instance hasn't been released".toString());
            SnsMethodCalculate.markEndTimeMs("createPlayer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            throw illegalStateException;
        }
        ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_disable_tp_free_run, false);
        Context applicationContext = getContext().getApplicationContext();
        kotlin.jvm.internal.o.f(applicationContext, "getApplicationContext(...)");
        f0 f0Var = new f0(applicationContext, null);
        n nVar = this.f153299p;
        f0Var.f432422q = nVar;
        f0Var.setOnErrorListener(nVar);
        f0Var.setOnPreparedListener(nVar);
        f0Var.setOnCompletionListener(nVar);
        f0Var.setOnVideoSizeChangedListener(nVar);
        f0Var.setOnSeekCompleteListener(nVar);
        f0Var.setOnInfoListener(nVar);
        f0Var.setOutputMute(this.f153309z);
        f0Var.setLoopback(this.A);
        SnsMethodCalculate.markStartTimeMs("isEnableSharpen", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Companion");
        if (h.b(32)) {
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_video_android_t_use_sharpen, 1) == 1) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isEnableSharpen", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Companion");
        if (z16) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildInt(451, 1));
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildString(452, "assets/shaders"));
        }
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(147, a.f333486c));
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, a.f333487d));
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(148, a.f333488e));
        m2.j(this.f153294h, "created a new player instance: " + f0Var, null);
        SnsMethodCalculate.markEndTimeMs("createPlayer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return f0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "pause(): player=" + this.f153295i, null);
        c cVar = this.f153295i;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        this.f153297n = false;
        if (cVar != null) {
            ((f0) cVar).pause();
        }
        this.f153304u = 6;
        r(p.f293991d);
        u();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void prepare() {
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "prepare(): videoPath=" + this.f153296m, null);
        c cVar = this.f153295i;
        if (cVar != null) {
            ((f0) cVar).prepareAsync();
        }
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void q() {
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        String str = this.f153294h;
        m2.j(str, "release", null);
        c cVar = this.f153295i;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        o oVar = this.f153301r;
        oVar.getClass();
        SnsMethodCalculate.markStartTimeMs("releaseSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        AdThumbPlayerVideoView adThumbPlayerVideoView = oVar.f293990h;
        if (adThumbPlayerVideoView.getNeedReuseSurface() && oVar.f293987e != null) {
            oVar.f293989g = true;
            SnsMethodCalculate.markStartTimeMs("access$getPlayer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            c cVar2 = adThumbPlayerVideoView.f153295i;
            SnsMethodCalculate.markEndTimeMs("access$getPlayer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            if (cVar2 != null) {
                ((f0) cVar2).setSurface(null);
            }
            Surface surface = oVar.f293987e;
            if (surface != null) {
                surface.release();
            }
            adThumbPlayerVideoView.h();
            oVar.f293987e = null;
            oVar.f293988f = null;
        }
        SnsMethodCalculate.markEndTimeMs("releaseSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        Runnable runnable = this.f153308y;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f153308y = null;
        }
        this.f153302s = false;
        this.f153295i = null;
        setOnlineVideo(false);
        this.f153304u = 11;
        u();
        g();
        v.N(str + "_release", new q(cVar, this));
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void r(l lVar) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            lVar.invoke(it.next());
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void s() {
        SnsMethodCalculate.markStartTimeMs("setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (((RelativeLayout.LayoutParams) layoutParams).getRule(13) == -1) {
                SnsMethodCalculate.markEndTimeMs("setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
                return;
            }
            ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        } else {
            if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
                SnsMethodCalculate.markEndTimeMs("setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
                return;
            }
            ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
        }
        requestLayout();
        SnsMethodCalculate.markEndTimeMs("setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void setAutoFixRotation(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setAutoFixRotation", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        this.B = z16;
        SnsMethodCalculate.markEndTimeMs("setAutoFixRotation", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void setDolbyEnable(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setDolbyEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("setDolbyEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public void setForceScaleFullScreen(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setForceScaleFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        this.f153305v.f181283a = z16;
        requestLayout();
        SnsMethodCalculate.markEndTimeMs("setForceScaleFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setLoop", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "setLoop(" + z16 + ')', null);
        this.A = z16;
        c cVar = this.f153295i;
        if (cVar != null) {
            ((f0) cVar).setLoopback(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setLoop", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void setLoopStartCallback(e eVar) {
        SnsMethodCalculate.markStartTimeMs("setLoopStartCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("setLoopStartCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "setMute(" + z16 + ')', null);
        this.f153309z = z16;
        c cVar = this.f153295i;
        if (cVar != null) {
            ((f0) cVar).setOutputMute(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void setNeedReuseSurface(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedReuseSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        this.needReuseSurface = z16;
        SnsMethodCalculate.markEndTimeMs("setNeedReuseSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
        SnsMethodCalculate.markStartTimeMs("setOnInfoCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        ks3.d dVar = this.f153300q;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        dVar.f293971a = s3Var;
        SnsMethodCalculate.markEndTimeMs("setInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        SnsMethodCalculate.markEndTimeMs("setOnInfoCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
        SnsMethodCalculate.markStartTimeMs("setOnSeekCompleteCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        ks3.d dVar = this.f153300q;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setSeekCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        dVar.f293975e = t3Var;
        SnsMethodCalculate.markEndTimeMs("setSeekCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        SnsMethodCalculate.markEndTimeMs("setOnSeekCompleteCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0023  */
    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setOnSurfaceCallback(com.tencent.mm.pluginsdk.ui.tools.u3 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "setOnSurfaceCallback"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r7 == 0) goto L2c
            ks3.o r2 = r6.f153301r
            r2.getClass()
            java.lang.String r3 = "isSurfaceAvailable"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            android.view.Surface r2 = r2.f293987e
            if (r2 == 0) goto L23
            boolean r2 = r2.isValid()
            r5 = 1
            if (r2 != r5) goto L23
            goto L24
        L23:
            r5 = 0
        L24:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            if (r5 == 0) goto L2c
            r7.l()
        L2c:
            ks3.d r7 = r6.f153300q
            r7.getClass()
            java.lang.String r7 = "setSurface"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView.setOnSurfaceCallback(com.tencent.mm.pluginsdk.ui.tools.u3):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
        SnsMethodCalculate.markStartTimeMs("setOneTimeVideoTextureUpdateCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        this.f153302s = false;
        ks3.d dVar = this.f153300q;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        dVar.f293972b = v3Var;
        SnsMethodCalculate.markEndTimeMs("setFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        SnsMethodCalculate.markEndTimeMs("setOneTimeVideoTextureUpdateCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void setOnlineVideo(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setOnlineVideo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        this.isOnlineVideo = z16;
        SnsMethodCalculate.markEndTimeMs("setOnlineVideo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPlayProgressCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("setPlayProgressCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void setProgressListener(f fVar) {
        SnsMethodCalculate.markStartTimeMs("setProgressListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        u();
        SnsMethodCalculate.markEndTimeMs("setProgressListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void setResourceDownloader(u downloader) {
        SnsMethodCalculate.markStartTimeMs("setResourceDownloader", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        kotlin.jvm.internal.o.g(downloader, "downloader");
        setOnlineVideo(true);
        this.f153296m = null;
        if (this.f153295i == null) {
            this.f153295i = p();
        }
        m2.j(this.f153294h, "setResourceDownloader: downloader=" + downloader, null);
        c cVar = this.f153295i;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("setResourceDownloader", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        k kVar = (k) downloader;
        this.f153296m = kVar.n();
        f0 f0Var = (f0) cVar;
        f0Var.setVideoInfo(new TPVideoInfo.Builder().fileId(kVar.f()).downloadParam(new TPDownloadParamData(11)).build());
        f0Var.enableTPAssetResourceLoader(new t64.l(downloader));
        String strF = kVar.f();
        kotlin.jvm.internal.o.d(strF);
        f0Var.f432414i = strF;
        f0Var.setDataSource("http://127.0.0.1:1234/mock_url");
        this.f153304u = 3;
        r(new s(this));
        SnsMethodCalculate.markEndTimeMs("setResourceDownloader", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public void setScaleType(k1 value) {
        SnsMethodCalculate.markStartTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        kotlin.jvm.internal.o.g(value, "value");
        this.scaleType = value;
        if (this.f153305v.d(value)) {
            requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.s(this.f153294h, "setThumb but not support", null);
        SnsMethodCalculate.markEndTimeMs("setThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        SnsMethodCalculate.markStartTimeMs("setVideoCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        ks3.d dVar = this.f153300q;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setVideo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        dVar.f293974d = r3Var;
        SnsMethodCalculate.markEndTimeMs("setVideo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        SnsMethodCalculate.markEndTimeMs("setVideoCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        String str2 = this.f153294h;
        m2.j(str2, "setVideoPath: " + str, null);
        this.f153296m = str;
        setOnlineVideo(false);
        if (str == null) {
            m2.s(str2, "null video path", null);
            SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        if (this.f153295i == null) {
            this.f153295i = p();
        }
        c cVar = this.f153295i;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        f0 f0Var = (f0) cVar;
        f0Var.setDataSource(w6.i(str, false));
        f0Var.enableTPAssetResourceLoader(null);
        f0Var.prepareAsync();
        this.f153304u = 3;
        r(new t(str));
        SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    @Override // d74.d
    public /* bridge */ /* synthetic */ void setVideoSpeedRatio(float f16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "start(), videPath=" + this.f153296m, null);
        c cVar = this.f153295i;
        if (cVar != null) {
            ((f0) cVar).start();
        }
        c cVar2 = this.f153295i;
        if (cVar2 != null) {
            ((f0) cVar2).resumeDownload();
        }
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        for (Object obj : this.G) {
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$start$1");
            c74.d report = (c74.d) obj;
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$start$1");
            kotlin.jvm.internal.o.g(report, "$this$report");
            report.onStart();
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$start$1");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$start$1");
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        t();
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "stop()", null);
        this.f153304u = 8;
        c cVar = this.f153295i;
        if (cVar != null) {
            cVar.stop();
        }
        c cVar2 = this.f153295i;
        if (cVar2 != null) {
            ((f0) cVar2).reset();
        }
        this.f153305v.c();
        r(w.f294001d);
        q();
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void t() {
        SnsMethodCalculate.markStartTimeMs("startProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        q2 q2Var = this.E;
        boolean z16 = q2Var != null && q2Var.a();
        m2.j(this.f153294h, "startProgress: isActive=" + z16, null);
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("startProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            return;
        }
        q2 q2Var2 = this.E;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        h2 h2Var = h2.f293122d;
        o0 o0Var = p1.f293214a;
        this.E = kotlinx.coroutines.l.d(h2Var, b0.f293133a, null, new ks3.v(this, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("startProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    public final void u() {
        SnsMethodCalculate.markStartTimeMs("stopProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(this.f153294h, "stopProgress", null);
        q2 q2Var = this.E;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.E = null;
        SnsMethodCalculate.markEndTimeMs("stopProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdThumbPlayerVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public /* synthetic */ AdThumbPlayerVideoView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdThumbPlayerVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f153294h = "MicroMsg.AdThumbPlayerVideoView@" + hashCode();
        this.f153299p = new n(this);
        this.f153300q = new ks3.d();
        o oVar = new o(this);
        this.f153301r = oVar;
        this.f153304u = 1;
        this.f153305v = new j8();
        this.scaleType = k1.DEFAULT;
        this.G = new CopyOnWriteArrayList();
        setOpaque(true);
        setSurfaceTextureListener(oVar);
    }
}
