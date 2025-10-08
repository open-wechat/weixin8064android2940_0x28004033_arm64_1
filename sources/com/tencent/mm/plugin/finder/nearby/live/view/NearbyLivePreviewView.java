package com.tencent.mm.plugin.finder.nearby.live.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.LiveRoomPlayStatusStruct;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.MMPAGView;
import com.tencent.mm.view.ratio.RatioLayout;
import d05.u;
import d05.z;
import dc5.f;
import di5.l;
import di5.p;
import dl.x00;
import fg2.a;
import g82.b;
import ha0.e;
import java.util.LinkedList;
import k62.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ld2.g2;
import md2.j4;
import md2.k4;
import mz.m;
import ni0.g;
import nt0.kc;
import nz.q;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;
import pp2.k9;
import qg2.j;
import qg2.k;
import rg0.j1;
import sf2.f1;
import v52.a5;
import vi0.g0;
import wd2.e4;
import wq4.b02;
import wq4.hu1;
import wq4.jp1;
import wq4.q04;
import wq4.rz3;
import wq4.tz3;
import wq4.uz3;
import wq4.xz3;
import x52.nl;
import x61.x0;
import xh0.d0;
import xh0.t;
import xh0.w;
import xm2.w3;
import y62.zm;
import yc2.y4;
import yh0.i;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001YB\u001b\b\u0016\u0012\u0006\u0010R\u001a\u00020Q\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u00a2\u0006\u0004\bU\u0010VB#\b\u0016\u0012\u0006\u0010R\u001a\u00020Q\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u0012\u0006\u0010W\u001a\u00020\u0010\u00a2\u0006\u0004\bU\u0010XJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0017J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016R$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010>\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010A\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR!\u0010J\u001a\b\u0012\u0004\u0012\u00020F0E8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010G\u001a\u0004\bH\u0010IR\"\u0010N\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010@\u001a\u0004\bL\u0010B\"\u0004\bM\u0010DR\"\u0010O\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bO\u0010@\u001a\u0004\bO\u0010B\"\u0004\bP\u0010D\u00a8\u0006Z"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/view/NearbyLivePreviewView;", "Landroid/widget/FrameLayout;", "Ldc5/f;", "", "getLivePlayer", "", "getStreamId", "Lfg2/a;", "mediaSource", "Loh5/f0;", "setMediaSource", "getMediaSource", "", "getBindFeedId", "", "getVideoRatioWH", "", "getVideoWidth", "getVideoHeight", "scaleMode", "setScaleMode", "volume", x0.NAME, "", "isMute", "setMute", "reuse", "setIsReuse", "Landroid/view/View;", "getCoverView", "Landroid/view/TextureView;", "getTextureView", "Lxh0/w;", "d", "Lxh0/w;", "getPlayer", "()Lxh0/w;", "setPlayer", "(Lxh0/w;)V", "player", "Lxm2/w3;", "e", "Lxm2/w3;", "getRenderView", "()Lxm2/w3;", "setRenderView", "(Lxm2/w3;)V", "renderView", "Landroid/graphics/SurfaceTexture;", "f", "Landroid/graphics/SurfaceTexture;", "getRenderSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "setRenderSurfaceTexture", "(Landroid/graphics/SurfaceTexture;)V", "renderSurfaceTexture", "x", "I", "getPlayStatus", "()I", "setPlayStatus", "(I)V", "playStatus", "B", "Z", "isFirstFrameRendered", "()Z", "setFirstFrameRendered", "(Z)V", "Ljava/util/LinkedList;", "Lwq4/xz3;", "Loh5/g;", "getEnterLiveStep", "()Ljava/util/LinkedList;", "enterLiveStep", "L", "i", "setPauseToRemovePlayer", "isPauseToRemovePlayer", "isReusePlayer", "setReusePlayer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "qg2/g", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class NearbyLivePreviewView extends FrameLayout implements f {
    public long A;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isFirstFrameRendered;
    public int C;
    public int D;
    public float E;
    public long F;
    public final IListener G;
    public g H;

    /* renamed from: I, reason: from kotlin metadata */
    public final oh5.g enterLiveStep;

    /* renamed from: J */
    public rz3 f114608J;
    public String K;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isPauseToRemovePlayer;
    public int M;

    /* renamed from: d, reason: from kotlin metadata */
    public w player;

    /* renamed from: e, reason: from kotlin metadata */
    public w3 renderView;

    /* renamed from: f, reason: from kotlin metadata */
    public SurfaceTexture renderSurfaceTexture;

    /* renamed from: g */
    public MMPAGView f114612g;

    /* renamed from: h */
    public RatioLayout f114613h;

    /* renamed from: i */
    public LiveVoiceRoomLayoutView f114614i;

    /* renamed from: m */
    public a f114615m;

    /* renamed from: n */
    public int f114616n;

    /* renamed from: o */
    public boolean f114617o;

    /* renamed from: p */
    public boolean f114618p;

    /* renamed from: q */
    public boolean f114619q;

    /* renamed from: r */
    public boolean f114620r;

    /* renamed from: s */
    public di5.a f114621s;

    /* renamed from: t */
    public di5.a f114622t;

    /* renamed from: u */
    public p f114623u;

    /* renamed from: v */
    public qf f114624v;

    /* renamed from: w */
    public q2 f114625w;

    /* renamed from: x, reason: from kotlin metadata */
    public int playStatus;

    /* renamed from: y */
    public int f114627y;

    /* renamed from: z */
    public String f114628z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLivePreviewView(Context context) {
        super(context);
        o.g(context, "context");
        this.f114618p = true;
        this.f114619q = true;
        this.f114628z = "";
        final b0 b0Var = b0.f50648d;
        this.G = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView$voipCallEvent$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                if (!j1.a()) {
                    return false;
                }
                StringBuilder sb6 = new StringBuilder("voipCallEvent event:");
                x00 x00Var = event.f52286g;
                sb6.append(x00Var.f214525b);
                m2.j("NearbyLivePreviewView", sb6.toString(), null);
                if (x00Var.f214525b == 3) {
                    this.f114629d.setMute(true);
                }
                return true;
            }
        };
        this.enterLiveStep = h.a(qg2.h.f336906d);
        this.K = "";
        n();
    }

    public static final void a(NearbyLivePreviewView nearbyLivePreviewView) throws JSONException {
        f1 f1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        Context context = nearbyLivePreviewView.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        if (context == null) {
            context = w1.f97146a.b();
        }
        String strH = nearbyLivePreviewView.h(context);
        xz3 xz3Var = (xz3) n0.X(nearbyLivePreviewView.getEnterLiveStep());
        long j16 = 0;
        long j17 = xz3Var != null ? xz3Var.getLong(1) : 0L;
        long jElapsedRealtime = j17 > 0 ? SystemClock.elapsedRealtime() - j17 : 0L;
        nearbyLivePreviewView.r("externalDataReport player:" + nearbyLivePreviewView.player + ",commentScene:" + strH + ", firstFrameDuration:" + jElapsedRealtime + '!');
        w wVar = nearbyLivePreviewView.player;
        if (wVar != null) {
            t tVar = (t) wVar;
            tVar.e(strH, nearbyLivePreviewView.K, jElapsedRealtime);
            j4 j4Var = j4.f304079a;
            a aVar = nearbyLivePreviewView.f114615m;
            if (aVar != null && (f1Var = aVar.f229043c) != null && (feedObject = f1Var.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
                j16 = liveInfo.getLong(0);
            }
            j4Var.K(strH, j16, nearbyLivePreviewView.K, jElapsedRealtime, nearbyLivePreviewView.getEnterLiveStep(), tVar.i(), (64 & 64) != 0 ? "" : null);
        }
        nearbyLivePreviewView.getEnterLiveStep().clear();
    }

    public static final void b(NearbyLivePreviewView nearbyLivePreviewView) {
        f1 f1Var;
        nearbyLivePreviewView.r("notifyLiveFinish");
        nearbyLivePreviewView.f114620r = true;
        a aVar = nearbyLivePreviewView.f114615m;
        if (aVar != null && (f1Var = aVar.f229043c) != null) {
            k4 k4Var = k4.f304092a;
            jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
            k4.D2(k4Var, liveInfo != null ? liveInfo.getLong(0) : 0L, f1Var.getFeedObject().getUserName(), 2, 0, 8, null);
        }
        di5.a aVar2 = nearbyLivePreviewView.f114622t;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    private final LinkedList<xz3> getEnterLiveStep() {
        return (LinkedList) this.enterLiveStep.getValue();
    }

    public static final void v(NearbyLivePreviewView nearbyLivePreviewView, int i16, String str) {
        f1 f1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        w wVar = nearbyLivePreviewView.player;
        if (wVar != null) {
            w.s(wVar, false, false, false, 6, null);
        }
        a aVar = nearbyLivePreviewView.f114615m;
        rz3 rz3Var = null;
        if (aVar != null && (f1Var = aVar.f229043c) != null && (feedObject = f1Var.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null && (tz3Var = (tz3) liveInfo.getCustom(23)) != null && (gVar = tz3Var.f411177m) != null) {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar.g());
            rz3Var = uz3Var.f412116f;
        }
        nearbyLivePreviewView.u(str, i16, rz3Var, "restart", true);
    }

    public final void c() {
        int height;
        if (f()) {
            w wVar = this.player;
            if (wVar != null) {
                ((t) wVar).K(1);
            }
            RatioLayout ratioLayout = this.f114613h;
            if (ratioLayout == null) {
                o.o("decorateView");
                throw null;
            }
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            int width = viewGroup != null ? viewGroup.getWidth() : 0;
            ViewParent parent2 = getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            height = viewGroup2 != null ? viewGroup2.getHeight() : 0;
            StringBuilder sb6 = new StringBuilder("checkLinkMicMode videoWidth: ");
            sb6.append(this.C);
            sb6.append(" videoHeight: ");
            sb6.append(this.D);
            sb6.append(" parentHeight: ");
            sb6.append(height);
            sb6.append(" parentWidth: ");
            sb6.append(width);
            sb6.append(" visibility: ");
            RatioLayout ratioLayout2 = this.f114613h;
            if (ratioLayout2 == null) {
                o.o("decorateView");
                throw null;
            }
            sb6.append(Integer.valueOf(ratioLayout2.getVisibility()));
            m2.j("NearbyLivePreviewView", sb6.toString(), null);
            if (height > 0 && width > 0) {
                int i16 = (int) (width * (this.D / this.C));
                ratioLayout.getLayoutParams().height = i16;
                ratioLayout.getLayoutParams().width = width;
                m2.j("NearbyLivePreviewView", "checkLinkMicMode portrait, width: " + width + " realHeight: " + i16, null);
                ratioLayout.requestLayout();
                qf qfVar = this.f114624v;
                if (qfVar != null) {
                    qfVar.o(new Point(width, i16));
                }
            }
        } else {
            w wVar2 = this.player;
            if (wVar2 != null) {
                ((t) wVar2).K(0);
            }
            RatioLayout ratioLayout3 = this.f114613h;
            if (ratioLayout3 == null) {
                o.o("decorateView");
                throw null;
            }
            ViewParent parent3 = getParent();
            ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            int width2 = viewGroup3 != null ? viewGroup3.getWidth() : 0;
            ViewParent parent4 = getParent();
            ViewGroup viewGroup4 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
            height = viewGroup4 != null ? viewGroup4.getHeight() : 0;
            StringBuilder sb7 = new StringBuilder("checkLinkMicMode videoWidth: ");
            sb7.append(this.C);
            sb7.append(" videoHeight: ");
            sb7.append(this.D);
            sb7.append(" parentHeight: ");
            sb7.append(height);
            sb7.append(" parentWidth: ");
            sb7.append(width2);
            sb7.append(" visibility: ");
            RatioLayout ratioLayout4 = this.f114613h;
            if (ratioLayout4 == null) {
                o.o("decorateView");
                throw null;
            }
            sb7.append(Integer.valueOf(ratioLayout4.getVisibility()));
            m2.j("NearbyLivePreviewView", sb7.toString(), null);
            if (height > 0 && width2 > 0) {
                float f16 = width2;
                float f17 = height;
                if (this.E > f16 / f17) {
                    int i17 = (int) (f17 * (this.C / this.D));
                    ratioLayout3.getLayoutParams().width = i17;
                    ratioLayout3.getLayoutParams().height = height;
                    ratioLayout3.requestLayout();
                    qf qfVar2 = this.f114624v;
                    if (qfVar2 != null) {
                        qfVar2.o(new Point(i17, height));
                    }
                    m2.j("NearbyLivePreviewView", "checkLinkMicMode land, realWidth: " + i17 + " height: " + height, null);
                } else {
                    int i18 = (int) (f16 * (this.D / this.C));
                    ratioLayout3.getLayoutParams().height = i18;
                    ratioLayout3.getLayoutParams().width = width2;
                    m2.j("NearbyLivePreviewView", "checkLinkMicMode portrait, width: " + width2 + " realHeight: " + i18, null);
                    ratioLayout3.requestLayout();
                    qf qfVar3 = this.f114624v;
                    if (qfVar3 != null) {
                        qfVar3.o(new Point(width2, i18));
                    }
                }
            }
        }
        qf qfVar4 = this.f114624v;
        if (qfVar4 != null) {
            qfVar4.c(this.C, this.D);
        }
    }

    @Override // dc5.f
    public View e() {
        Object parent = getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    @Override // dc5.f
    public boolean f() {
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((n) nl.B).getValue()).p()).intValue();
        StringBuilder sb6 = new StringBuilder("isNeedNewLandscapeRenderFitMode abTest: ");
        sb6.append(iIntValue);
        sb6.append(" videoRatioWH: ");
        sb6.append(this.E);
        sb6.append(" support_screen_rotate: ");
        rz3 rz3Var = this.f114608J;
        sb6.append(rz3Var != null ? Integer.valueOf(rz3Var.f409441s) : null);
        r(sb6.toString());
        if (iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            rz3 rz3Var2 = this.f114608J;
            if ((rz3Var2 != null ? rz3Var2.f409441s : 0) != 0) {
                return false;
            }
            float f16 = this.E;
            if (f16 < 1.0f || f16 >= 1.25f) {
                return false;
            }
        } else if (iIntValue == 2) {
            rz3 rz3Var3 = this.f114608J;
            if ((rz3Var3 != null ? rz3Var3.f409441s : 0) != 0) {
                return false;
            }
            float f17 = this.E;
            if (f17 < 1.25f || f17 >= 1.71f) {
                return false;
            }
        } else if (iIntValue == 3) {
            float f18 = this.E;
            if (f18 < 1.0f || f18 >= 1.25f) {
                return false;
            }
        } else if (iIntValue == 4) {
            float f19 = this.E;
            if (f19 < 1.25f || f19 >= 1.71f) {
                return false;
            }
        } else if (iIntValue != 5 || this.E < 1.0f) {
            return false;
        }
        return true;
    }

    @Override // dc5.f
    public void g(Rect currentRect) {
        o.g(currentRect, "currentRect");
        qf qfVar = this.f114624v;
        if (qfVar != null) {
            qfVar.b(new Point(currentRect.width(), currentRect.height()));
        }
    }

    @Override // dc5.f
    public long getBindFeedId() {
        f1 f1Var;
        a aVar = this.f114615m;
        if (aVar == null || (f1Var = aVar.f229043c) == null) {
            return 0L;
        }
        return f1Var.getItemId();
    }

    @Override // dc5.f
    public View getCoverView() {
        RatioLayout ratioLayout = this.f114613h;
        if (ratioLayout != null) {
            return ratioLayout;
        }
        o.o("decorateView");
        throw null;
    }

    @Override // dc5.f
    public Object getLivePlayer() {
        return this.player;
    }

    /* renamed from: getMediaSource, reason: from getter */
    public final a getF114615m() {
        return this.f114615m;
    }

    @Override // dc5.f
    public int getPlayStatus() {
        return this.playStatus;
    }

    public final w getPlayer() {
        return this.player;
    }

    public final SurfaceTexture getRenderSurfaceTexture() {
        SurfaceTexture surfaceTexture = this.renderSurfaceTexture;
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        o.o("renderSurfaceTexture");
        throw null;
    }

    public final w3 getRenderView() {
        w3 w3Var = this.renderView;
        if (w3Var != null) {
            return w3Var;
        }
        o.o("renderView");
        throw null;
    }

    @Override // dc5.f
    public String getStreamId() {
        g0 g0Var = g0.f381988a;
        w wVar = this.player;
        return g0Var.d(wVar != null ? ((t) wVar).f423681m : null);
    }

    @Override // dc5.f
    public TextureView getTextureView() {
        w3 renderView = getRenderView();
        if (renderView != null) {
            return renderView.getVideoView();
        }
        return null;
    }

    @Override // dc5.f
    /* renamed from: getVideoHeight, reason: from getter */
    public int getD() {
        return this.D;
    }

    @Override // dc5.f
    /* renamed from: getVideoRatioWH, reason: from getter */
    public float getE() {
        return this.E;
    }

    @Override // dc5.f
    /* renamed from: getVideoWidth, reason: from getter */
    public int getC() {
        return this.C;
    }

    public final String h(Context context) {
        ((m) ((q) bv4.n0.c(q.class))).getClass();
        String strValueOf = ex1.a.f224471n;
        if (context instanceof AppCompatActivity) {
            if (strValueOf == null || strValueOf.length() == 0) {
                AppCompatActivity activity = (AppCompatActivity) context;
                o.g(activity, "activity");
                int a16 = ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).f126830m;
                if (a16 == 0 && (context instanceof MMFinderUI)) {
                    a16 = ((MMFinderUI) context).getA();
                }
                if (a16 != 0) {
                    strValueOf = String.valueOf(a16);
                }
            }
        }
        o.d(strValueOf);
        return strValueOf;
    }

    @Override // dc5.f
    /* renamed from: i, reason: from getter */
    public boolean getIsPauseToRemovePlayer() {
        return this.isPauseToRemovePlayer;
    }

    @Override // dc5.f
    /* renamed from: isMute, reason: from getter */
    public boolean getF114619q() {
        return this.f114619q;
    }

    @Override // dc5.f
    public boolean isPlaying() {
        w wVar = this.player;
        return wVar != null && ((t) wVar).u();
    }

    @Override // dc5.f
    /* renamed from: j, reason: from getter */
    public boolean getIsFirstFrameRendered() {
        return this.isFirstFrameRendered;
    }

    @Override // dc5.f
    public Object k() {
        setPauseToRemovePlayer(true);
        qf qfVar = this.f114624v;
        if (qfVar != null) {
            c.f286602a.b(getBindFeedId(), qfVar.g());
        }
        return d();
    }

    @Override // dc5.f
    public void l(di5.a aVar, di5.a aVar2, p pVar, l lVar) throws JSONException {
        rz3 rz3Var;
        String string;
        f1 f1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        jp1 liveInfo2;
        rz3 rz3Var2;
        com.tencent.mm.protobuf.g gVar;
        w wVar;
        f1 f1Var2;
        FinderItem feedObject2;
        jp1 liveInfo3;
        StringBuilder sb6 = new StringBuilder("start player:");
        sb6.append(this.player);
        sb6.append(" isPause:");
        sb6.append(this.f114617o);
        sb6.append(" mediaSource:");
        sb6.append(this.f114615m);
        sb6.append(",isFinishLive:");
        sb6.append(this.f114620r);
        sb6.append(",liveStatus:");
        a aVar3 = this.f114615m;
        sb6.append((aVar3 == null || (f1Var2 = aVar3.f229043c) == null || (feedObject2 = f1Var2.getFeedObject()) == null || (liveInfo3 = feedObject2.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo3.getInteger(2)));
        r(sb6.toString());
        if (!this.f114617o || (wVar = this.player) == null) {
            this.f114617o = false;
            if (this.f114615m == null) {
                m2.e("NearbyLivePreviewView", "start player return for mediaSource:" + this.f114615m, null);
                return;
            }
            this.f114621s = aVar;
            this.f114622t = aVar2;
            this.f114623u = pVar;
            qf qfVar = this.f114624v;
            if (qfVar != null) {
                qfVar.f102983x = lVar;
            }
            getRenderView().removeVideoView();
            getRenderView().addVideoView(new TextureView(getContext()));
            StringBuilder sb7 = new StringBuilder("start player: ");
            sb7.append(this.player);
            sb7.append(" hashCode=");
            w wVar2 = this.player;
            sb7.append(wVar2 != null ? wVar2.hashCode() : 0);
            sb7.append(" isAttach=");
            sb7.append(isAttachedToWindow());
            sb7.append(", hasStop=");
            sb7.append(this.f114618p);
            m2.j("NearbyLivePreviewView", sb7.toString(), null);
            w wVar3 = this.player;
            if (wVar3 != null) {
                w.L(wVar3, getRenderView(), null, 2, null);
            }
            w wVar4 = this.player;
            if (wVar4 != null) {
                ((t) wVar4).E(new qg2.g(this));
            }
            getRenderView().setVisibility(0);
            q2 q2Var = this.f114625w;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            setPlayStatus(1);
            this.f114625w = kotlinx.coroutines.l.d(us4.m.a(this), null, null, new qg2.o(this, null), 3, null);
            a aVar4 = this.f114615m;
            if (aVar4 != null) {
                FinderItem feedObject3 = aVar4.f229043c.getFeedObject();
                if (feedObject3 == null || (liveInfo2 = feedObject3.getLiveInfo()) == null) {
                    rz3Var = null;
                } else {
                    tz3 tz3Var = (tz3) liveInfo2.getCustom(23);
                    if (tz3Var == null || (gVar = tz3Var.f411177m) == null) {
                        rz3Var2 = null;
                    } else {
                        uz3 uz3Var = new uz3();
                        uz3Var.parseFrom(gVar.g());
                        rz3Var2 = uz3Var.f412116f;
                    }
                    rz3Var = rz3Var2;
                }
                w wVar5 = this.player;
                if (wVar5 != null) {
                    ((t) wVar5).C(g2.c(g2.f297647a, "NearbyLivePreviewView", true, null, rz3Var, 0, 0, 52, null));
                }
                u(b.f236753a.a(aVar4.f229046a, rz3Var), 1, rz3Var, "start", false);
                a aVar5 = this.f114615m;
                if (aVar5 == null || (f1Var = aVar5.f229043c) == null || (feedObject = f1Var.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = liveInfo.getString(22)) == null) {
                    string = "";
                }
                boolean z16 = !(string.length() == 0);
                m2.j("WaveJBM", "NearbyLivePreviewView set isLowDelayMode[" + z16 + "],gameAppId[" + string + ']', null);
                if (z16) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ProviderConstants.API_PATH, "setAudioJitterBufferFactory");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("controllerFactory", 0);
                    jSONObject.put("params", jSONObject2);
                    String string2 = jSONObject.toString();
                    o.f(string2, "toString(...)");
                    w wVar6 = this.player;
                    if (wVar6 != null) {
                        wVar6.callExperimentalAPI(string2);
                    }
                }
            }
        } else {
            if (wVar != null) {
                ((t) wVar).B();
            }
            q();
        }
        this.f114618p = false;
        this.G.alive();
    }

    public final MMActivity m(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof MMActivity)) {
            ViewParent parent = view.getParent();
            return m(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return (MMActivity) context;
    }

    public final void n() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        setRenderView(new w3(context));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f114613h = new RatioLayout(context2);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        addView(getRenderView(), layoutParams);
        FrameLayout frameLayout = new FrameLayout(getContext());
        RatioLayout ratioLayout = this.f114613h;
        if (ratioLayout == null) {
            o.o("decorateView");
            throw null;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        frameLayout.addView(ratioLayout, layoutParams3);
        addView(frameLayout, layoutParams2);
        View viewInflate = ad.b(getContext()).inflate(R.layout.dli, (ViewGroup) null);
        this.f114614i = (LiveVoiceRoomLayoutView) viewInflate.findViewById(R.id.qrr);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        int iR = yh0.c.R(false);
        int i16 = (iR == 5 || iR == 6) ? 2 : 0;
        a5 a5Var = (a5) u.f207372a.e(s00.x0.class).c(a5.class);
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        w wVarA3 = ((e4) a5Var).A3(context3, i16);
        this.player = wVarA3;
        ((t) wVarA3).d(true);
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).E(new qg2.g(this));
        }
        w wVar2 = this.player;
        if (wVar2 != null) {
            ((t) wVar2).K(0);
        }
        this.f114620r = false;
        setMute(true);
        RatioLayout ratioLayout2 = this.f114613h;
        if (ratioLayout2 == null) {
            o.o("decorateView");
            throw null;
        }
        qf qfVar = new qf(this, 1, ratioLayout2, this.f114614i, new j(this), null, 32, null);
        this.f114624v = qfVar;
        qfVar.f102982w = new k(this);
        r("init view:" + getRenderView() + " player:" + getRenderView());
    }

    public final void o() {
        String string;
        a aVar = this.f114615m;
        if (aVar != null) {
            LinkedList<q04> mediaList = FeedData.Companion.b(aVar.f229043c.getFeedObject()).getMediaList();
            q04 q04Var = mediaList != null ? (q04) n0.X(mediaList) : null;
            String string2 = q04Var != null ? q04Var.getString(16) : null;
            boolean z16 = x8.f182599a;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = q04Var != null ? q04Var.getString(20) : null;
            if (string3 == null) {
                string3 = "";
            }
            String strConcat = string2.concat(string3);
            if (x8.K0(strConcat)) {
                String string4 = q04Var != null ? q04Var.getString(1) : null;
                if (string4 == null) {
                    string4 = "";
                }
                if (q04Var == null || (string = q04Var.getString(19)) == null) {
                    string = "";
                }
                strConcat = string4.concat(string);
            }
            ld2.f.f297606a.b("", strConcat, this, new qg2.l(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        qf qfVar = this.f114624v;
        if (qfVar != null) {
            qfVar.q();
        }
        StringBuilder sb6 = new StringBuilder("onAttachedToWindow isPlaying: ");
        w wVar = this.player;
        sb6.append(wVar != null ? Boolean.valueOf(((t) wVar).u()) : null);
        r(sb6.toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb6 = new StringBuilder("onDetachedFromWindow isPlaying: ");
        w wVar = this.player;
        sb6.append(wVar != null ? Boolean.valueOf(((t) wVar).u()) : null);
        r(sb6.toString());
    }

    @Override // dc5.f
    public View p() {
        return this;
    }

    @Override // dc5.f
    public boolean pause() {
        r("pause");
        this.f114617o = true;
        StringBuilder sb6 = new StringBuilder("pause player: ");
        sb6.append(this.player);
        sb6.append(" hashCode: ");
        w wVar = this.player;
        sb6.append(wVar != null ? wVar.hashCode() : 0);
        m2.j("NearbyLivePreviewView", sb6.toString(), null);
        w wVar2 = this.player;
        if (wVar2 != null) {
            w.y(wVar2, false, 1, null);
        }
        return true;
    }

    public final void q() {
        this.isFirstFrameRendered = true;
        di5.a aVar = this.f114621s;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void r(String str) {
        f1 f1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        f1 f1Var2;
        FinderItem feedObject2;
        a aVar = this.f114615m;
        String strK = (aVar == null || (f1Var2 = aVar.f229043c) == null || (feedObject2 = f1Var2.getFeedObject()) == null) ? "NULL" : j42.w.k(feedObject2.getNickName(), 0, 0, 3, null);
        a aVar2 = this.f114615m;
        m2.j("NearbyLivePreviewView", strK + ' ' + ((aVar2 == null || (f1Var = aVar2.f229043c) == null || (feedObject = f1Var.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0))) + ' ' + hashCode() + " == " + str, null);
    }

    @Override // dc5.f
    public void release() {
        qf qfVar = this.f114624v;
        if (qfVar != null) {
            qfVar.m();
        }
        this.f114608J = null;
        r("release");
    }

    @Override // dc5.f
    public void resume() {
        if (this.f114617o) {
            this.f114617o = false;
            w wVar = this.player;
            if (wVar != null) {
                ((t) wVar).B();
            }
            q();
        }
    }

    @Override // dc5.f
    /* renamed from: s */
    public w d() {
        m2.s("NearbyLivePreviewView", "disConnectPlayer player:" + this.player, null);
        w wVar = this.player;
        if (wVar != null) {
            t tVar = (t) wVar;
            this.f114627y = tVar.E;
            this.f114628z = tVar.f423681m;
            this.A = tVar.j();
        }
        this.player = null;
        return wVar;
    }

    public final void setFirstFrameRendered(boolean z16) {
        this.isFirstFrameRendered = z16;
    }

    public final void setIsReuse(boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setMediaSource(fg2.a r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            java.lang.String r0 = "mediaSource"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = r6.f229046a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ld6
            r5.f114615m = r6
            com.tencent.mm.plugin.finder.feed.qf r0 = r5.f114624v
            if (r0 == 0) goto L26
            com.tencent.mm.plugin.finder.storage.j r1 = com.tencent.mm.plugin.finder.storage.FeedData.Companion
            sf2.f1 r2 = r6.f229043c
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r2.getFeedObject()
            com.tencent.mm.plugin.finder.storage.FeedData r1 = r1.b(r3)
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r2.getFeedObject()
            r0.n(r1, r2)
        L26:
            java.lang.String r0 = "NearbyLivePreviewView"
            android.view.View r1 = r5.findViewWithTag(r0)
            com.tencent.mm.view.MMPAGView r1 = (com.tencent.mm.view.MMPAGView) r1
            if (r1 == 0) goto L33
            r5.removeView(r1)
        L33:
            com.tencent.mm.view.MMPAGView r1 = new com.tencent.mm.view.MMPAGView
            android.content.Context r2 = r5.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r1.<init>(r2)
            r5.f114612g = r1
            s65.k2 r2 = s65.k2.f352543a
            s65.i2[] r2 = s65.i2.f352507d
            x52.nl r2 = x52.nl.f420402a
            s65.x5 r3 = s65.x5.f352687n
            boolean r2 = r2.a(r3)
            r1.o(r2)
            com.tencent.mm.view.MMPAGView r1 = r5.f114612g
            if (r1 == 0) goto L68
            android.content.Context r2 = r5.getContext()
            android.content.res.AssetManager r2 = r2.getAssets()
            java.lang.String r3 = "getAssets(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = "finder_nearby_live_square_card_audio_wave.pag"
            r1.k(r2, r3)
        L68:
            com.tencent.mm.view.MMPAGView r1 = r5.f114612g
            if (r1 == 0) goto L70
            r2 = -1
            r1.setRepeatCount(r2)
        L70:
            android.content.Context r1 = r5.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165465(0x7f070119, float:1.7945148E38)
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r2.<init>(r1, r1)
            android.content.Context r1 = r5.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131165425(0x7f0700f1, float:1.7945067E38)
            int r1 = r1.getDimensionPixelSize(r3)
            fg2.a r3 = r5.f114615m
            if (r3 == 0) goto L9d
            boolean r3 = r3.f229044d
            r4 = 1
            if (r3 != r4) goto L9d
            goto L9e
        L9d:
            r4 = 0
        L9e:
            if (r4 == 0) goto La3
            r3 = 51
            goto La5
        La3:
            r3 = 53
        La5:
            r2.gravity = r3
            r2.leftMargin = r1
            r2.topMargin = r1
            r2.rightMargin = r1
            com.tencent.mm.view.MMPAGView r1 = r5.f114612g
            if (r1 != 0) goto Lb2
            goto Lb6
        Lb2:
            r3 = 4
            r1.setVisibility(r3)
        Lb6:
            com.tencent.mm.view.MMPAGView r1 = r5.f114612g
            if (r1 != 0) goto Lbb
            goto Lbe
        Lbb:
            r1.setTag(r0)
        Lbe:
            com.tencent.mm.view.MMPAGView r0 = r5.f114612g
            r5.addView(r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setMediaSource mediaSource:"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.r(r6)
            return
        Ld6:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView.setMediaSource(fg2.a):void");
    }

    @Override // dc5.f
    public void setMute(boolean z16) {
        boolean z17;
        boolean z18 = true;
        if (!gp.b.y() || z16) {
            z17 = z16;
        } else {
            m2.j("NearbyLivePreviewView", "setMute true for playing.", null);
            z17 = true;
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        if ((gp.b.i(context, false, null) || gp.b.F(null, false) || gp.b.H()) && !z16) {
            m2.j("NearbyLivePreviewView", "setMute true for isVoip.", null);
            z17 = true;
        }
        if (((hv4.k) ((e) bv4.n0.c(e.class))).da() && !z16) {
            m2.j("NearbyLivePreviewView", "setMute true for isUsePhone.", null);
            z17 = true;
        }
        if (this.f114620r) {
            m2.j("NearbyLivePreviewView", "setMute true for isFinishLive.", null);
        } else {
            z18 = z17;
        }
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).D(z18);
        }
        if (z18) {
            r("stopAudioEnableView");
            MMPAGView mMPAGView = this.f114612g;
            if (mMPAGView != null) {
                mMPAGView.setVisibility(4);
            }
            MMPAGView mMPAGView2 = this.f114612g;
            if (mMPAGView2 != null) {
                mMPAGView2.n();
            }
        } else {
            r("startAudioEnableView");
            MMPAGView mMPAGView3 = this.f114612g;
            if (mMPAGView3 != null) {
                mMPAGView3.setVisibility(0);
            }
            MMPAGView mMPAGView4 = this.f114612g;
            if (mMPAGView4 != null) {
                mMPAGView4.g();
            }
        }
        this.f114619q = z18;
        r("setMute isMute:" + z18);
    }

    public void setPauseToRemovePlayer(boolean z16) {
        this.isPauseToRemovePlayer = z16;
    }

    public void setPlayStatus(int i16) {
        this.playStatus = i16;
    }

    public final void setPlayer(w wVar) {
        this.player = wVar;
    }

    public final void setRenderSurfaceTexture(SurfaceTexture surfaceTexture) {
        o.g(surfaceTexture, "<set-?>");
        this.renderSurfaceTexture = surfaceTexture;
    }

    public final void setRenderView(w3 w3Var) {
        o.g(w3Var, "<set-?>");
        this.renderView = w3Var;
    }

    public final void setReusePlayer(boolean z16) {
    }

    public final void setScaleMode(int i16) {
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).K(i16);
        }
    }

    public void setVolume(int i16) {
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).m().setVolume(i16);
        }
    }

    @Override // dc5.f
    public void stop() {
        String str;
        f1 f1Var;
        FinderItem feedObject;
        f1 f1Var2;
        FinderItem feedObject2;
        jp1 liveInfo;
        r("stop: hasStop=" + this.f114618p);
        this.G.dead();
        r("stopAudioEnableView");
        MMPAGView mMPAGView = this.f114612g;
        if (mMPAGView != null) {
            mMPAGView.setVisibility(4);
        }
        MMPAGView mMPAGView2 = this.f114612g;
        if (mMPAGView2 != null) {
            mMPAGView2.n();
        }
        if (!this.f114618p) {
            LiveRoomPlayStatusStruct liveRoomPlayStatusStruct = new LiveRoomPlayStatusStruct();
            w wVar = this.player;
            long j16 = wVar != null ? ((t) wVar).E : this.f114627y;
            int playStatus = getPlayStatus();
            w wVar2 = this.player;
            if (wVar2 == null || (str = ((t) wVar2).f423681m) == null) {
                str = this.f114628z;
            }
            long j17 = wVar2 != null ? ((t) wVar2).j() : this.A;
            a aVar = this.f114615m;
            String strValueOf = String.valueOf((aVar == null || (f1Var2 = aVar.f229043c) == null || (feedObject2 = f1Var2.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0)));
            a aVar2 = this.f114615m;
            String nickName = (aVar2 == null || (f1Var = aVar2.f229043c) == null || (feedObject = f1Var.getFeedObject()) == null) ? null : feedObject.getNickName();
            zm.a(liveRoomPlayStatusStruct, j16, playStatus, str, j17, strValueOf, nickName == null ? "" : nickName);
        }
        q2 q2Var = this.f114625w;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        StringBuilder sb6 = new StringBuilder("stop player: ");
        sb6.append(this.player);
        sb6.append(" hashCode: ");
        w wVar3 = this.player;
        sb6.append(wVar3 != null ? wVar3.hashCode() : 0);
        sb6.append(" playStatus=");
        sb6.append(getPlayStatus());
        m2.j("NearbyLivePreviewView", sb6.toString(), null);
        w wVar4 = this.player;
        if (wVar4 != null) {
            w.s(wVar4, true, false, false, 6, null);
        }
        this.f114608J = null;
        setPlayStatus(0);
        this.f114627y = 0;
        this.f114628z = "";
        this.A = 0L;
        this.f114618p = true;
        this.f114617o = false;
        this.f114621s = null;
        this.f114622t = null;
        this.f114623u = null;
        this.C = 0;
        this.D = 0;
        this.E = 0.0f;
        this.isFirstFrameRendered = false;
        g gVar = this.H;
        if (gVar != null) {
            gVar.c();
        }
    }

    public final void t(y72.h outerParams, di5.a aVar, di5.a aVar2, p pVar) {
        d0 d0VarK;
        o.g(outerParams, "outerParams");
        this.f114621s = aVar;
        this.f114622t = aVar2;
        this.f114623u = pVar;
        boolean z16 = false;
        y72.j jVar = outerParams.f432733c;
        this.C = jVar != null ? jVar.f432758e : 0;
        this.D = jVar != null ? jVar.f432759f : 0;
        this.E = jVar != null ? jVar.f432760g : 0.0f;
        this.F = outerParams.f432731a;
        w wVar = this.player;
        if (wVar != null) {
            w.s(wVar, true, false, false, 6, null);
        }
        w wVar2 = jVar != null ? jVar.f432761h : null;
        if (jVar != null) {
            jVar.f432761h = null;
        }
        this.player = wVar2;
        if (wVar2 != null) {
            ((t) wVar2).E(new qg2.g(this));
        }
        this.f114608J = wVar2 != null ? ((t) wVar2).f423684p : null;
        r("reusePlayer " + this.player);
        if (!this.isPauseToRemovePlayer) {
            getRenderView().removeVideoView();
            getRenderView().addVideoView(new TextureView(getContext()));
        }
        setPauseToRemovePlayer(false);
        getRenderView().setVisibility(0);
        w wVar3 = this.player;
        yh0.c cVar = wVar3 instanceof yh0.c ? (yh0.c) wVar3 : null;
        if (cVar != null) {
            RectF rectF = new RectF(-1.0f, -1.0f, -1.0f, -1.0f);
            yh0.o oVar = ((i) cVar.m()).f436889b;
            if (oVar != null) {
                oVar.J1(rectF);
            }
            yh0.o oVar2 = ((i) cVar.m()).f436889b;
            if (oVar2 != null) {
                oVar2.X8(null);
            }
        }
        o();
        w wVar4 = this.player;
        if (wVar4 != null) {
            w.L(wVar4, getRenderView(), null, 2, null);
        }
        this.G.alive();
        c();
        w wVar5 = this.player;
        if (wVar5 != null) {
            w.L(wVar5, getRenderView(), null, 2, null);
        }
        getRenderView().post(new qg2.m(this));
        this.f114618p = false;
        w wVar6 = this.player;
        if (wVar6 != null && (d0VarK = ((t) wVar6).k()) != null && d0VarK.f423630z) {
            z16 = true;
        }
        if (z16) {
            setPlayStatus(2);
        }
    }

    @Override // android.view.View
    public String toString() {
        return hashCode() + " feedId: " + getBindFeedId();
    }

    public final void u(String str, int i16, rz3 rz3Var, String str2, boolean z16) {
        hu1 hu1Var;
        f1 f1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        f1 f1Var2;
        FinderItem feedObject2;
        String nickName;
        f1 f1Var3;
        FinderItem feedObject3;
        jp1 liveInfo2;
        f1 f1Var4;
        String nickName2;
        f1 f1Var5;
        FinderItem feedObject4;
        f1 f1Var6;
        f1 f1Var7;
        FinderItem feedObject5;
        jp1 liveInfo3;
        f1 f1Var8;
        FinderItem feedObject6;
        getEnterLiveStep().clear();
        LinkedList<xz3> enterLiveStep = getEnterLiveStep();
        xz3 xz3Var = new xz3();
        xz3Var.set(0, "ViewFocus");
        xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
        enterLiveStep.add(xz3Var);
        w wVar = this.player;
        long j16 = 0;
        if (wVar != null) {
            String strD = g0.f381988a.d(str);
            String str3 = strD == null ? "" : strD;
            a aVar = this.f114615m;
            if (aVar == null || (f1Var8 = aVar.f229043c) == null || (feedObject6 = f1Var8.getFeedObject()) == null || (nickName2 = feedObject6.getNickName()) == null) {
                nickName2 = "NULL";
            }
            String str4 = nickName2;
            a aVar2 = this.f114615m;
            long j17 = (aVar2 == null || (f1Var7 = aVar2.f229043c) == null || (feedObject5 = f1Var7.getFeedObject()) == null || (liveInfo3 = feedObject5.getLiveInfo()) == null) ? 0L : liveInfo3.getLong(0);
            a aVar3 = this.f114615m;
            long itemId = (aVar3 == null || (f1Var6 = aVar3.f229043c) == null) ? 0L : f1Var6.getItemId();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a aVar4 = this.f114615m;
            ((t) wVar).H(new xh0.g0(str3, str4, j17, itemId, jElapsedRealtime, (aVar4 == null || (f1Var5 = aVar4.f229043c) == null || (feedObject4 = f1Var5.getFeedObject()) == null) ? null : feedObject4.getLiveInfo()));
        }
        this.K = "Nearby_" + kc.c();
        this.f114608J = rz3Var;
        w wVar2 = this.player;
        if (wVar2 != null) {
            b02 b02Var = new b02();
            Context context = getContext();
            Context contextB = context instanceof AppCompatActivity ? context : null;
            if (contextB == null) {
                contextB = w1.f97146a.b();
            }
            b02Var.set(0, h(contextB));
            b02Var.set(1, this.K);
            a aVar5 = this.f114615m;
            b02Var.set(3, Long.valueOf((aVar5 == null || (f1Var4 = aVar5.f229043c) == null) ? 0L : f1Var4.getItemId()));
            a aVar6 = this.f114615m;
            if (aVar6 != null && (f1Var3 = aVar6.f229043c) != null && (feedObject3 = f1Var3.getFeedObject()) != null && (liveInfo2 = feedObject3.getLiveInfo()) != null) {
                j16 = liveInfo2.getLong(0);
            }
            b02Var.set(4, Long.valueOf(j16));
            b02Var.set(5, 1);
            ((t) wVar2).M(str, i16, rz3Var, b02Var, z16);
        }
        o();
        String str5 = str2 + ";url:" + str;
        a aVar7 = this.f114615m;
        if (aVar7 != null && (f1Var = aVar7.f229043c) != null && (feedObject = f1Var.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
            y4 y4Var = y4.f434721a;
            long j18 = liveInfo.getLong(0);
            a aVar8 = this.f114615m;
            y4Var.g(str5, j18, (aVar8 == null || (f1Var2 = aVar8.f229043c) == null || (feedObject2 = f1Var2.getFeedObject()) == null || (nickName = feedObject2.getNickName()) == null) ? "" : nickName, 2);
        }
        a aVar9 = this.f114615m;
        if (aVar9 != null) {
            f1 f1Var9 = aVar9.f229043c;
            jp1 liveInfo4 = f1Var9.getFeedObject().getLiveInfo();
            if ((liveInfo4 == null || (hu1Var = (hu1) liveInfo4.getCustom(73)) == null || hu1Var.getInteger(0) != 2) ? false : true) {
                getRenderView().setVisibility(8);
                s1 s1VarB = b32.h.f11556a.b(f1Var9.getFeedObject().getUserName());
                if (s1VarB != null) {
                    String strI0 = s1VarB.I0();
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f114614i;
                    if (liveVoiceRoomLayoutView != null) {
                        k4.f304092a.l(liveVoiceRoomLayoutView, strI0);
                    }
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f114614i;
                    if (liveVoiceRoomLayoutView2 == null) {
                        return;
                    }
                    liveVoiceRoomLayoutView2.setVisibility(0);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLivePreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f114618p = true;
        this.f114619q = true;
        this.f114628z = "";
        final b0 b0Var = b0.f50648d;
        this.G = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView$voipCallEvent$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                if (!j1.a()) {
                    return false;
                }
                StringBuilder sb6 = new StringBuilder("voipCallEvent event:");
                x00 x00Var = event.f52286g;
                sb6.append(x00Var.f214525b);
                m2.j("NearbyLivePreviewView", sb6.toString(), null);
                if (x00Var.f214525b == 3) {
                    this.f114629d.setMute(true);
                }
                return true;
            }
        };
        this.enterLiveStep = h.a(qg2.h.f336906d);
        this.K = "";
        n();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLivePreviewView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f114618p = true;
        this.f114619q = true;
        this.f114628z = "";
        final b0 b0Var = b0.f50648d;
        this.G = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView$voipCallEvent$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                if (!j1.a()) {
                    return false;
                }
                StringBuilder sb6 = new StringBuilder("voipCallEvent event:");
                x00 x00Var = event.f52286g;
                sb6.append(x00Var.f214525b);
                m2.j("NearbyLivePreviewView", sb6.toString(), null);
                if (x00Var.f214525b == 3) {
                    this.f114629d.setMute(true);
                }
                return true;
            }
        };
        this.enterLiveStep = h.a(qg2.h.f336906d);
        this.K = "";
        n();
    }
}
