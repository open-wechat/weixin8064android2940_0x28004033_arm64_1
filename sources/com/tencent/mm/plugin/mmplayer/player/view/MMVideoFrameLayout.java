package com.tencent.mm.plugin.mmplayer.player.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.mmplayer.render.MMSurfaceViewRender;
import com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.tplayer.TPPlayer;
import dm.g;
import dm.n;
import j63.o;
import j63.p;
import j63.q;
import j63.r;
import j63.s;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import lt0.d;
import m63.a;
import n63.b;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001LB\u001b\b\u0016\u0012\u0006\u0010E\u001a\u00020D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u00a2\u0006\u0004\bH\u0010IB#\b\u0016\u0012\u0006\u0010E\u001a\u00020D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u0012\u0006\u0010J\u001a\u00020\u0004\u00a2\u0006\u0004\bH\u0010KJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0004J\b\u0010\u0011\u001a\u00020\u0004H\u0004J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\"\u0010\u001a\u001a\u00028\u00008\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00109\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010=\u001a\u00020:8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020:8\u0014@\u0014X\u0094\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@\u00a8\u0006M"}, d2 = {"Lcom/tencent/mm/plugin/mmplayer/player/view/MMVideoFrameLayout;", "Lj63/p;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/widget/FrameLayout;", "", "scaleType", "Loh5/f0;", "setScaleType", "", "ratio", "setPlaySpeedRatio", "getPlaySpeedRatio", "", "getCurrentPlayMs", "getDurationMs", "status", "setBgPrepareStatus", "getBgPrepareStatus", "", "getFTPPTag", "d", "Lj63/p;", "getOnePlayContext", "()Lj63/p;", "setOnePlayContext", "(Lj63/p;)V", "onePlayContext", "Lj63/o;", "e", "Lj63/o;", "getPlayer", "()Lj63/o;", "setPlayer", "(Lj63/o;)V", "player", "Ln63/b;", "f", "Ln63/b;", "getRenderView", "()Ln63/b;", "setRenderView", "(Ln63/b;)V", "renderView", "Lo63/b;", "g", "Lo63/b;", "getMediaSource", "()Lo63/b;", "setMediaSource", "(Lo63/b;)V", "mediaSource", "n", "I", "getRenderViewScaleType", "()I", "setRenderViewScaleType", "(I)V", "renderViewScaleType", "", "o", "Z", "isOnlyAudio", "()Z", "setOnlyAudio", "(Z)V", "r", "isFirstFrameRendered", "setFirstFrameRendered", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "m63/a", "thumbplayer-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class MMVideoFrameLayout<T extends p> extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f139970s = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public p onePlayContext;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public o player;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public b renderView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public o63.b mediaSource;

    /* renamed from: h, reason: collision with root package name */
    public final a f139975h;

    /* renamed from: i, reason: collision with root package name */
    public float f139976i;

    /* renamed from: m, reason: collision with root package name */
    public final d f139977m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int renderViewScaleType;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean isOnlyAudio;

    /* renamed from: p, reason: collision with root package name */
    public SurfaceTexture f139980p;

    /* renamed from: q, reason: collision with root package name */
    public int f139981q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public boolean isFirstFrameRendered;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMVideoFrameLayout(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f139975h = new a(this);
        this.f139976i = 1.0f;
        this.f139977m = new d(this);
        o(this, null, 1, null);
    }

    public static void o(MMVideoFrameLayout mMVideoFrameLayout, String tag, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
        }
        if ((i16 & 1) != 0) {
            tag = "MMVideoFrameLayout";
        }
        mMVideoFrameLayout.getClass();
        kotlin.jvm.internal.o.g(tag, "tag");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TPPlayer tPPlayer = new TPPlayer(context);
        boolean zL = qy1.d.g().l("clicfg_finder_player_use_soft_decoder", false, true, true);
        m2.j("MMPlayerFactory", "getTPOptionalParam " + zL, null);
        TPOptionalParam tPOptionalParamBuildLong = zL ? new TPOptionalParam().buildLong(203, 3L) : new TPOptionalParam().buildBoolean(123, false);
        tPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, 1000L));
        tPPlayer.setPlayerOptionalParam(tPOptionalParamBuildLong);
        mMVideoFrameLayout.setPlayer(new r(new k63.a(tPPlayer, null)));
        o player = mMVideoFrameLayout.getPlayer();
        a aVar = mMVideoFrameLayout.f139975h;
        player.o(aVar);
        mMVideoFrameLayout.getPlayer().h(aVar);
        mMVideoFrameLayout.getPlayer().q(aVar);
        mMVideoFrameLayout.getPlayer().g(aVar);
        mMVideoFrameLayout.getPlayer().j(aVar);
        mMVideoFrameLayout.getPlayer().i(aVar);
        mMVideoFrameLayout.getPlayer().e(aVar);
        mMVideoFrameLayout.getPlayer().n(aVar);
        mMVideoFrameLayout.getPlayer().f(aVar);
        mMVideoFrameLayout.getPlayer().k(aVar);
        mMVideoFrameLayout.getPlayer().l(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p(MMVideoFrameLayout mMVideoFrameLayout, boolean z16, int i16, int i17, int i18, int i19, Rect rect, int i26, Object obj) {
        b bVarB;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initRenderView");
        }
        if ((i26 & 2) != 0) {
            i16 = 0;
        }
        if ((i26 & 4) != 0) {
            i17 = 0;
        }
        if ((i26 & 8) != 0) {
            i18 = 0;
        }
        if ((i26 & 16) != 0) {
            i19 = 0;
        }
        if ((i26 & 32) != 0) {
            rect = null;
        }
        b bVar = mMVideoFrameLayout.renderView;
        if (bVar == null) {
            bVarB = mMVideoFrameLayout.b(z16, "initRenderView#" + z16);
        } else if (z16) {
            boolean z17 = bVar instanceof SurfaceTexture;
            bVarB = bVar;
            if (z17) {
                bVarB = mMVideoFrameLayout.b(z16, "initRenderView#MMTextureViewRender");
            }
        } else {
            boolean z18 = bVar instanceof SurfaceTexture;
            bVarB = bVar;
            if (!z18) {
                bVarB = mMVideoFrameLayout.b(z16, "initRenderView#MMSurfaceViewRender");
            }
        }
        mMVideoFrameLayout.renderView = bVarB;
        if ((bVarB instanceof View) && ((View) bVarB).getParent() != null) {
            Object obj2 = mMVideoFrameLayout.renderView;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.view.View");
            mMVideoFrameLayout.removeView((View) obj2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        Object obj3 = mMVideoFrameLayout.renderView;
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
        mMVideoFrameLayout.addView((View) obj3, layoutParams);
        b bVar2 = mMVideoFrameLayout.renderView;
        if (bVar2 != null) {
            bVar2.setScaleType(mMVideoFrameLayout.renderViewScaleType);
        }
        b bVar3 = mMVideoFrameLayout.renderView;
        if (bVar3 != null) {
            bVar3.a(i16, i17);
        }
        if (rect != null) {
            b bVar4 = mMVideoFrameLayout.renderView;
            if (bVar4 != null) {
                bVar4.setCropRect(new Rect(rect.left, rect.top, rect.right, rect.bottom));
            }
            b bVar5 = mMVideoFrameLayout.renderView;
            if (bVar5 != null) {
                bVar5.b(i18, i19);
            }
        }
        m2.j(mMVideoFrameLayout.getFTPPTag(), "initTextureView, container[" + i16 + " x " + i17 + "] video[" + i18 + " x " + i19 + "] cropRect:" + rect, null);
    }

    public static boolean r(MMVideoFrameLayout mMVideoFrameLayout, String invokeSource, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: play");
        }
        if ((i16 & 1) != 0) {
            invokeSource = "";
        }
        if ((i16 & 2) != 0) {
            j16 = 0;
        }
        mMVideoFrameLayout.getClass();
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        mMVideoFrameLayout.getOnePlayContext().getClass();
        int state = mMVideoFrameLayout.getPlayer().getState();
        m2.j(mMVideoFrameLayout.getFTPPTag(), "playWithSource " + invokeSource + " playerState:" + state, null);
        switch (state) {
            case 0:
            case 10:
            case 11:
                String str = z.f182616a;
                return true;
            case 1:
            case 2:
                if (mMVideoFrameLayout.mediaSource == null) {
                    m2.s(mMVideoFrameLayout.getFTPPTag(), "prepareInternal return for mediaSource is mull.", null);
                    return true;
                }
                mMVideoFrameLayout.getOnePlayContext().getClass();
                Surface surface = ((q) mMVideoFrameLayout.getOnePlayContext()).f277647b;
                if (surface != null) {
                    mMVideoFrameLayout.getPlayer().setSurface(surface);
                }
                Object objM = mMVideoFrameLayout.getPlayer().m();
                TPPlayer tPPlayer = objM instanceof TPPlayer ? (TPPlayer) objM : null;
                if (tPPlayer != null) {
                    tPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(100, j16));
                }
                o player = mMVideoFrameLayout.getPlayer();
                o63.b bVar = mMVideoFrameLayout.mediaSource;
                kotlin.jvm.internal.o.d(bVar);
                player.p(bVar);
                mMVideoFrameLayout.getPlayer().prepareAsync();
                return true;
            case 3:
            case 5:
            case 7:
            case 8:
            case 9:
                m2.j(mMVideoFrameLayout.getFTPPTag(), "playWithSource " + invokeSource + " return for state:" + state, null);
                return true;
            case 4:
            case 6:
                mMVideoFrameLayout.s();
                return true;
            default:
                return true;
        }
    }

    public void a(p onePlayContext, o63.b mediaSource) {
        kotlin.jvm.internal.o.g(onePlayContext, "onePlayContext");
        kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
        getPlayer().d(onePlayContext);
        String logTag = p.a(onePlayContext, null, 1, null);
        d dVar = this.f139977m;
        dVar.getClass();
        kotlin.jvm.internal.o.g(logTag, "logTag");
        dVar.f300302f = true;
        dVar.f300298b = logTag.concat(".MMSurfaceViewSwitchHelper");
        setOnePlayContext(onePlayContext);
        this.mediaSource = mediaSource;
    }

    public final b b(boolean z16, String str) {
        b mMSurfaceViewRender;
        this.f139980p = null;
        Surface surface = ((q) getOnePlayContext()).f277647b;
        if (surface != null) {
            surface.release();
        }
        ((q) getOnePlayContext()).f277647b = null;
        if (z16) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            mMSurfaceViewRender = new MMTextureViewRender(context);
        } else {
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            mMSurfaceViewRender = new MMSurfaceViewRender(context2);
        }
        mMSurfaceViewRender.d(getOnePlayContext());
        mMSurfaceViewRender.setOpaqueInfo(true);
        mMSurfaceViewRender.setSurfaceListener(this.f139975h);
        m2.j(getFTPPTag(), "createRenderView " + str + " renderView:" + mMSurfaceViewRender, null);
        return mMSurfaceViewRender;
    }

    public void c() {
    }

    public void d(String str) {
    }

    public void e() {
        m2.j(getFTPPTag(), "FTPP.onInfo#handleOnCompletion()", null);
    }

    public void f(int i16, g gVar) {
    }

    public void g(int i16, int i17, boolean z16) {
    }

    /* renamed from: getBgPrepareStatus, reason: from getter */
    public final int getF139981q() {
        return this.f139981q;
    }

    public long getCurrentPlayMs() {
        return getPlayer().getCurrentPositionMs();
    }

    public long getDurationMs() {
        return getPlayer().getDurationMs();
    }

    public String getFTPPTag() {
        return p.a(getOnePlayContext(), null, 1, null) + ".MMVideoFrameLayout";
    }

    public final o63.b getMediaSource() {
        return this.mediaSource;
    }

    public final T getOnePlayContext() {
        T t16 = (T) this.onePlayContext;
        if (t16 != null) {
            return t16;
        }
        kotlin.jvm.internal.o.o("onePlayContext");
        throw null;
    }

    /* renamed from: getPlaySpeedRatio, reason: from getter */
    public float getF139976i() {
        return this.f139976i;
    }

    public final o getPlayer() {
        o oVar = this.player;
        if (oVar != null) {
            return oVar;
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    public final b getRenderView() {
        return this.renderView;
    }

    public final int getRenderViewScaleType() {
        return this.renderViewScaleType;
    }

    public void h(n nVar, g gVar) {
    }

    public void i(o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(getFTPPTag(), "FTPP.handleOnError() " + i16 + ' ' + i17 + " bgPrepareStatus:" + this.f139981q, null);
        if (i17 == 11030406) {
            ((q) getOnePlayContext()).e().f(i17);
        }
    }

    public void j(String invokeSource, int i16) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (this.isFirstFrameRendered) {
            m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered return for " + this.isFirstFrameRendered, null);
            return;
        }
        if (kotlin.jvm.internal.o.b(invokeSource, "startInternal")) {
            if (i16 == 2) {
                m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered rendered for " + i16, null);
                setFirstFrameRendered(true);
                setBgPrepareStatus(0);
                return;
            }
            m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + invokeSource + " return for " + i16, null);
            return;
        }
        if (!kotlin.jvm.internal.o.b(invokeSource, "onFirstFrameRendered")) {
            m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + invokeSource + " return for " + i16, null);
            return;
        }
        if (i16 == 0) {
            m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered onFirstFrameRendered", null);
            setFirstFrameRendered(true);
        } else {
            if (i16 == 1) {
                m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered background prepared first frame", null);
                setBgPrepareStatus(2);
                return;
            }
            m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + invokeSource + " return for " + i16, null);
        }
    }

    public void k(o mp5, s mediaInfo) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        m2.j(getFTPPTag(), "FTPP.handleOnPrepared", null);
        getOnePlayContext().getClass();
        getOnePlayContext().getClass();
        r(this, "onPrepared", 0L, 2, null);
    }

    public void l(o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
    }

    public void m() {
        m2.j(getFTPPTag(), "FTPP.onInfo#handleOnReplay()", null);
    }

    public void n(int i16, int i17) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean q() {
        int state = getPlayer().getState();
        switch (state) {
            case 0:
            case 11:
                String str = z.f182616a;
                return true;
            case 1:
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
                m2.j(getFTPPTag(), "pause return for state:" + state, null);
                return true;
            case 3:
            case 4:
                t();
                return true;
            case 5:
                Object obj = this.renderView;
                Surface surface = ((q) getOnePlayContext()).f277647b;
                d dVar = this.f139977m;
                dVar.f300300d = null;
                if ((obj instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) obj : null) == null) {
                    m2.j(dVar.b(), "captureFrame return for renderView:" + obj + '.', null);
                } else {
                    if ((surface == null || surface.isValid()) ? false : true) {
                        m2.j(dVar.b(), "captureFrame return for surface:" + surface + " isValid:" + surface.isValid() + '.', null);
                    } else {
                        m2.j(dVar.b(), "captureFrame begin.", null);
                        if (obj instanceof SurfaceView) {
                            try {
                                h0 h0Var = new h0();
                                int width = ((MMSurfaceViewRender) obj).getWidth();
                                int height = ((MMSurfaceViewRender) obj).getHeight();
                                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(config);
                                ThreadLocal threadLocal = c.f279565a;
                                arrayList.add(Integer.valueOf(height));
                                arrayList.add(Integer.valueOf(width));
                                Object obj2 = new Object();
                                Collections.reverse(arrayList);
                                ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/mmplayer/render/MMSurfaceViewSwitchHelper", "captureFrame", "(Lcom/tencent/mm/plugin/mmplayer/render/IMMRenderView;Landroid/view/Surface;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/mmplayer/render/MMSurfaceViewSwitchHelper", "captureFrame", "(Lcom/tencent/mm/plugin/mmplayer/render/IMMRenderView;Landroid/view/Surface;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                                h0Var.f292782d = bitmapCreateBitmap;
                                PixelCopy.request((SurfaceView) obj, bitmapCreateBitmap, new lt0.a(dVar, h0Var), new Handler(Looper.getMainLooper()));
                            } catch (Throwable th6) {
                                m2.s("MMSurfaceViewSwitchHelper", "captureFrame e:" + th6, null);
                            }
                        } else if (obj instanceof TextureView) {
                            dVar.f300301e = ((MMSurfaceViewRender) obj).getBitmap();
                        }
                    }
                }
                getPlayer().pause();
                m2.j(getFTPPTag(), "FTPP.handleOnPause", null);
                return true;
            case 6:
            default:
                return true;
        }
    }

    public final void s() {
        Surface surface = ((q) getOnePlayContext()).f277647b;
        boolean z16 = true;
        if (((surface == null || surface.isValid()) ? false : true) && !this.isOnlyAudio) {
            String fTPPTag = getFTPPTag();
            StringBuilder sb6 = new StringBuilder("startInternal return for surface:");
            sb6.append(((q) getOnePlayContext()).f277647b);
            sb6.append(" isValid:");
            Surface surface2 = ((q) getOnePlayContext()).f277647b;
            sb6.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
            m2.j(fTPPTag, sb6.toString(), null);
            return;
        }
        int state = getPlayer().getState();
        if (state != 4 && state != 5 && state != 6 && state != 7) {
            z16 = false;
        }
        if (!z16) {
            m2.j(getFTPPTag(), "startInternal return for state:" + getPlayer().getState(), null);
            return;
        }
        getOnePlayContext().getClass();
        m2.j(getFTPPTag(), "startInternal playerStatus:" + getPlayer().getState() + " bgPrepareStatus:" + this.f139981q, null);
        getOnePlayContext().getClass();
        getPlayer().start();
        m2.j(getFTPPTag(), "FTPP.handleOnStart", null);
    }

    public final void setBgPrepareStatus(int i16) {
        m2.j(getFTPPTag(), "setBgPrepareStatus " + i16 + ' ', null);
        this.f139981q = i16;
    }

    public void setFirstFrameRendered(boolean z16) {
        this.isFirstFrameRendered = z16;
    }

    public final void setMediaSource(o63.b bVar) {
        this.mediaSource = bVar;
    }

    public final void setOnePlayContext(T t16) {
        kotlin.jvm.internal.o.g(t16, "<set-?>");
        this.onePlayContext = t16;
    }

    public final void setOnlyAudio(boolean z16) {
        this.isOnlyAudio = z16;
    }

    public void setPlaySpeedRatio(float f16) {
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("setPlaySpeed: ratio = ");
        sb6.append(f16);
        sb6.append(", mediaId = ");
        o63.b bVar = this.mediaSource;
        sb6.append(bVar != null ? bVar.f316882a : null);
        m2.j(fTPPTag, sb6.toString(), null);
        getPlayer().setPlaySpeedRatio(f16);
        this.f139976i = f16;
    }

    public final void setPlayer(o oVar) {
        kotlin.jvm.internal.o.g(oVar, "<set-?>");
        this.player = oVar;
    }

    public final void setRenderView(b bVar) {
        this.renderView = bVar;
    }

    public final void setRenderViewScaleType(int i16) {
        this.renderViewScaleType = i16;
    }

    public final void setScaleType(int i16) {
        m2.j(getFTPPTag(), "setScaleType scaleType:" + i16, null);
        this.renderViewScaleType = i16;
        b bVar = this.renderView;
        if (bVar != null) {
            bVar.setScaleType(i16);
        }
    }

    public void t() {
        setFirstFrameRendered(false);
        setBgPrepareStatus(0);
        getPlayer().stop();
        getPlayer().reset();
        d dVar = this.f139977m;
        m2.j(dVar.b(), "detach captureBitmap:" + dVar.f300301e + " defaultBitmap:" + dVar.f300300d, null);
        dVar.f300302f = false;
        dVar.f300300d = null;
        dVar.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMVideoFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f139975h = new a(this);
        this.f139976i = 1.0f;
        this.f139977m = new d(this);
        o(this, null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMVideoFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f139975h = new a(this);
        this.f139976i = 1.0f;
        this.f139977m = new d(this);
        o(this, null, 1, null);
    }
}
