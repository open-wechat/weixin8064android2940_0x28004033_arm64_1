package com.tencent.mm.plugin.thumbplayer.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import d74.f;
import d74.g;
import d74.h;
import d74.i;
import d74.j;
import d74.t;
import d74.u;
import di5.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import r64.a;
import u64.h0;
import x64.e;
import y64.g0;
import y64.v;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0006\u0085\u0001B\u001e\b\u0016\u0012\u0006\u0010~\u001a\u00020}\u0012\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f\u00a2\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001B'\b\u0016\u0012\u0006\u0010~\u001a\u00020}\u0012\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f\u0012\u0007\u0010\u0083\u0001\u001a\u00020\u001c\u00a2\u0006\u0006\b\u0081\u0001\u0010\u0084\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010K\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR6\u0010[\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bc\u0010]\u001a\u0004\bd\u0010_\"\u0004\be\u0010aR$\u0010n\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010z\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bw\u0010.\u001a\u0004\bx\u00100\"\u0004\by\u00102R\u001a\u0010{\u001a\u00020\u001c8\u0006X\u0086D\u00a2\u0006\f\n\u0004\b{\u0010\u001e\u001a\u0004\b|\u0010 \u00a8\u0006\u0086\u0001"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/MMMvVideoLayout;", "Landroid/widget/FrameLayout;", "", "enable", "Loh5/f0;", "setEnableEffect", "Ld74/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setFirstFrameDrawCallback", "", "interval", "setProgressUpdateInterval", "Ly64/v;", "e", "Ly64/v;", "getCurrentPlayer", "()Ly64/v;", "setCurrentPlayer", "(Ly64/v;)V", "currentPlayer", "Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "f", "Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "getTextureView", "()Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "setTextureView", "(Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;)V", "textureView", "", "g", "I", "getCurrentPlayIndex", "()I", "setCurrentPlayIndex", "(I)V", "currentPlayIndex", "", "Lr64/a;", "h", "Ljava/util/List;", "getMediaInfoList", "()Ljava/util/List;", "setMediaInfoList", "(Ljava/util/List;)V", "mediaInfoList", "i", "J", "getTotalLength", "()J", "setTotalLength", "(J)V", "totalLength", "Lcom/tencent/mm/sdk/platformtools/q3;", "m", "Lcom/tencent/mm/sdk/platformtools/q3;", "getPlayTimer", "()Lcom/tencent/mm/sdk/platformtools/q3;", "setPlayTimer", "(Lcom/tencent/mm/sdk/platformtools/q3;)V", "playTimer", "Lu64/h0;", "n", "Lu64/h0;", "getEffector", "()Lu64/h0;", "setEffector", "(Lu64/h0;)V", "effector", "Ld74/u;", "o", "Ld74/u;", "getMediaChangeListener", "()Ld74/u;", "setMediaChangeListener", "(Ld74/u;)V", "mediaChangeListener", "Ld74/t;", "p", "Ld74/t;", "getMvMusicProxy", "()Ld74/t;", "setMvMusicProxy", "(Ld74/t;)V", "mvMusicProxy", "Lkotlin/Function2;", BaseSwitches.V, "Ldi5/p;", "getOnProgressUpdate", "()Ldi5/p;", "setOnProgressUpdate", "(Ldi5/p;)V", "onProgressUpdate", "w", "Z", "getPauseVideoOnPlay", "()Z", "setPauseVideoOnPlay", "(Z)V", "pauseVideoOnPlay", "x", "getLogFrameRender", "setLogFrameRender", "logFrameRender", "Ly64/g0;", "y", "Ly64/g0;", "getPlayerActionListener", "()Ly64/g0;", "setPlayerActionListener", "(Ly64/g0;)V", "playerActionListener", "Lx64/e;", "z", "Lx64/e;", "getReportInfo", "()Lx64/e;", "setReportInfo", "(Lx64/e;)V", "reportInfo", "B", "getLastPauseMvPosition", "setLastPauseMvPosition", "lastPauseMvPosition", "COMPLETE", "getCOMPLETE", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "d74/f", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MMMvVideoLayout extends FrameLayout {
    public long A;

    /* renamed from: B, reason: from kotlin metadata */
    public long lastPauseMvPosition;

    /* renamed from: d, reason: collision with root package name */
    public final String f164517d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public v currentPlayer;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public MMThumbPlayerTextureView textureView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int currentPlayIndex;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public List mediaInfoList;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public long totalLength;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public q3 playTimer;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public h0 effector;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public u mediaChangeListener;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public t mvMusicProxy;

    /* renamed from: q, reason: collision with root package name */
    public SurfaceTexture f164527q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f164528r;

    /* renamed from: s, reason: collision with root package name */
    public SurfaceTexture f164529s;

    /* renamed from: t, reason: collision with root package name */
    public Surface f164530t;

    /* renamed from: u, reason: collision with root package name */
    public long f164531u;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public p onProgressUpdate;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public volatile boolean pauseVideoOnPlay;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public volatile boolean logFrameRender;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public g0 playerActionListener;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public e reportInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMMvVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f164517d = "MicroMsg.TP.MMMvVideoLayout@" + hashCode();
        this.effector = new h0();
        this.f164528r = true;
        this.f164531u = 200L;
        this.reportInfo = new e();
        this.A = -1L;
        this.lastPauseMvPosition = -1L;
        a();
    }

    public static void d(MMMvVideoLayout mMMvVideoLayout, boolean z16, boolean z17, int i16, Object obj) {
        v vVar;
        a aVar;
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        t tVar = mMMvVideoLayout.mvMusicProxy;
        if (tVar == null || (vVar = mMMvVideoLayout.currentPlayer) == null || (aVar = vVar.f432461d) == null) {
            return;
        }
        long currentPosition = tVar.getCurrentPosition();
        long j16 = aVar.f342878n;
        long j17 = aVar.f342879o;
        long j18 = j16 + j17;
        if (!z16) {
            q3 q3Var = mMMvVideoLayout.playTimer;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            q3 q3Var2 = mMMvVideoLayout.playTimer;
            if (q3Var2 != null) {
                q3Var2.sendEmptyMessageAtTime(0, SystemClock.uptimeMillis() + j17);
            }
        } else if (j18 > currentPosition) {
            j17 = j18 - currentPosition;
            q3 q3Var3 = mMMvVideoLayout.playTimer;
            if (q3Var3 != null) {
                q3Var3.removeCallbacksAndMessages(null);
            }
            q3 q3Var4 = mMMvVideoLayout.playTimer;
            if (q3Var4 != null) {
                q3Var4.sendEmptyMessageAtTime(0, SystemClock.uptimeMillis() + j17);
            }
        } else {
            j17 = 0;
        }
        if (z17) {
            m2.j(mMMvVideoLayout.f164517d, "updateCompleteTimer currentMusicPosition:" + currentPosition + " endPosition:" + j18 + " waitTime:" + j17, null);
        }
    }

    public final void a() {
        this.reportInfo.f421143a = this.effector.f370308c;
        MMThumbPlayerTextureView mMThumbPlayerTextureView = new MMThumbPlayerTextureView(getContext());
        this.textureView = mMThumbPlayerTextureView;
        mMThumbPlayerTextureView.setTextureListenerCallback(new f(this));
        MMThumbPlayerTextureView mMThumbPlayerTextureView2 = this.textureView;
        if (mMThumbPlayerTextureView2 != null) {
            mMThumbPlayerTextureView2.setAlpha(1.0f);
        }
        this.playTimer = new q3(Looper.getMainLooper(), new g(this));
        if (this.f164528r) {
            b();
        }
    }

    public final void b() {
        this.effector.d(new h(this));
        h0 h0Var = this.effector;
        i iVar = new i(this);
        h0Var.getClass();
        h0Var.D = iVar;
        this.effector.f370307b = new j(this);
    }

    public final String c() {
        StringBuilder sb6 = new StringBuilder();
        v vVar = this.currentPlayer;
        sb6.append(vVar != null ? vVar.w() : null);
        sb6.append(" layout:");
        sb6.append(hashCode());
        sb6.append(" currentPlayIndex:");
        sb6.append(this.currentPlayIndex);
        return sb6.toString();
    }

    public final int getCOMPLETE() {
        return 0;
    }

    public final int getCurrentPlayIndex() {
        return this.currentPlayIndex;
    }

    public final v getCurrentPlayer() {
        return this.currentPlayer;
    }

    public final h0 getEffector() {
        return this.effector;
    }

    public final long getLastPauseMvPosition() {
        return this.lastPauseMvPosition;
    }

    public final boolean getLogFrameRender() {
        return this.logFrameRender;
    }

    public final u getMediaChangeListener() {
        return this.mediaChangeListener;
    }

    public final List<a> getMediaInfoList() {
        return this.mediaInfoList;
    }

    public final t getMvMusicProxy() {
        return this.mvMusicProxy;
    }

    public final p getOnProgressUpdate() {
        return this.onProgressUpdate;
    }

    public final boolean getPauseVideoOnPlay() {
        return this.pauseVideoOnPlay;
    }

    public final q3 getPlayTimer() {
        return this.playTimer;
    }

    public final g0 getPlayerActionListener() {
        return this.playerActionListener;
    }

    public final e getReportInfo() {
        return this.reportInfo;
    }

    public final MMThumbPlayerTextureView getTextureView() {
        return this.textureView;
    }

    public final long getTotalLength() {
        return this.totalLength;
    }

    public final void setCurrentPlayIndex(int i16) {
        this.currentPlayIndex = i16;
    }

    public final void setCurrentPlayer(v vVar) {
        this.currentPlayer = vVar;
    }

    public final void setEffector(h0 h0Var) {
        o.g(h0Var, "<set-?>");
        this.effector = h0Var;
    }

    public final void setEnableEffect(boolean z16) {
        m2.j(this.f164517d, "setEnableEffect:" + z16 + ", enableEffect:" + this.f164528r + ", surfaceTexture:" + this.f164527q, null);
        if (this.f164528r != z16) {
            this.f164528r = z16;
            if (z16) {
                MMThumbPlayerTextureView mMThumbPlayerTextureView = this.textureView;
                if (mMThumbPlayerTextureView != null) {
                    mMThumbPlayerTextureView.setScaleType(2);
                }
                MMThumbPlayerTextureView mMThumbPlayerTextureView2 = this.textureView;
                ViewGroup.LayoutParams layoutParams = mMThumbPlayerTextureView2 != null ? mMThumbPlayerTextureView2.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.width = -1;
                }
                MMThumbPlayerTextureView mMThumbPlayerTextureView3 = this.textureView;
                ViewGroup.LayoutParams layoutParams2 = mMThumbPlayerTextureView3 != null ? mMThumbPlayerTextureView3.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.height = -1;
                }
                MMThumbPlayerTextureView mMThumbPlayerTextureView4 = this.textureView;
                if (mMThumbPlayerTextureView4 != null) {
                    mMThumbPlayerTextureView4.requestLayout();
                }
                b();
            }
        }
    }

    public final void setFirstFrameDrawCallback(d74.e listener) {
        o.g(listener, "listener");
    }

    public final void setLastPauseMvPosition(long j16) {
        this.lastPauseMvPosition = j16;
    }

    public final void setLogFrameRender(boolean z16) {
        this.logFrameRender = z16;
    }

    public final void setMediaChangeListener(u uVar) {
        this.mediaChangeListener = uVar;
    }

    public final void setMediaInfoList(List<? extends a> list) {
        this.mediaInfoList = list;
    }

    public final void setMvMusicProxy(t tVar) {
        this.mvMusicProxy = tVar;
    }

    public final void setOnProgressUpdate(p pVar) {
        this.onProgressUpdate = pVar;
    }

    public final void setPauseVideoOnPlay(boolean z16) {
        this.pauseVideoOnPlay = z16;
    }

    public final void setPlayTimer(q3 q3Var) {
        this.playTimer = q3Var;
    }

    public final void setPlayerActionListener(g0 g0Var) {
        this.playerActionListener = g0Var;
    }

    public final void setProgressUpdateInterval(long j16) {
        if (j16 > 0) {
            this.f164531u = j16;
        }
    }

    public final void setReportInfo(e eVar) {
        o.g(eVar, "<set-?>");
        this.reportInfo = eVar;
    }

    public final void setTextureView(MMThumbPlayerTextureView mMThumbPlayerTextureView) {
        this.textureView = mMThumbPlayerTextureView;
    }

    public final void setTotalLength(long j16) {
        this.totalLength = j16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMMvVideoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164517d = "MicroMsg.TP.MMMvVideoLayout@" + hashCode();
        this.effector = new h0();
        this.f164528r = true;
        this.f164531u = 200L;
        this.reportInfo = new e();
        this.A = -1L;
        this.lastPauseMvPosition = -1L;
        a();
    }
}
