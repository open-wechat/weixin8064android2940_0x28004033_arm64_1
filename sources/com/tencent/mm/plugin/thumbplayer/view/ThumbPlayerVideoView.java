package com.tencent.mm.plugin.thumbplayer.view;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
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
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import d74.b1;
import d74.c1;
import d74.d;
import d74.d1;
import d74.e1;
import d74.f1;
import d74.g1;
import d74.h1;
import d74.j1;
import d74.l1;
import d74.m1;
import d74.t0;
import d74.u0;
import d74.v0;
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
import n90.e;
import t64.k;
import t64.l;
import t64.u;
import y64.c;
import y64.f0;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005[4<\\]B'\b\u0007\u0012\u0006\u0010U\u001a\u00020T\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010V\u0012\b\b\u0002\u0010X\u001a\u00020\u001f\u00a2\u0006\u0004\bY\u0010ZJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0014\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u0012\u0010\u001e\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u001fH\u0016J\u0012\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\bH\u0016J\b\u0010)\u001a\u00020\u0016H\u0016J\b\u0010+\u001a\u00020*H\u0016J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\bH\u0016J\u0010\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\bH\u0016J\u0010\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0016J\b\u00103\u001a\u000200H\u0016R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R.\u0010D\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010L\u001a\u00020E2\u0006\u0010=\u001a\u00020E8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010S\u001a\u00020\b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R\u00a8\u0006^"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/ThumbPlayerVideoView;", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTextureView;", "Lcom/tencent/mm/pluginsdk/ui/tools/w3;", "Ld74/d;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "setMuteWithAudioCheck", "", "autoFixRotation", "setAutoFixRotation", "Lcom/tencent/mm/pluginsdk/ui/tools/v3;", "callback", "setOneTimeVideoTextureUpdateCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/t3;", "setOnSeekCompleteCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/s3;", "setOnInfoCallback", "Lcom/tencent/mm/pluginsdk/ui/tools/u3;", "setOnSurfaceCallback", "setVideoPath", "getVideoPath", "", "getPlayerBufferedDurationMs", "Lt64/u;", "downloader", "setResourceDownloader", "loop", "setLoop", "Lcom/tencent/mm/pluginsdk/ui/tools/r3;", "setVideoCallback", "", "getCurrentPosition", "getDuration", "Landroid/graphics/Bitmap;", "bmp", "setThumb", "forceScale", "setForceScaleFullScreen", "isTrue", "setPlayProgressCallback", "getLastSurfaceUpdateTime", "", "getLastProgresstime", "mute", "setMute", "enableDolby", "setDolbyEnable", "", "speedRatio", "setVideoSpeedRatio", "getVideoSpeedRatio", "Ld74/u0;", "D", "Ld74/u0;", "getLoopStartCallback", "()Ld74/u0;", "setLoopStartCallback", "(Ld74/u0;)V", "loopStartCallback", "Ld74/v0;", "value", "H", "Ld74/v0;", "getProgressListener", "()Ld74/v0;", "setProgressListener", "(Ld74/v0;)V", "progressListener", "Lcom/tencent/mm/pluginsdk/ui/k1;", "I", "Lcom/tencent/mm/pluginsdk/ui/k1;", "getScaleType", "()Lcom/tencent/mm/pluginsdk/ui/k1;", "setScaleType", "(Lcom/tencent/mm/pluginsdk/ui/k1;)V", "scaleType", "K", "Z", "c", "()Z", "setOnlineVideo", "(Z)V", "isOnlineVideo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "d74/t0", "d74/b1", "d74/c1", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ThumbPlayerVideoView extends MMTextureView implements w3, d {
    public static final /* synthetic */ int M = 0;
    public boolean A;
    public boolean B;
    public int C;

    /* renamed from: D, reason: from kotlin metadata */
    public u0 loopStartCallback;
    public final HashMap E;
    public float F;
    public q2 G;

    /* renamed from: H, reason: from kotlin metadata */
    public v0 progressListener;

    /* renamed from: I, reason: from kotlin metadata */
    public k1 scaleType;

    /* renamed from: J */
    public final CopyOnWriteArrayList f164600J;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean isOnlineVideo;
    public l L;

    /* renamed from: h */
    public final String f164601h;

    /* renamed from: i */
    public c f164602i;

    /* renamed from: m */
    public String f164603m;

    /* renamed from: n */
    public boolean f164604n;

    /* renamed from: o */
    public Double f164605o;

    /* renamed from: p */
    public final b1 f164606p;

    /* renamed from: q */
    public final t0 f164607q;

    /* renamed from: r */
    public final c1 f164608r;

    /* renamed from: s */
    public boolean f164609s;

    /* renamed from: t */
    public long f164610t;

    /* renamed from: u */
    public int f164611u;

    /* renamed from: v */
    public final j8 f164612v;

    /* renamed from: w */
    public int f164613w;

    /* renamed from: x */
    public int f164614x;

    /* renamed from: y */
    public Runnable f164615y;

    /* renamed from: z */
    public boolean f164616z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThumbPlayerVideoView(Context context) {
        this(context, null, 0, 6, null);
        o.g(context, "context");
    }

    private static /* synthetic */ void getState$annotations() {
    }

    private final void setMuteWithAudioCheck(String str) {
        boolean z16 = qy1.d.g().c(new RepairerConfigVideoAudioLimitMute()) == 1;
        if (str == null || l(str) || !z16) {
            return;
        }
        m2.j(this.f164601h, "set mute, audio not supported, path = ".concat(str), null);
        setMute(true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) {
        String str = "seekTo: time=" + d16 + ", afterSeekPlay=" + z16 + ", isPrepared=" + e();
        String str2 = this.f164601h;
        m2.j(str2, str, null);
        this.f164604n = z16;
        if (this.f164608r.f208575e == null) {
            this.f164605o = Double.valueOf(d16);
            m2.s(str2, "surface is not ready, post execute seek operation", null);
            return;
        }
        this.f164605o = null;
        boolean z17 = x8.f182599a;
        this.f164610t = System.currentTimeMillis();
        int currentPosition = getCurrentPosition();
        c cVar = this.f164602i;
        if (cVar != null) {
            ((f0) cVar).seekTo((int) d16, z16 ? 3 : 1);
        }
        n(new f1(currentPosition, d16));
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
        this.f164600J.addIfAbsent(reporter);
    }

    @Override // d74.d
    public boolean e() {
        int i16 = this.f164611u;
        return i16 == 4 || i16 == 5 || i16 == 6;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        a(d16, false);
    }

    @Override // d74.d
    public void g() {
        this.f164600J.clear();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        c cVar = this.f164602i;
        if (cVar != null) {
            return (int) ((f0) cVar).getCurrentPositionMs();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        c cVar = this.f164602i;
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
        return this.f164608r.f208574d;
    }

    public final u0 getLoopStartCallback() {
        return this.loopStartCallback;
    }

    public final long getPlayerBufferedDurationMs() {
        c cVar = this.f164602i;
        if (cVar != null) {
            return ((f0) cVar).getPlayerBufferedDurationMs();
        }
        return 0L;
    }

    public final v0 getProgressListener() {
        return this.progressListener;
    }

    @Override // d74.d
    public k1 getScaleType() {
        return this.scaleType;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /* renamed from: getVideoPath, reason: from getter */
    public String getF164582f() {
        return this.f164603m;
    }

    @Override // d74.d
    /* renamed from: getVideoSpeedRatio, reason: from getter */
    public float getB() {
        return this.F;
    }

    @Override // d74.d
    public boolean isInitialized() {
        return this.f164602i != null;
    }

    @Override // d74.d
    /* renamed from: isMuted, reason: from getter */
    public boolean getF164598y() {
        return this.f164616z;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        return this.f164611u == 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final y64.c k() {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView.k():y64.c");
    }

    public final boolean l(String path) {
        HashMap map = this.E;
        if (!map.containsKey(path)) {
            o.g(path, "path");
            map.put(path, Boolean.valueOf(((e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).fa(path)));
        }
        Boolean bool = (Boolean) map.get(path);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void m() {
        String str = this.f164601h;
        m2.j(str, "release", null);
        c cVar = this.f164602i;
        if (cVar == null) {
            return;
        }
        Runnable runnable = this.f164615y;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f164615y = null;
        }
        this.f164609s = false;
        this.f164602i = null;
        setOnlineVideo(false);
        this.f164611u = 11;
        q();
        g();
        v.N(str + "_release", new e1(cVar, this));
    }

    public final void n(di5.l lVar) {
        Iterator it = this.f164600J.iterator();
        while (it.hasNext()) {
            lVar.invoke(it.next());
        }
    }

    public final void o() {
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

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
        m2.j(this.f164601h, "onDetach()", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0081  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            int r0 = r7.f164614x
            r1 = 1
            if (r0 == 0) goto Lab
            int r0 = r7.f164613w
            if (r0 != 0) goto Lb
            goto Lab
        Lb:
            int r8 = android.view.View.getDefaultSize(r1, r8)
            int r9 = android.view.View.getDefaultSize(r1, r9)
            int r0 = r7.f164614x
            int r2 = r7.f164613w
            com.tencent.mm.pluginsdk.ui.tools.j8 r3 = r7.f164612v
            r3.a(r8, r9, r0, r2)
            int r0 = r3.f181289g
            int r2 = r3.f181290h
            boolean r3 = r7.B
            if (r3 == 0) goto La7
            android.util.Size r3 = new android.util.Size
            r3.<init>(r0, r2)
            int r4 = r7.C
            r5 = 90
            if (r4 == r5) goto L33
            r5 = 270(0x10e, float:3.78E-43)
            if (r4 != r5) goto L9b
        L33:
            float r2 = (float) r2
            float r0 = (float) r0
            float r3 = r2 / r0
            if (r8 <= r9) goto L43
            android.util.Size r8 = new android.util.Size
            float r2 = r2 * r3
            int r9 = (int) r2
            float r0 = r0 * r3
            int r0 = (int) r0
            r8.<init>(r9, r0)
            goto L4c
        L43:
            android.util.Size r8 = new android.util.Size
            float r2 = r2 / r3
            int r9 = (int) r2
            float r0 = r0 / r3
            int r0 = (int) r0
            r8.<init>(r9, r0)
        L4c:
            android.graphics.Matrix r9 = new android.graphics.Matrix
            r9.<init>()
            android.graphics.Matrix r0 = r7.getMatrix()
            r9.set(r0)
            int r0 = r8.getWidth()
            float r0 = (float) r0
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            int r4 = r8.getHeight()
            float r4 = (float) r4
            float r4 = r4 / r2
            float r2 = r7.getScaleX()
            r5 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r6 = 0
            if (r2 != 0) goto L73
            r2 = r1
            goto L74
        L73:
            r2 = r6
        L74:
            if (r2 == 0) goto L81
            float r2 = r7.getScaleY()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L7f
            r6 = r1
        L7f:
            if (r6 != 0) goto L8c
        L81:
            float r2 = r7.getScaleX()
            float r5 = r7.getScaleY()
            r9.setScale(r2, r5, r0, r4)
        L8c:
            int r2 = r7.C
            float r2 = (float) r2
            r9.postRotate(r2, r0, r4)
            float r1 = (float) r1
            float r1 = r1 / r3
            r9.postScale(r3, r1, r0, r4)
            r7.setTransform(r9)
            r3 = r8
        L9b:
            int r8 = r3.getWidth()
            int r9 = r3.getHeight()
            r7.setMeasuredDimension(r8, r9)
            goto Laa
        La7:
            r7.setMeasuredDimension(r0, r2)
        Laa:
            return
        Lab:
            r7.setMeasuredDimension(r1, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView.onMeasure(int, int):void");
    }

    public final void p() {
        q2 q2Var = this.G;
        boolean z16 = q2Var != null && q2Var.a();
        m2.j(this.f164601h, "startProgress: isActive=" + z16, null);
        if (z16) {
            return;
        }
        q2 q2Var2 = this.G;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        h2 h2Var = h2.f293122d;
        o0 o0Var = p1.f293214a;
        this.G = kotlinx.coroutines.l.d(h2Var, b0.f293133a, null, new l1(this, null), 2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        m2.j(this.f164601h, "pause(): player=" + this.f164602i, null);
        c cVar = this.f164602i;
        if (cVar == null) {
            return;
        }
        this.f164604n = false;
        if (cVar != null) {
            ((f0) cVar).pause();
        }
        this.f164611u = 6;
        n(d1.f208580d);
        q();
    }

    @Override // d74.d
    public void prepare() {
        m2.j(this.f164601h, "prepare(): videoPath=" + this.f164603m, null);
        c cVar = this.f164602i;
        if (cVar != null) {
            ((f0) cVar).prepareAsync();
        }
    }

    public final void q() {
        m2.j(this.f164601h, "stopProgress", null);
        q2 q2Var = this.G;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.G = null;
    }

    @Override // d74.d
    public void setAutoFixRotation(boolean z16) {
        this.B = z16;
    }

    @Override // d74.d
    public void setDolbyEnable(boolean z16) {
    }

    public void setForceScaleFullScreen(boolean z16) {
        this.f164612v.f181283a = z16;
        requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
        m2.j(this.f164601h, "setLoop(" + z16 + ')', null);
        this.A = z16;
        c cVar = this.f164602i;
        if (cVar != null) {
            ((f0) cVar).setLoopback(z16);
        }
    }

    public final void setLoopStartCallback(u0 u0Var) {
        this.loopStartCallback = u0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        String str = this.f164601h;
        m2.j(str, "setMute(" + z16 + ')', null);
        this.f164616z = z16;
        c cVar = this.f164602i;
        if (cVar != null) {
            ((f0) cVar).setOutputMute(z16);
        }
        String str2 = this.f164603m;
        boolean z17 = qy1.d.g().c(new RepairerConfigVideoAudioLimitMute()) == 1;
        if (str2 == null || l(str2) || !z17) {
            return;
        }
        m2.e(str, "audio not supported, setMute force change to(true)", null);
        this.f164616z = true;
        c cVar2 = this.f164602i;
        if (cVar2 != null) {
            ((f0) cVar2).setOutputMute(true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
        this.f164607q.f208635a = s3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
        this.f164607q.f208639e = t3Var;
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
            d74.c1 r0 = r2.f164608r
            android.view.Surface r0 = r0.f208575e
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
            d74.t0 r3 = r2.f164607q
            r3.getClass()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView.setOnSurfaceCallback(com.tencent.mm.pluginsdk.ui.tools.u3):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
        this.f164609s = false;
        this.f164607q.f208636b = v3Var;
    }

    @Override // d74.d
    public void setOnlineVideo(boolean z16) {
        this.isOnlineVideo = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
    }

    public final void setProgressListener(v0 v0Var) {
        this.progressListener = v0Var;
        if (v0Var == null) {
            q();
        }
    }

    @Override // d74.d
    public void setResourceDownloader(u downloader) {
        o.g(downloader, "downloader");
        setOnlineVideo(true);
        this.f164603m = null;
        if (this.f164602i == null) {
            this.f164602i = k();
        }
        m2.j(this.f164601h, "setResourceDownloader: downloader=" + downloader, null);
        c cVar = this.f164602i;
        if (cVar == null) {
            return;
        }
        k kVar = (k) downloader;
        this.f164603m = kVar.n();
        f0 f0Var = (f0) cVar;
        f0Var.setVideoInfo(new TPVideoInfo.Builder().fileId(kVar.f()).downloadParam(new TPDownloadParamData(11)).build());
        l lVar = new l(downloader);
        this.L = lVar;
        f0Var.enableTPAssetResourceLoader(lVar);
        String strF = kVar.f();
        o.d(strF);
        f0Var.f432414i = strF;
        f0Var.setDataSource("http://127.0.0.1:1234/mock_url");
        this.f164611u = 3;
        n(new g1(this));
    }

    @Override // d74.d
    public void setScaleType(k1 value) {
        o.g(value, "value");
        this.scaleType = value;
        if (this.f164612v.d(value)) {
            requestLayout();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
        m2.s(this.f164601h, "setThumb but not support", null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        this.f164607q.f208638d = r3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        String str2 = this.f164601h;
        m2.j(str2, "setVideoPath: " + str, null);
        this.f164603m = str;
        setMuteWithAudioCheck(str);
        setOnlineVideo(false);
        if (str == null) {
            m2.s(str2, "null video path", null);
            return;
        }
        if (this.f164602i == null) {
            this.f164602i = k();
        }
        c cVar = this.f164602i;
        if (cVar == null) {
            return;
        }
        f0 f0Var = (f0) cVar;
        f0Var.setDataSource(w6.i(str, false));
        f0Var.enableTPAssetResourceLoader(null);
        f0Var.prepareAsync();
        this.f164611u = 3;
        n(new h1(str));
    }

    @Override // d74.d
    public void setVideoSpeedRatio(float f16) {
        this.F = f16;
        kotlinx.coroutines.l.d(y0.b(), null, null, new j1(this, null), 3, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        m2.j(this.f164601h, "start(), videPath=" + this.f164603m, null);
        c cVar = this.f164602i;
        if (cVar != null) {
            ((f0) cVar).start();
        }
        c cVar2 = this.f164602i;
        if (cVar2 != null) {
            ((f0) cVar2).resumeDownload();
        }
        for (c74.d report : this.f164600J) {
            o.g(report, "$this$report");
            report.onStart();
        }
        p();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        m2.j(this.f164601h, "stop()", null);
        this.f164611u = 8;
        c cVar = this.f164602i;
        if (cVar != null) {
            cVar.stop();
        }
        c cVar2 = this.f164602i;
        if (cVar2 != null) {
            ((f0) cVar2).reset();
        }
        this.f164612v.c();
        n(m1.f208620d);
        m();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThumbPlayerVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public /* synthetic */ ThumbPlayerVideoView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbPlayerVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164601h = "MicroMsg.ThumbPlayerVideoView@" + hashCode();
        this.f164606p = new b1(this);
        this.f164607q = new t0();
        c1 c1Var = new c1(this);
        this.f164608r = c1Var;
        this.f164611u = 1;
        this.f164612v = new j8();
        this.E = new HashMap();
        this.F = 1.0f;
        this.scaleType = k1.DEFAULT;
        this.f164600J = new CopyOnWriteArrayList();
        setOpaque(true);
        setSurfaceTextureListener(c1Var);
    }
}
