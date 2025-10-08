package com.tencent.mm.plugin.thumbplayer.view;

import a74.h;
import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bv4.n0;
import c74.w;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.j8;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.s3;
import com.tencent.mm.pluginsdk.ui.tools.t3;
import com.tencent.mm.pluginsdk.ui.tools.v3;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.repairer.config.fundation.RepairerConfigVideoAudioLimitMute;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import d74.d;
import d74.g0;
import d74.h0;
import d74.i0;
import d74.j0;
import d74.k0;
import d74.l0;
import d74.m0;
import d74.r0;
import d74.s0;
import d74.x;
import d74.y;
import d74.z;
import di5.l;
import i90.p0;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import na0.q;
import oy1.e;
import t64.k;
import t64.u;
import up3.t;
import y64.c;
import y64.f0;
import z64.b;

@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005ZEL[\\B'\b\u0007\u0012\u0006\u0010T\u001a\u00020S\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010U\u0012\b\b\u0002\u0010W\u001a\u00020\b\u00a2\u0006\u0004\bX\u0010YJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0014\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000bH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u0012\u0010!\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u0012\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u000bH\u0016J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u000bH\u0016J\b\u0010,\u001a\u00020+H\u0016J\b\u0010.\u001a\u00020-H\u0016J\u0010\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u000bH\u0016J\u0010\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0016J\b\u00104\u001a\u000201H\u0016R*\u0010=\u001a\u0002052\u0006\u00106\u001a\u0002058\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010M\u001a\u0004\u0018\u00010L2\b\u00106\u001a\u0004\u0018\u00010L8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R\u00a8\u0006]"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/ThumbPlayerSurfaceView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/pluginsdk/ui/tools/w3;", "Ld74/d;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "setMuteWithAudioCheck", "", "visibility", "setVisibility", "", "autoFixRotation", "setAutoFixRotation", "Lcom/tencent/mm/pluginsdk/ui/tools/v3;", "callback", "setOneTimeVideoTextureUpdateCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/t3;", "setOnSeekCompleteCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/s3;", "setOnInfoCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/u3;", "setOnSurfaceCallback", "setVideoPath", "getVideoPath", "Lt64/u;", "downloader", "setResourceDownloader", "enableDolby", "setDolbyEnable", "loop", "setLoop", "Lcom/tencent/mm/pluginsdk/ui/tools/r3;", "setVideoCallback", "getCurrentPosition", "getDuration", "Landroid/graphics/Bitmap;", "bmp", "setThumb", "forceScale", "setForceScaleFullScreen", "isTrue", "setPlayProgressCallback", "", "getLastSurfaceUpdateTime", "", "getLastProgresstime", "mute", "setMute", "", "speedRatio", "setVideoSpeedRatio", "getVideoSpeedRatio", "Lcom/tencent/mm/pluginsdk/ui/k1;", "value", "D", "Lcom/tencent/mm/pluginsdk/ui/k1;", "getScaleType", "()Lcom/tencent/mm/pluginsdk/ui/k1;", "setScaleType", "(Lcom/tencent/mm/pluginsdk/ui/k1;)V", "scaleType", "F", "Z", "c", "()Z", "setOnlineVideo", "(Z)V", "isOnlineVideo", "Ld74/y;", "loopStartCallback", "Ld74/y;", "getLoopStartCallback", "()Ld74/y;", "setLoopStartCallback", "(Ld74/y;)V", "Ld74/z;", "progressListener", "Ld74/z;", "getProgressListener", "()Ld74/z;", "setProgressListener", "(Ld74/z;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "d74/x", "d74/g0", "d74/h0", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ThumbPlayerSurfaceView extends FrameLayout implements w3, d {
    public static final /* synthetic */ int G = 0;
    public Bitmap A;
    public float B;
    public q2 C;

    /* renamed from: D, reason: from kotlin metadata */
    public k1 scaleType;
    public final CopyOnWriteArrayList E;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isOnlineVideo;

    /* renamed from: d */
    public final String f164580d;

    /* renamed from: e */
    public c f164581e;

    /* renamed from: f */
    public String f164582f;

    /* renamed from: g */
    public boolean f164583g;

    /* renamed from: h */
    public Double f164584h;

    /* renamed from: i */
    public final g0 f164585i;

    /* renamed from: m */
    public final x f164586m;

    /* renamed from: n */
    public final h0 f164587n;

    /* renamed from: o */
    public boolean f164588o;

    /* renamed from: p */
    public long f164589p;

    /* renamed from: q */
    public final h f164590q;

    /* renamed from: r */
    public final MMSurfaceViewRender f164591r;

    /* renamed from: s */
    public final HashMap f164592s;

    /* renamed from: t */
    public int f164593t;

    /* renamed from: u */
    public final j8 f164594u;

    /* renamed from: v */
    public int f164595v;

    /* renamed from: w */
    public int f164596w;

    /* renamed from: x */
    public Runnable f164597x;

    /* renamed from: y */
    public boolean f164598y;

    /* renamed from: z */
    public boolean f164599z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThumbPlayerSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private static /* synthetic */ void getState$annotations() {
    }

    private final void setMuteWithAudioCheck(String str) {
        boolean z16 = qy1.d.g().c(new RepairerConfigVideoAudioLimitMute()) == 1;
        if (str == null || i(str) || !z16) {
            return;
        }
        m2.j(this.f164580d, "set mute, audio not supported, path = ".concat(str), null);
        setMute(true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) {
        String str = "seekTo: time=" + d16 + ", afterSeekPlay=" + z16 + ", isPrepared=" + e();
        String str2 = this.f164580d;
        m2.j(str2, str, null);
        this.f164583g = z16;
        if (this.f164587n.f208596e == null) {
            this.f164584h = Double.valueOf(d16);
            m2.s(str2, "surface is not ready, post execute seek operation", null);
            return;
        }
        this.f164584h = null;
        boolean z17 = x8.f182599a;
        this.f164589p = System.currentTimeMillis();
        int currentPosition = getCurrentPosition();
        c cVar = this.f164581e;
        if (cVar != null) {
            ((f0) cVar).seekTo((int) d16, z16 ? 3 : 1);
        }
        k(new l0(currentPosition, d16));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean b(Context context, boolean z16) {
        start();
        return true;
    }

    @Override // d74.d
    /* renamed from: c, reason: from getter */
    public boolean getIsOnlineVideo() {
        return this.isOnlineVideo;
    }

    @Override // d74.d
    public void d(c74.d reporter) {
        o.g(reporter, "reporter");
        this.E.addIfAbsent(reporter);
    }

    @Override // d74.d
    public boolean e() {
        int i16 = this.f164593t;
        return i16 == 4 || i16 == 5 || i16 == 6;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        a(d16, false);
    }

    @Override // d74.d
    public void g() {
        this.E.clear();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        c cVar = this.f164581e;
        if (cVar != null) {
            return (int) ((f0) cVar).getCurrentPositionMs();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        c cVar = this.f164581e;
        if (cVar != null) {
            return (int) ((f0) cVar).getDurationMs();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        return 0.0d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public long getLastSurfaceUpdateTime() {
        return this.f164587n.f208595d;
    }

    public final y getLoopStartCallback() {
        return null;
    }

    public final z getProgressListener() {
        return null;
    }

    @Override // d74.d
    public k1 getScaleType() {
        return this.scaleType;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /* renamed from: getVideoPath, reason: from getter */
    public String getF164582f() {
        return this.f164582f;
    }

    @Override // d74.d
    /* renamed from: getVideoSpeedRatio, reason: from getter */
    public float getB() {
        return this.B;
    }

    public final c h() {
        String str;
        if (!(this.f164581e == null)) {
            throw new IllegalStateException("Previous player instance hasn't been released".toString());
        }
        ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_disable_tp_free_run, false);
        Context applicationContext = getContext().getApplicationContext();
        o.f(applicationContext, "getApplicationContext(...)");
        f0 f0Var = new f0(applicationContext, null);
        g0 g0Var = this.f164585i;
        f0Var.f432422q = g0Var;
        f0Var.setOnErrorListener(g0Var);
        f0Var.setOnPreparedListener(g0Var);
        f0Var.setOnCompletionListener(g0Var);
        f0Var.setOnVideoSizeChangedListener(g0Var);
        f0Var.setOnSeekCompleteListener(g0Var);
        f0Var.setOnInfoListener(g0Var);
        f0Var.setOutputMute(this.f164598y);
        f0Var.setLoopback(this.f164599z);
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(160, false));
        boolean zCa = ((t) ((p0) n0.c(p0.class))).Ca();
        String str2 = this.f164580d;
        if (zCa && qy1.d.g().i("clicfg_c2c_sns_video_support_audio_filter", 1, true, true) == 1) {
            Iterator it = this.E.iterator();
            loop0: while (true) {
                str = "c2c";
                while (it.hasNext()) {
                    c74.d dVar = (c74.d) it.next();
                    if (dVar instanceof w) {
                        int i16 = ((w) dVar).f20293c;
                        if (i16 != 1) {
                            if (i16 == 2) {
                                str = "sns";
                            } else if (i16 == 3) {
                                str = "preview";
                            }
                        }
                    }
                }
            }
            ((q) ((oa0.q) n0.c(oa0.q.class))).getClass();
            f0Var.b(new b(str, 3));
            m2.j(str2, "create audio filter", null);
        } else {
            m2.j(str2, "HearingAidMode is not enable", null);
        }
        m2.j(str2, "created a new player instance: " + f0Var, null);
        return f0Var;
    }

    public final boolean i(String path) {
        HashMap map = this.f164592s;
        if (!map.containsKey(path)) {
            o.g(path, "path");
            map.put(path, Boolean.valueOf(((n90.e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).fa(path)));
        }
        Boolean bool = (Boolean) map.get(path);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // d74.d
    public boolean isInitialized() {
        return this.f164581e != null;
    }

    @Override // d74.d
    /* renamed from: isMuted, reason: from getter */
    public boolean getF164598y() {
        return this.f164598y;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        return this.f164593t == 5;
    }

    public final void j() {
        String str = this.f164580d;
        m2.j(str, "release", null);
        c cVar = this.f164581e;
        if (cVar == null) {
            return;
        }
        Runnable runnable = this.f164597x;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f164597x = null;
        }
        this.f164588o = false;
        this.f164581e = null;
        this.f164582f = null;
        setOnlineVideo(false);
        this.f164593t = 11;
        n();
        this.f164590q.b();
        g();
        v.N(str + "_release", new j0(cVar, this));
        post(new k0(this));
    }

    public final void k(l lVar) {
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            lVar.invoke(it.next());
        }
    }

    public final void l() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (((RelativeLayout.LayoutParams) layoutParams).getRule(13) == -1) {
                return;
            } else {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
            }
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        } else if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            return;
        } else {
            ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
        }
        requestLayout();
    }

    public final void m() {
        q2 q2Var = this.C;
        boolean z16 = q2Var != null && q2Var.a();
        m2.j(this.f164580d, "startProgress: isActive=" + z16, null);
        if (z16) {
            return;
        }
        q2 q2Var2 = this.C;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        h2 h2Var = h2.f293122d;
        o0 o0Var = p1.f293214a;
        this.C = kotlinx.coroutines.l.d(h2Var, b0.f293133a, null, new r0(this, null), 2, null);
    }

    public final void n() {
        m2.j(this.f164580d, "stopProgress", null);
        q2 q2Var = this.C;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.C = null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
        m2.j(this.f164580d, "onDetach()", null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        m2.j(this.f164580d, "pause(): player=" + this.f164581e, null);
        if (this.f164581e == null) {
            return;
        }
        this.f164583g = false;
        this.f164590q.a(this.f164591r, this.f164587n.f208596e, this.A);
        c cVar = this.f164581e;
        if (cVar != null) {
            ((f0) cVar).pause();
        }
        this.f164593t = 6;
        k(i0.f208600d);
        n();
    }

    @Override // d74.d
    public void prepare() {
        m2.j(this.f164580d, "prepare(): videoPath=" + this.f164582f, null);
        c cVar = this.f164581e;
        if (cVar != null) {
            ((f0) cVar).prepareAsync();
        }
    }

    @Override // d74.d
    public void setAutoFixRotation(boolean z16) {
    }

    @Override // d74.d
    public void setDolbyEnable(boolean z16) {
    }

    public void setForceScaleFullScreen(boolean z16) {
        this.f164594u.f181283a = z16;
        requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
        m2.j(this.f164580d, "setLoop(" + z16 + ')', null);
        this.f164599z = z16;
        c cVar = this.f164581e;
        if (cVar != null) {
            ((f0) cVar).setLoopback(z16);
        }
    }

    public final void setLoopStartCallback(y yVar) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        String str = this.f164580d;
        m2.j(str, "setMute(" + z16 + ')', null);
        this.f164598y = z16;
        c cVar = this.f164581e;
        if (cVar != null) {
            ((f0) cVar).setOutputMute(z16);
        }
        String str2 = this.f164582f;
        boolean z17 = qy1.d.g().c(new RepairerConfigVideoAudioLimitMute()) == 1;
        if (str2 == null || i(str2) || !z17) {
            return;
        }
        m2.e(str, "audio not supported, setMute force change to(true)", null);
        this.f164598y = true;
        c cVar2 = this.f164581e;
        if (cVar2 != null) {
            ((f0) cVar2).setOutputMute(true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
        this.f164586m.f208641a = s3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
        this.f164586m.f208644d = t3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0010  */
    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setOnSurfaceCallback(com.tencent.mm.pluginsdk.ui.tools.u3 r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L16
            d74.h0 r0 = r2.f164587n
            android.view.Surface r0 = r0.f208596e
            if (r0 == 0) goto L10
            boolean r0 = r0.isValid()
            r1 = 1
            if (r0 != r1) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            if (r1 == 0) goto L16
            r3.l()
        L16:
            d74.x r3 = r2.f164586m
            r3.getClass()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView.setOnSurfaceCallback(com.tencent.mm.pluginsdk.ui.tools.u3):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
        this.f164588o = false;
        this.f164586m.f208642b = v3Var;
    }

    @Override // d74.d
    public void setOnlineVideo(boolean z16) {
        this.isOnlineVideo = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
    }

    public final void setProgressListener(z zVar) {
        n();
    }

    @Override // d74.d
    public void setResourceDownloader(u downloader) {
        o.g(downloader, "downloader");
        setOnlineVideo(true);
        this.f164582f = null;
        if (this.f164581e == null) {
            this.f164581e = h();
        }
        m2.j(this.f164580d, "setResourceDownloader: downloader=" + downloader, null);
        c cVar = this.f164581e;
        if (cVar == null) {
            return;
        }
        k kVar = (k) downloader;
        this.f164582f = kVar.n();
        f0 f0Var = (f0) cVar;
        f0Var.setVideoInfo(new TPVideoInfo.Builder().fileId(kVar.f()).downloadParam(new TPDownloadParamData(11)).build());
        f0Var.enableTPAssetResourceLoader(new t64.l(downloader));
        String strF = kVar.f();
        o.d(strF);
        f0Var.f432414i = strF;
        f0Var.setDataSource("http://127.0.0.1:1234/mock_url");
        this.f164593t = 3;
        k(new m0(this));
    }

    @Override // d74.d
    public void setScaleType(k1 value) {
        o.g(value, "value");
        this.scaleType = value;
        if (this.f164594u.d(value)) {
            requestLayout();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
        this.A = bitmap;
        this.f164590q.a(this.f164591r, this.f164587n.f208596e, bitmap);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        this.f164586m.f208643c = r3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        String str2 = this.f164580d;
        m2.j(str2, "setVideoPath: " + str, null);
        this.f164582f = str;
        setOnlineVideo(false);
        setMuteWithAudioCheck(str);
        if (str == null) {
            m2.s(str2, "null video path", null);
            return;
        }
        if (this.f164581e == null) {
            this.f164581e = h();
        }
        c cVar = this.f164581e;
        if (cVar == null) {
            return;
        }
        f0 f0Var = (f0) cVar;
        f0Var.setDataSource(w6.i(str, false));
        f0Var.enableTPAssetResourceLoader(null);
        f0Var.prepareAsync();
        this.f164593t = 3;
        k(new d74.n0(str));
    }

    @Override // d74.d
    public void setVideoSpeedRatio(float f16) {
        this.B = f16;
        kotlinx.coroutines.l.d(y0.b(), null, null, new d74.p0(this, null), 3, null);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        this.f164591r.setVisibility(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        m2.j(this.f164580d, "start(), videPath=" + this.f164582f, null);
        this.f164591r.setVisibility(0);
        c cVar = this.f164581e;
        if (cVar != null) {
            ((f0) cVar).start();
        }
        c cVar2 = this.f164581e;
        if (cVar2 != null) {
            ((f0) cVar2).resumeDownload();
        }
        for (c74.d report : this.E) {
            o.g(report, "$this$report");
            report.onStart();
        }
        m();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        m2.j(this.f164580d, "stop()", null);
        this.f164593t = 8;
        c cVar = this.f164581e;
        if (cVar != null) {
            cVar.stop();
        }
        c cVar2 = this.f164581e;
        if (cVar2 != null) {
            ((f0) cVar2).reset();
        }
        this.f164594u.c();
        k(s0.f208634d);
        j();
    }

    public /* synthetic */ ThumbPlayerSurfaceView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbPlayerSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164580d = "MicroMsg.ThumbPlayerSurfaceView@" + hashCode();
        this.f164585i = new g0(this);
        this.f164586m = new x();
        h0 h0Var = new h0(this);
        this.f164587n = h0Var;
        new Rect();
        h hVar = new h(this);
        this.f164590q = hVar;
        MMSurfaceViewRender mMSurfaceViewRender = new MMSurfaceViewRender(context);
        this.f164591r = mMSurfaceViewRender;
        this.f164592s = new HashMap();
        this.f164593t = 1;
        this.f164594u = new j8();
        this.B = 1.0f;
        this.scaleType = k1.DEFAULT;
        this.E = new CopyOnWriteArrayList();
        mMSurfaceViewRender.setSurfaceListener(h0Var);
        mMSurfaceViewRender.setSurfaceViewSwitchHelper(hVar);
        mMSurfaceViewRender.setScaleType(1);
        addView(mMSurfaceViewRender, new FrameLayout.LayoutParams(-2, -2, 17));
    }
}
