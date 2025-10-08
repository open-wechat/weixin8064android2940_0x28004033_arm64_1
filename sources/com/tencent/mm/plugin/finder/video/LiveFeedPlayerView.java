package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import b32.s1;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.LiveRoomPlayStatusStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.ratio.RatioLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.u;
import d05.z;
import dc5.f;
import di5.a;
import di5.p;
import dl.x00;
import g82.b;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import l62.k;
import ld2.g2;
import md2.j4;
import md2.k4;
import ni0.g;
import nt0.kc;
import nz.q;
import oe2.s4;
import oh5.h;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k9;
import pp2.ma;
import qb2.f8;
import rg0.j1;
import sb5.m;
import v52.a5;
import vi0.g0;
import wd2.e4;
import wq4.b02;
import wq4.hu1;
import wq4.jp1;
import wq4.q04;
import wq4.rz3;
import wq4.tz3;
import wq4.u52;
import wq4.uz3;
import wq4.xz3;
import x61.x0;
import xb5.d;
import xh0.d0;
import xh0.t;
import xh0.w;
import xh0.y;
import xm2.aa;
import xm2.ba;
import xm2.da;
import xm2.ea;
import xm2.fa;
import xm2.ha;
import xm2.ia;
import xm2.j9;
import xm2.o9;
import xm2.pa;
import xm2.t9;
import xm2.w3;
import xm2.w9;
import xm2.x9;
import xm2.y9;
import y62.zm;
import y72.e;
import y72.j;
import y72.n;
import yc2.y4;
import yh0.c;

@Metadata(d1 = {"\u0000\u00de\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u00ab\u0001\u00ac\u0001B!\b\u0016\u0012\b\u0010\u00a4\u0001\u001a\u00030\u00a3\u0001\u0012\n\u0010\u00a6\u0001\u001a\u0005\u0018\u00010\u00a5\u0001\u00a2\u0006\u0006\b\u00a7\u0001\u0010\u00a8\u0001B*\b\u0016\u0012\b\u0010\u00a4\u0001\u001a\u00030\u00a3\u0001\u0012\n\u0010\u00a6\u0001\u001a\u0005\u0018\u00010\u00a5\u0001\u0012\u0007\u0010\u00a9\u0001\u001a\u00020\u0012\u00a2\u0006\u0006\b\u00a7\u0001\u0010\u00aa\u0001J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0012J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0012H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\u0006H\u0016J\n\u0010&\u001a\u0004\u0018\u00010%H\u0016J\n\u0010(\u001a\u0004\u0018\u00010'H\u0016J\n\u0010*\u001a\u0004\u0018\u00010)H\u0016J\n\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010-\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0006H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0006H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0006H\u0016J\n\u00106\u001a\u0004\u0018\u00010\fH\u0016J\n\u00108\u001a\u0004\u0018\u000107H\u0016J\u0010\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u000209H\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u0006H\u0016J\u0012\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016J\u0010\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0016J\u0012\u0010F\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016J\n\u0010G\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010H\u001a\u00020\u0012H\u0016J\b\u0010I\u001a\u00020\u000eH\u0016J\b\u0010J\u001a\u00020\u0012H\u0016J\b\u0010K\u001a\u00020\u000eH\u0016J\b\u0010L\u001a\u00020\u0006H\u0016J\u0010\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u0006H\u0016J\b\u0010O\u001a\u00020\u001bH\u0016J\b\u0010P\u001a\u00020\u000eH\u0016J\u0010\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020QH\u0016J\u0010\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u0006H\u0016J\u0010\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016J\u0010\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\fH\u0016R$\u0010a\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\bG\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010p\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR!\u0010w\u001a\b\u0012\u0004\u0012\u00020r0q8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\"\u0010~\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010\u0082\u0001\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0014\n\u0004\b\u007f\u0010y\u001a\u0005\b\u0080\u0001\u0010{\"\u0005\b\u0081\u0001\u0010}R*\u0010?\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u0090\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0094\u0001\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0091\u0001\u0010k\u001a\u0005\b\u0092\u0001\u0010m\"\u0005\b\u0093\u0001\u0010oR&\u0010\u0096\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0095\u0001\u0010y\u001a\u0005\b\u0096\u0001\u0010{\"\u0005\b\u0097\u0001\u0010}R&\u0010\u0099\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0098\u0001\u0010y\u001a\u0005\b\u0099\u0001\u0010{\"\u0005\b\u009a\u0001\u0010}R&\u0010\u009c\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009b\u0001\u0010y\u001a\u0005\b\u009c\u0001\u0010{\"\u0005\b\u009d\u0001\u0010}R \u0010\u00a2\u0001\u001a\u00030\u009e\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u009f\u0001\u0010t\u001a\u0006\b\u00a0\u0001\u0010\u00a1\u0001\u00a8\u0006\u00ad\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/LiveFeedPlayerView;", "Landroid/widget/FrameLayout;", "Lxm2/o9;", "Lxm2/j9;", "Ldc5/f;", "Lsb5/m;", "", "isLowDelayMode", "Loh5/f0;", "setPlayerAudioJitterBufferConfig", "", "getLivePlayer", "", "getStreamId", "", "getBindFeedId", "", "getVideoRatioWH", "", "getVideoWidth", "getVideoHeight", "scaleMode", "setScaleMode", "volume", x0.NAME, "isMute", "setMute", "Landroid/view/View;", "getCoverView", "Landroid/view/TextureView;", "getTextureView", "tag", "setContextTag", "getVideoAdapter", "getContextTag", "getIsShouldPlayResume", "getIsNeverStart", "Landroid/view/ViewParent;", "getParentView", "Landroid/graphics/Bitmap;", "getBitmap", "Landroid/widget/ImageView;", "getCoverImage", "getEventDetector", "Lsb5/k;", "getEventDetectorAdapter", "shouldPlayResume", "setIsShouldPlayResume", "isPreview", "setPreview", "isInterceptDetach", "setInterceptDetach", "isFull", "setFullScreenEnjoy", "getVideoMediaId", "Lxm2/ha;", "getVideoMediaInfo", "Lcom/tencent/mm/pluginsdk/ui/k1;", "scaleType", "setScaleType", "isShow", "setIsShowBasicControls", "Lxm2/pa;", "lifecycle", "setVideoPlayLifecycle", "Lxm2/ia;", "muteListener", "setVideoMuteListener", "Laq2/a;", "videoPlayTrace", "setFinderVideoPlayTrace", "getPlayer", "getCurrentPlaySecond", "getCurrentPlayMs", "getVideoDuration", "getVideoDurationMs", "getVideoViewFocused", "focused", "setVideoViewFocused", "getVideoView", "getCurrentStartPlayMs", "Lpp2/ma;", "_callback", "setIMMVideoViewCallback", "loop", "setLoop", "Landroid/graphics/SurfaceTexture;", "texture", "setCustomSurfaceTexture", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "setContextSimpleName", "Lxh0/w;", "d", "Lxh0/w;", "()Lxh0/w;", "setPlayer", "(Lxh0/w;)V", "player", "Lxm2/w3;", "e", "Lxm2/w3;", "getRenderView", "()Lxm2/w3;", "setRenderView", "(Lxm2/w3;)V", "renderView", "t", "I", "getPlayStatus", "()I", "setPlayStatus", "(I)V", "playStatus", "Ljava/util/LinkedList;", "Lwq4/xz3;", "F", "Loh5/g;", "getEnterLiveStep", "()Ljava/util/LinkedList;", "enterLiveStep", "H", "Z", "i", "()Z", "setPauseToRemovePlayer", "(Z)V", "isPauseToRemovePlayer", "J", "B", "setPreloadedView", "isPreloadedView", "L", "Lxm2/pa;", "getLifecycle", "()Lxm2/pa;", "setLifecycle", "(Lxm2/pa;)V", "Lxh0/y;", "P", "Lxh0/y;", "getScene", "()Lxh0/y;", "setScene", "(Lxh0/y;)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Q", "getPlayerItemScene", "setPlayerItemScene", "playerItemScene", ExifInterface.LATITUDE_SOUTH, "isShouldPlayResume", "setShouldPlayResume", ExifInterface.GPS_DIRECTION_TRUE, "isNeverStart", "setNeverStart", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "isViewFocused", "setViewFocused", "Ll62/k;", ExifInterface.LONGITUDE_WEST, "getLiveFreeTimeManager", "()Ll62/k;", "liveFreeTimeManager", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xm2/t9", "xm2/u9", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class LiveFeedPlayerView extends FrameLayout implements o9, j9, f, m {

    /* renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f122962p0 = 0;
    public int A;
    public float B;
    public long C;
    public final IListener D;
    public g E;

    /* renamed from: F, reason: from kotlin metadata */
    public final oh5.g enterLiveStep;
    public String G;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean isPauseToRemovePlayer;
    public int I;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public boolean isPreloadedView;
    public h1 K;

    /* renamed from: L, reason: from kotlin metadata */
    public pa lifecycle;
    public final kotlinx.coroutines.x0 M;
    public boolean N;

    /* renamed from: P, reason: from kotlin metadata */
    public y scene;

    /* renamed from: Q, reason: from kotlin metadata */
    public int playerItemScene;
    public int R;

    /* renamed from: S, reason: from kotlin metadata */
    public boolean isShouldPlayResume;

    /* renamed from: T, reason: from kotlin metadata */
    public volatile boolean isNeverStart;
    public boolean U;

    /* renamed from: V, reason: from kotlin metadata */
    public boolean isViewFocused;

    /* renamed from: W, reason: from kotlin metadata */
    public final oh5.g liveFreeTimeManager;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public w player;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public w3 renderView;

    /* renamed from: f, reason: collision with root package name */
    public RatioLayout f122966f;

    /* renamed from: g, reason: collision with root package name */
    public LiveVoiceRoomLayoutView f122967g;

    /* renamed from: h, reason: collision with root package name */
    public int f122968h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f122969i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f122970m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f122971n;

    /* renamed from: o, reason: collision with root package name */
    public a f122972o;

    /* renamed from: p, reason: collision with root package name */
    public a f122973p;

    /* renamed from: q, reason: collision with root package name */
    public p f122974q;

    /* renamed from: r, reason: collision with root package name */
    public qf f122975r;

    /* renamed from: s, reason: collision with root package name */
    public q2 f122976s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int playStatus;

    /* renamed from: u, reason: collision with root package name */
    public int f122978u;

    /* renamed from: v, reason: collision with root package name */
    public String f122979v;

    /* renamed from: w, reason: collision with root package name */
    public long f122980w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f122981x;

    /* renamed from: y, reason: collision with root package name */
    public ha f122982y;

    /* renamed from: z, reason: collision with root package name */
    public int f122983z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedPlayerView(Context context) {
        super(context);
        o.g(context, "context");
        this.f122969i = true;
        this.f122970m = true;
        this.f122979v = "";
        final b0 b0Var = b0.f50648d;
        this.D = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.video.LiveFeedPlayerView$voipCallEvent$1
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
                m2.j("LiveFeedPlayerView", sb6.toString(), null);
                if (x00Var.f214525b == 3) {
                    this.f122984d.setMute(true);
                }
                return true;
            }
        };
        this.enterLiveStep = h.a(x9.f425277d);
        this.G = "";
        this.M = y0.b();
        this.scene = y.f423695e;
        this.R = -1;
        this.isNeverStart = true;
        this.liveFreeTimeManager = h.a(new ea(this));
        U();
    }

    public static final void M(LiveFeedPlayerView liveFeedPlayerView, Long l16, String str, jp1 jp1Var) {
        liveFeedPlayerView.getClass();
        if (l16 != null && l16.longValue() != 0) {
            if (!(str == null || str.length() == 0) && jp1Var != null) {
                if (!((v4) ((s00.x0) n0.c(s00.x0.class))).we(jp1Var)) {
                    m2.j("LiveFeedPlayerView", "checkChargeLiveInvalid fail,isn't purchase live!", null);
                    return;
                }
                m2.j("LiveFeedPlayerView", "checkChargeLiveInvalid " + jp1Var.getLong(0) + " coroutineScope isActive:" + y0.h(liveFeedPlayerView.M), null);
                l.d(liveFeedPlayerView.M, null, null, new w9(jp1Var, liveFeedPlayerView, l16, str, null), 3, null);
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("checkChargeLiveInvalid error,objectId:");
        sb6.append(l16);
        sb6.append(",nonceId:");
        sb6.append(str);
        sb6.append(",liveId:");
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        m2.e("LiveFeedPlayerView", sb6.toString(), null);
    }

    public static final void N(LiveFeedPlayerView liveFeedPlayerView) {
        FeedData feedData;
        jp1 liveInfo;
        Context context = liveFeedPlayerView.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        if (context == null) {
            context = w1.f97146a.b();
        }
        String strS = liveFeedPlayerView.S(context);
        xz3 xz3Var = (xz3) ph5.n0.X(liveFeedPlayerView.getEnterLiveStep());
        long j16 = 0;
        long j17 = xz3Var != null ? xz3Var.getLong(1) : 0L;
        long jElapsedRealtime = j17 > 0 ? SystemClock.elapsedRealtime() - j17 : 0L;
        liveFeedPlayerView.Y("externalDataReport player:" + liveFeedPlayerView.player + ",commentScene:" + strS + ", firstFrameDuration:" + jElapsedRealtime + '!');
        w wVar = liveFeedPlayerView.player;
        if (wVar != null) {
            t tVar = (t) wVar;
            tVar.e(strS, liveFeedPlayerView.G, jElapsedRealtime);
            j4 j4Var = j4.f304079a;
            ha haVar = liveFeedPlayerView.f122982y;
            if (haVar != null && (feedData = haVar.f424940f) != null && (liveInfo = feedData.getLiveInfo()) != null) {
                j16 = liveInfo.getLong(0);
            }
            j4Var.K(strS, j16, liveFeedPlayerView.G, jElapsedRealtime, liveFeedPlayerView.getEnterLiveStep(), tVar.i(), (64 & 64) != 0 ? "" : null);
        }
        liveFeedPlayerView.getEnterLiveStep().clear();
    }

    public static final void b0(LiveFeedPlayerView liveFeedPlayerView, int i16, String str) {
        FeedData feedData;
        jp1 liveInfo;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        w wVar = liveFeedPlayerView.player;
        if (wVar != null) {
            w.s(wVar, false, false, false, 6, null);
        }
        ha haVar = liveFeedPlayerView.f122982y;
        rz3 rz3Var = null;
        if (haVar != null && (feedData = haVar.f424940f) != null && (liveInfo = feedData.getLiveInfo()) != null && (tz3Var = (tz3) liveInfo.getCustom(23)) != null && (gVar = tz3Var.f411177m) != null) {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar.g());
            rz3Var = uz3Var.f412116f;
        }
        liveFeedPlayerView.a0(str, i16, rz3Var, "restart", true);
    }

    private final LinkedList<xz3> getEnterLiveStep() {
        return (LinkedList) this.enterLiveStep.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k getLiveFreeTimeManager() {
        return (k) this.liveFreeTimeManager.getValue();
    }

    private final void setPlayerAudioJitterBufferConfig(boolean z16) throws JSONException {
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, "setAudioJitterBufferFactory");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("controllerFactory", 0);
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            w wVar = this.player;
            if (wVar != null) {
                wVar.callExperimentalAPI(string);
            }
        }
    }

    @Override // xm2.o9
    /* renamed from: B, reason: from getter */
    public boolean getIsPreloadedView() {
        return this.isPreloadedView;
    }

    @Override // xm2.o9
    public n C(long j16, long j17) {
        View viewFindViewWithTag;
        TextureView videoView = getRenderView().getVideoView();
        if ((videoView != null ? videoView.getSurfaceTexture() : null) == null || !f8.f334356a.c()) {
            return null;
        }
        j jVar = new j(up2.a.f374653d, j16, j17, getRenderView(), this.f122983z, this.A, (this.f122983z * 1.0f) / this.A, d(), getRenderView().getVideoView(), false, false);
        jVar.f432740m = getRenderView();
        if (I() && (viewFindViewWithTag = findViewWithTag("nearby-live-fluent-preview-view-tag")) != null) {
            removeView(viewFindViewWithTag);
        }
        return jVar;
    }

    @Override // xm2.o9
    public boolean D() {
        return true;
    }

    @Override // xm2.o9
    public void E() {
        this.lifecycle = null;
    }

    @Override // xm2.o9
    public void G(w txPlayer, int i16, int i17, long j16, Float f16) {
        o.g(txPlayer, "txPlayer");
        this.C = j16;
        this.f122983z = i16;
        this.A = i17;
        if (f16 != null) {
            this.B = f16.floatValue();
        }
        m2.j("LiveFeedPlayerView", "setLivePlayer videoWidth: " + i16 + " videoHeight: " + i17 + " txPlayer: " + txPlayer + " videoRatioWH: " + f16, null);
        V(txPlayer, true);
        P();
    }

    @Override // pp2.k4
    public boolean H(Integer num) {
        return W();
    }

    @Override // xm2.o9
    public boolean I() {
        return e.f432722a.c();
    }

    @Override // xm2.o9
    public void J(y scene, int i16) {
        o.g(scene, "scene");
        this.scene = scene;
        this.playerItemScene = i16;
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).G(scene, i16);
        }
    }

    public final void P() {
        int height;
        if (f()) {
            w wVar = this.player;
            if (wVar != null) {
                ((t) wVar).K(1);
            }
            RatioLayout ratioLayout = this.f122966f;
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
            sb6.append(this.f122983z);
            sb6.append(" videoHeight: ");
            sb6.append(this.A);
            sb6.append(" parentHeight: ");
            sb6.append(height);
            sb6.append(" parentWidth: ");
            sb6.append(width);
            sb6.append(" visibility: ");
            RatioLayout ratioLayout2 = this.f122966f;
            if (ratioLayout2 == null) {
                o.o("decorateView");
                throw null;
            }
            sb6.append(Integer.valueOf(ratioLayout2.getVisibility()));
            m2.j("LiveFeedPlayerView", sb6.toString(), null);
            if (height > 0 && width > 0) {
                int i16 = (int) (width * (this.A / this.f122983z));
                ratioLayout.getLayoutParams().height = i16;
                ratioLayout.getLayoutParams().width = width;
                m2.j("LiveFeedPlayerView", "checkLinkMicMode portrait, width: " + width + " realHeight: " + i16, null);
                ratioLayout.requestLayout();
                qf qfVar = this.f122975r;
                if (qfVar != null) {
                    qfVar.o(new Point(width, i16));
                }
            }
        } else {
            w wVar2 = this.player;
            if (wVar2 != null) {
                ((t) wVar2).K(0);
            }
            RatioLayout ratioLayout3 = this.f122966f;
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
            sb7.append(this.f122983z);
            sb7.append(" videoHeight: ");
            sb7.append(this.A);
            sb7.append(" parentHeight: ");
            sb7.append(height);
            sb7.append(" parentWidth: ");
            sb7.append(width2);
            sb7.append(" visibility: ");
            RatioLayout ratioLayout4 = this.f122966f;
            if (ratioLayout4 == null) {
                o.o("decorateView");
                throw null;
            }
            sb7.append(Integer.valueOf(ratioLayout4.getVisibility()));
            m2.j("LiveFeedPlayerView", sb7.toString(), null);
            if (height > 0 && width2 > 0) {
                float f16 = width2;
                float f17 = height;
                if (this.B > f16 / f17) {
                    int i17 = (int) (f17 * (this.f122983z / this.A));
                    ratioLayout3.getLayoutParams().width = i17;
                    ratioLayout3.getLayoutParams().height = height;
                    ratioLayout3.requestLayout();
                    qf qfVar2 = this.f122975r;
                    if (qfVar2 != null) {
                        qfVar2.o(new Point(i17, height));
                    }
                    m2.j("LiveFeedPlayerView", "checkLinkMicMode land, realWidth: " + i17 + " height: " + height, null);
                } else {
                    int i18 = (int) (f16 * (this.A / this.f122983z));
                    ratioLayout3.getLayoutParams().height = i18;
                    ratioLayout3.getLayoutParams().width = width2;
                    m2.j("LiveFeedPlayerView", "checkLinkMicMode portrait, width: " + width2 + " realHeight: " + i18, null);
                    ratioLayout3.requestLayout();
                    qf qfVar3 = this.f122975r;
                    if (qfVar3 != null) {
                        qfVar3.o(new Point(width2, i18));
                    }
                }
            }
        }
        qf qfVar4 = this.f122975r;
        if (qfVar4 != null) {
            qfVar4.c(this.f122983z, this.A);
        }
    }

    public final void Q(boolean z16) {
        FeedData feedData;
        m2.j("LiveFeedPlayerView", "checkChargeLivePlayPuase isLiveFreeTimerInit:" + this.N + ", freeTimeOver:" + z16, null);
        if (z16) {
            w wVar = this.player;
            if (wVar != null) {
                w.s(wVar, false, false, false, 6, null);
            }
            X();
            return;
        }
        if (this.N && getLiveFreeTimeManager().e()) {
            k liveFreeTimeManager = getLiveFreeTimeManager();
            ha haVar = this.f122982y;
            l62.e.a(liveFreeTimeManager, (haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getLiveId(), true, false, 4, null);
        }
    }

    public final boolean R(jp1 jp1Var) {
        if (!((v4) ((s00.x0) n0.c(s00.x0.class))).we(jp1Var)) {
            m2.j("LiveFeedPlayerView", "checkChargeLivePlayStart live is normal live!", null);
            return true;
        }
        if (jp1Var != null ? qd2.a.f335566a.a(jp1Var, "LiveFeedPlayerView_checkChargeLivePlayStart") : false) {
            if (getLiveFreeTimeManager().e()) {
                m2.j("LiveFeedPlayerView", "charge live timer is running!", null);
            }
            getLiveFreeTimeManager().c(jp1Var != null ? (u52) jp1Var.getCustom(27) : null);
            return true;
        }
        w wVar = this.player;
        if (wVar != null) {
            w.s(wVar, false, false, false, 6, null);
        }
        X();
        return false;
    }

    public final String S(Context context) {
        ((mz.m) ((q) n0.c(q.class))).getClass();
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

    public final MMActivity T(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof MMActivity)) {
            ViewParent parent = view.getParent();
            return T(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return (MMActivity) context;
    }

    public final void U() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        setRenderView(new w3(context));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f122966f = new RatioLayout(context2);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        addView(getRenderView(), layoutParams);
        FrameLayout frameLayout = new FrameLayout(getContext());
        RatioLayout ratioLayout = this.f122966f;
        if (ratioLayout == null) {
            o.o("decorateView");
            throw null;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        frameLayout.addView(ratioLayout, layoutParams3);
        addView(frameLayout, layoutParams2);
        View viewInflate = ad.b(getContext()).inflate(R.layout.dli, (ViewGroup) null);
        this.f122967g = (LiveVoiceRoomLayoutView) viewInflate.findViewById(R.id.qrr);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        int iR = c.R(false);
        int i16 = (iR == 5 || iR == 6) ? 2 : 0;
        a5 a5Var = (a5) u.f207372a.e(s00.x0.class).c(a5.class);
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        V(((e4) a5Var).A3(context3, i16), false);
        this.f122971n = false;
        setMute(true);
        Y("init view:" + getRenderView() + " player:" + this.player);
    }

    public final void V(w wVar, boolean z16) {
        m2.j("LiveFeedPlayerView", "initLivePlayer " + wVar + " currentFeedId: " + this.C, null);
        this.player = wVar;
        if (wVar != null) {
            ((t) wVar).G(this.scene, this.playerItemScene);
        }
        w wVar2 = this.player;
        if (wVar2 != null) {
            ((t) wVar2).E(new t9(this));
        }
        if (z16) {
            setPauseToRemovePlayer(false);
            getRenderView().post(new fa(this));
        } else {
            w wVar3 = this.player;
            if (wVar3 != null) {
                ((t) wVar3).d(true);
            }
        }
        w wVar4 = this.player;
        if (wVar4 != null) {
            ((t) wVar4).K(0);
        }
        int i16 = 1;
        RatioLayout ratioLayout = this.f122966f;
        if (ratioLayout == null) {
            o.o("decorateView");
            throw null;
        }
        qf qfVar = new qf(this, i16, ratioLayout, this.f122967g, new aa(this), null, 32, null);
        this.f122975r = qfVar;
        qfVar.f102982w = new ba(this);
        if (isPlaying()) {
            this.isNeverStart = false;
        }
    }

    public final boolean W() throws JSONException {
        rz3 rz3Var;
        String string;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        FeedData feedData;
        FeedData feedData2;
        d0 d0VarK;
        FeedData feedData3;
        jp1 liveInfo;
        FeedData feedData4;
        jp1 liveInfo2;
        FeedData feedData5;
        StringBuilder sb6 = new StringBuilder("internalStartOrPlay, ");
        ha haVar = this.f122982y;
        jp1 liveInfo3 = null;
        sb6.append((haVar == null || (feedData5 = haVar.f424940f) == null) ? null : Long.valueOf(feedData5.getLiveId()));
        sb6.append(", liveStatus=");
        ha haVar2 = this.f122982y;
        sb6.append((haVar2 == null || (feedData4 = haVar2.f424940f) == null || (liveInfo2 = feedData4.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo2.getInteger(2)));
        sb6.append(", ");
        ha haVar3 = this.f122982y;
        sb6.append(haVar3 != null ? haVar3.f424935a : null);
        sb6.append(", playFlag=");
        k4 k4Var = k4.f304092a;
        sb6.append(k4Var.A0());
        Y(sb6.toString());
        if (k4Var.A0()) {
            ha haVar4 = this.f122982y;
            if ((haVar4 == null || (feedData3 = haVar4.f424940f) == null || (liveInfo = feedData3.getLiveInfo()) == null || liveInfo.getInteger(2) != 2) ? false : true) {
                m2.j("LiveFeedPlayerView", "live finish!", null);
                return false;
            }
        }
        if (!this.isViewFocused) {
            m2.j("LiveFeedPlayerView", "startOrPlay, return, isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        if (isPlaying()) {
            m2.j("LiveFeedPlayerView", "startOrPlay, return, isPlaying!", null);
            w wVar = this.player;
            if ((wVar == null || (d0VarK = ((t) wVar).k()) == null || !d0VarK.f423630z) ? false : true) {
                setPlayStatus(2);
            }
            ha haVar5 = this.f122982y;
            if (haVar5 != null && (feedData2 = haVar5.f424940f) != null) {
                liveInfo3 = feedData2.getLiveInfo();
            }
            R(liveInfo3);
            return false;
        }
        ha haVar6 = this.f122982y;
        if (haVar6 == null || x8.K0(haVar6.f424935a) || haVar6.f424935a == null) {
            return false;
        }
        ha haVar7 = this.f122982y;
        if (!R((haVar7 == null || (feedData = haVar7.f424940f) == null) ? null : feedData.getLiveInfo())) {
            m2.j("LiveFeedPlayerView", "cannot play by charge live", null);
            return false;
        }
        StringBuilder sb7 = new StringBuilder("start player: ");
        sb7.append(this.player);
        sb7.append(" hashCode=");
        w wVar2 = this.player;
        sb7.append(wVar2 != null ? wVar2.hashCode() : 0);
        sb7.append(" isAttach=");
        sb7.append(isAttachedToWindow());
        sb7.append(", hasStop=");
        sb7.append(this.f122969i);
        m2.j("LiveFeedPlayerView", sb7.toString(), null);
        w wVar3 = this.player;
        if (wVar3 != null) {
            w.L(wVar3, getRenderView(), null, 2, null);
        }
        w wVar4 = this.player;
        if (wVar4 != null) {
            ((t) wVar4).E(new t9(this));
        }
        getRenderView().setVisibility(0);
        q2 q2Var = this.f122976s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        setPlayStatus(1);
        this.f122976s = l.d(us4.m.a(this), null, null, new da(this, null), 3, null);
        jp1 liveInfo4 = haVar6.f424940f.getLiveInfo();
        if (liveInfo4 == null || (tz3Var = (tz3) liveInfo4.getCustom(23)) == null || (gVar = tz3Var.f411177m) == null) {
            rz3Var = null;
        } else {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar.g());
            rz3Var = uz3Var.f412116f;
        }
        w wVar5 = this.player;
        if (wVar5 != null) {
            ((t) wVar5).C(g2.c(g2.f297647a, "LiveFeedPlayerView", true, null, rz3Var, 0, 0, 52, null));
        }
        b bVar = b.f236753a;
        String str = haVar6.f424935a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strA = bVar.a(str, rz3Var);
        if (strA.length() > 0) {
            a0(strA, 1, rz3Var, "start", false);
        }
        jp1 liveInfo5 = haVar6.f424940f.getLiveInfo();
        if (liveInfo5 != null && (string = liveInfo5.getString(22)) != null) {
            str2 = string;
        }
        boolean z16 = str2.length() > 0;
        m2.j("WaveJBM", "set isLowDelayMode[" + z16 + "],gameAppId[" + str2 + ']', null);
        setPlayerAudioJitterBufferConfig(z16);
        d dVar = d.f422270e;
        c0(6);
        this.isNeverStart = false;
        return true;
    }

    public final void X() {
        FeedData feedData;
        Y("notifyLiveFinish");
        this.f122971n = true;
        ha haVar = this.f122982y;
        if (haVar != null && (feedData = haVar.f424940f) != null) {
            k4 k4Var = k4.f304092a;
            jp1 liveInfo = feedData.getLiveInfo();
            k4.D2(k4Var, liveInfo != null ? liveInfo.getLong(0) : 0L, feedData.getUserName(), 2, 0, 8, null);
        }
        a aVar = this.f122973p;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void Y(String str) {
        FeedData feedData;
        jp1 liveInfo;
        FeedData feedData2;
        ha haVar = this.f122982y;
        String strK = (haVar == null || (feedData2 = haVar.f424940f) == null) ? "NULL" : j42.w.k(feedData2.getNickName(), 0, 0, 3, null);
        ha haVar2 = this.f122982y;
        m2.j("LiveFeedPlayerView", strK + ' ' + ((haVar2 == null || (feedData = haVar2.f424940f) == null || (liveInfo = feedData.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0))) + ' ' + hashCode() + " == " + str, null);
    }

    @Override // dc5.f
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public w d() {
        m2.s("LiveFeedPlayerView", "disConnectPlayer player:" + this.player, null);
        w wVar = this.player;
        if (wVar != null) {
            t tVar = (t) wVar;
            this.f122978u = tVar.E;
            this.f122979v = tVar.f423681m;
            this.f122980w = tVar.j();
        }
        this.player = null;
        Q(false);
        qf qfVar = this.f122975r;
        if (qfVar != null) {
            k62.c.f286602a.b(getBindFeedId(), qfVar.g());
        }
        return wVar;
    }

    @Override // pp2.k4
    public boolean a(double d16, boolean z16) {
        return false;
    }

    public final void a0(String str, int i16, rz3 rz3Var, String str2, boolean z16) {
        hu1 hu1Var;
        FeedData feedData;
        jp1 liveInfo;
        FeedData feedData2;
        String nickName;
        String string;
        FeedData feedData3;
        jp1 liveInfo2;
        FeedData feedData4;
        String nickName2;
        FeedData feedData5;
        FeedData feedData6;
        FeedData feedData7;
        jp1 liveInfo3;
        FeedData feedData8;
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
            ha haVar = this.f122982y;
            if (haVar == null || (feedData8 = haVar.f424940f) == null || (nickName2 = feedData8.getNickName()) == null) {
                nickName2 = "NULL";
            }
            String str4 = nickName2;
            ha haVar2 = this.f122982y;
            long j17 = (haVar2 == null || (feedData7 = haVar2.f424940f) == null || (liveInfo3 = feedData7.getLiveInfo()) == null) ? 0L : liveInfo3.getLong(0);
            ha haVar3 = this.f122982y;
            long feedId = (haVar3 == null || (feedData6 = haVar3.f424940f) == null) ? 0L : feedData6.getFeedId();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ha haVar4 = this.f122982y;
            ((t) wVar).H(new xh0.g0(str3, str4, j17, feedId, jElapsedRealtime, (haVar4 == null || (feedData5 = haVar4.f424940f) == null) ? null : feedData5.getLiveInfo()));
        }
        this.G = "LiveFeedPlayerView_" + kc.c();
        w wVar2 = this.player;
        if (wVar2 != null) {
            b02 b02Var = new b02();
            Context context = getContext();
            if (!(context instanceof AppCompatActivity)) {
                context = null;
            }
            if (context == null) {
                context = w1.f97146a.b();
            }
            b02Var.set(0, S(context));
            b02Var.set(1, this.G);
            ha haVar5 = this.f122982y;
            b02Var.set(3, Long.valueOf((haVar5 == null || (feedData4 = haVar5.f424940f) == null) ? 0L : feedData4.getFeedId()));
            ha haVar6 = this.f122982y;
            if (haVar6 != null && (feedData3 = haVar6.f424940f) != null && (liveInfo2 = feedData3.getLiveInfo()) != null) {
                j16 = liveInfo2.getLong(0);
            }
            b02Var.set(4, Long.valueOf(j16));
            b02Var.set(5, 1);
            ((t) wVar2).M(str, i16, rz3Var, b02Var, z16);
        }
        ha haVar7 = this.f122982y;
        if (haVar7 != null) {
            q04 q04Var = (q04) ph5.n0.X(haVar7.f424940f.getMediaList());
            String string2 = q04Var != null ? q04Var.getString(16) : null;
            boolean z17 = x8.f182599a;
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
            ld2.f.f297606a.b("", strConcat, this, new y9(this));
        }
        String str5 = str2 + ";url:" + str;
        ha haVar8 = this.f122982y;
        if (haVar8 != null && (feedData = haVar8.f424940f) != null && (liveInfo = feedData.getLiveInfo()) != null) {
            y4 y4Var = y4.f434721a;
            long j18 = liveInfo.getLong(0);
            ha haVar9 = this.f122982y;
            y4Var.g(str5, j18, (haVar9 == null || (feedData2 = haVar9.f424940f) == null || (nickName = feedData2.getNickName()) == null) ? "" : nickName, 2);
        }
        ha haVar10 = this.f122982y;
        if (haVar10 != null) {
            FeedData feedData9 = haVar10.f424940f;
            jp1 liveInfo4 = feedData9.getLiveInfo();
            if ((liveInfo4 == null || (hu1Var = (hu1) liveInfo4.getCustom(73)) == null || hu1Var.getInteger(0) != 2) ? false : true) {
                getRenderView().setVisibility(8);
                s1 s1VarB = b32.h.f11556a.b(feedData9.getUserName());
                if (s1VarB != null) {
                    String strI0 = s1VarB.I0();
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f122967g;
                    if (liveVoiceRoomLayoutView != null) {
                        k4.f304092a.l(liveVoiceRoomLayoutView, strI0);
                    }
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f122967g;
                    if (liveVoiceRoomLayoutView2 == null) {
                        return;
                    }
                    liveVoiceRoomLayoutView2.setVisibility(0);
                }
            }
        }
    }

    @Override // pp2.k4
    public void b() {
        Y("onRelease");
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).x();
        }
        qf qfVar = this.f122975r;
        if (qfVar != null) {
            qfVar.m();
        }
        y0.e(this.M, null, 1, null);
    }

    @Override // pp2.k4
    public void c() {
        Y("onUIDestroy");
        stop();
    }

    public final void c0(int i16) {
        String userName;
        FeedData feedData;
        FeedData feedData2;
        FeedData feedData3;
        k4 k4Var = k4.f304092a;
        MMActivity mMActivityT = T(this);
        ha haVar = this.f122982y;
        long liveId = (haVar == null || (feedData3 = haVar.f424940f) == null) ? 0L : feedData3.getLiveId();
        ha haVar2 = this.f122982y;
        if (haVar2 == null || (feedData2 = haVar2.f424940f) == null || (userName = feedData2.getUserName()) == null) {
            userName = "";
        }
        ha haVar3 = this.f122982y;
        k4Var.k3(mMActivityT, liveId, userName, (haVar3 == null || (feedData = haVar3.f424940f) == null) ? 0 : feedData.getPosition(), i16);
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
        return this.B >= 1.0f;
    }

    @Override // dc5.f
    public void g(Rect currentRect) {
        o.g(currentRect, "currentRect");
        qf qfVar = this.f122975r;
        if (qfVar != null) {
            qfVar.b(new Point(currentRect.width(), currentRect.height()));
        }
    }

    @Override // dc5.f
    public long getBindFeedId() {
        FeedData feedData;
        ha haVar = this.f122982y;
        if (haVar == null || (feedData = haVar.f424940f) == null) {
            return 0L;
        }
        return feedData.getFeedId();
    }

    @Override // xm2.o9
    public Bitmap getBitmap() {
        int width = this.f122983z;
        if (width <= 0) {
            View videoView = getRenderView().getVideoView();
            if (videoView == null) {
                videoView = getRenderView();
            }
            width = videoView.getWidth();
        }
        int height = this.A;
        if (height <= 0) {
            View videoView2 = getRenderView().getVideoView();
            if (videoView2 == null) {
                videoView2 = getRenderView();
            }
            height = videoView2.getHeight();
        }
        TextureView videoView3 = getRenderView().getVideoView();
        if (videoView3 != null) {
            return videoView3.getBitmap(width, height);
        }
        return null;
    }

    @Override // xm2.o9
    /* renamed from: getContextTag, reason: from getter */
    public int getR() {
        return this.R;
    }

    @Override // xm2.o9
    public ImageView getCoverImage() {
        return null;
    }

    @Override // dc5.f
    public View getCoverView() {
        RatioLayout ratioLayout = this.f122966f;
        if (ratioLayout != null) {
            return ratioLayout;
        }
        o.o("decorateView");
        throw null;
    }

    @Override // pp2.k4
    public long getCurrentPlayMs() {
        return 0L;
    }

    @Override // pp2.k4
    public int getCurrentPlaySecond() {
        return 0;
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
    public sb5.k getEventDetectorAdapter() {
        w wVar = this.player;
        if (wVar != null) {
            return ((t) wVar).f423677f;
        }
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

    @Override // dc5.f
    public Object getLivePlayer() {
        return this.player;
    }

    @Override // xm2.o9
    public ViewParent getParentView() {
        return getParent();
    }

    @Override // dc5.f
    public int getPlayStatus() {
        return this.playStatus;
    }

    @Override // xm2.o9
    public final w getPlayer() {
        return this.player;
    }

    public final int getPlayerItemScene() {
        return this.playerItemScene;
    }

    public final w3 getRenderView() {
        w3 w3Var = this.renderView;
        if (w3Var != null) {
            return w3Var;
        }
        o.o("renderView");
        throw null;
    }

    public final y getScene() {
        return this.scene;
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

    @Override // xm2.o9
    public j9 getVideoAdapter() {
        return this;
    }

    @Override // pp2.k4
    public int getVideoDuration() {
        return 0;
    }

    @Override // pp2.k4
    public long getVideoDurationMs() {
        return 0L;
    }

    @Override // dc5.f
    /* renamed from: getVideoHeight, reason: from getter */
    public int getA() {
        return this.A;
    }

    @Override // xm2.o9
    public String getVideoMediaId() {
        String str;
        ha haVar = this.f122982y;
        return (haVar == null || (str = haVar.f424937c) == null) ? "" : str;
    }

    @Override // xm2.o9
    /* renamed from: getVideoMediaInfo, reason: from getter */
    public ha getF122982y() {
        return this.f122982y;
    }

    @Override // dc5.f
    /* renamed from: getVideoRatioWH, reason: from getter */
    public float getB() {
        return this.B;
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

    @Override // dc5.f
    /* renamed from: getVideoWidth, reason: from getter */
    public int getF122983z() {
        return this.f122983z;
    }

    @Override // xm2.o9
    public void h() {
    }

    @Override // dc5.f
    /* renamed from: i, reason: from getter */
    public boolean getIsPauseToRemovePlayer() {
        return this.isPauseToRemovePlayer;
    }

    @Override // dc5.f
    /* renamed from: isMute, reason: from getter */
    public boolean getF122970m() {
        return this.f122970m;
    }

    @Override // pp2.k4
    public boolean isPlaying() {
        w wVar = this.player;
        return wVar != null && ((t) wVar).u();
    }

    @Override // dc5.f
    /* renamed from: j, reason: from getter */
    public boolean getF122981x() {
        return this.f122981x;
    }

    @Override // dc5.f
    public Object k() {
        setPauseToRemovePlayer(true);
        return d();
    }

    @Override // dc5.f
    public void l(a aVar, a aVar2, p pVar, di5.l lVar) throws JSONException {
        FeedData feedData;
        jp1 liveInfo;
        FeedData feedData2;
        StringBuilder sb6 = new StringBuilder("start player:");
        sb6.append(this.player);
        sb6.append(" isPause:false mediaId:");
        ha haVar = this.f122982y;
        sb6.append((haVar == null || (feedData2 = haVar.f424940f) == null) ? null : Long.valueOf(feedData2.getFeedId()));
        sb6.append(",isFinishLive:");
        sb6.append(this.f122971n);
        sb6.append(",liveStatus:");
        ha haVar2 = this.f122982y;
        sb6.append((haVar2 == null || (feedData = haVar2.f424940f) == null || (liveInfo = feedData.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo.getInteger(2)));
        Y(sb6.toString());
        if (this.f122982y == null) {
            m2.e("LiveFeedPlayerView", "start player return for empty mediaInfo", null);
            return;
        }
        this.f122972o = aVar;
        this.f122973p = aVar2;
        this.f122974q = pVar;
        qf qfVar = this.f122975r;
        if (qfVar != null) {
            qfVar.f102983x = lVar;
        }
        W();
        this.f122969i = false;
        this.D.alive();
    }

    @Override // xm2.o9
    /* renamed from: m, reason: from getter */
    public boolean getU() {
        return this.U;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        qf qfVar = this.f122975r;
        if (qfVar != null) {
            qfVar.q();
        }
        StringBuilder sb6 = new StringBuilder("onAttachedToWindow isPlaying: ");
        w wVar = this.player;
        sb6.append(wVar != null ? Boolean.valueOf(((t) wVar).u()) : null);
        Y(sb6.toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb6 = new StringBuilder("onDetachedFromWindow isPlaying: ");
        w wVar = this.player;
        sb6.append(wVar != null ? Boolean.valueOf(((t) wVar).u()) : null);
        Y(sb6.toString());
    }

    @Override // dc5.f
    public View p() {
        return this;
    }

    @Override // pp2.k4
    public boolean pause() {
        return false;
    }

    @Override // pp2.k4
    public boolean play() {
        return true;
    }

    @Override // dc5.f
    public void release() {
        Y("release");
        b();
    }

    @Override // dc5.f
    public void resume() {
    }

    @Override // xm2.j9
    public void setContextSimpleName(String name) {
        o.g(name, "name");
    }

    @Override // xm2.o9
    public void setContextTag(int i16) {
        this.R = i16;
    }

    @Override // pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        o.g(texture, "texture");
    }

    @Override // xm2.o9
    public void setFinderVideoPlayTrace(aq2.a aVar) {
    }

    @Override // xm2.o9
    public void setFullScreenEnjoy(boolean z16) {
    }

    @Override // pp2.k4
    public void setIMMVideoViewCallback(ma _callback) {
        o.g(_callback, "_callback");
        Y("setIMMVideoViewCallback _callback:" + _callback.hashCode());
        this.K = _callback;
    }

    public void setInterceptDetach(boolean z16) {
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

    @Override // pp2.k4
    public void setLoop(boolean z16) {
    }

    @Override // pp2.k4
    public void setMute(boolean z16) {
        boolean z17;
        boolean z18 = true;
        if (!gp.b.y() || z16) {
            z17 = z16;
        } else {
            m2.j("LiveFeedPlayerView", "setMute true for playing.", null);
            z17 = true;
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        if ((gp.b.i(context, false, null) || gp.b.F(null, false) || gp.b.H()) && !z16) {
            m2.j("LiveFeedPlayerView", "setMute true for isVoip.", null);
            z17 = true;
        }
        if (((hv4.k) ((ha0.e) n0.c(ha0.e.class))).da() && !z16) {
            m2.j("LiveFeedPlayerView", "setMute true for isUsePhone.", null);
            z17 = true;
        }
        if (this.f122971n) {
            m2.j("LiveFeedPlayerView", "setMute true for isFinishLive.", null);
        } else {
            z18 = z17;
        }
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).D(z18);
        }
        this.f122970m = z18;
        Y("setMute isMute:" + z18);
    }

    public final void setNeverStart(boolean z16) {
        this.isNeverStart = z16;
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

    public final void setPlayerItemScene(int i16) {
        this.playerItemScene = i16;
    }

    @Override // xm2.o9
    public void setPreloadedView(boolean z16) {
        this.isPreloadedView = z16;
    }

    public void setPreview(boolean z16) {
        this.U = z16;
    }

    public final void setRenderView(w3 w3Var) {
        o.g(w3Var, "<set-?>");
        this.renderView = w3Var;
    }

    public final void setScaleMode(int i16) {
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).K(i16);
        }
    }

    @Override // xm2.o9
    public void setScaleType(k1 scaleType) {
        o.g(scaleType, "scaleType");
        m2.j("LiveFeedPlayerView", "setScaleType scaleType: " + scaleType, null);
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).K(scaleType == k1.CONTAIN ? 1 : 0);
        }
    }

    public final void setScene(y yVar) {
        o.g(yVar, "<set-?>");
        this.scene = yVar;
    }

    public final void setShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    @Override // xm2.o9
    public void setVideoMuteListener(ia muteListener) {
        o.g(muteListener, "muteListener");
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

    public void setVolume(int i16) {
        w wVar = this.player;
        if (wVar != null) {
            ((t) wVar).m().setVolume(i16);
        }
    }

    @Override // pp2.k4
    public void stop() {
        String str;
        FeedData feedData;
        FeedData feedData2;
        jp1 liveInfo;
        Y("stop: hasStop=" + this.f122969i);
        Q(false);
        this.D.dead();
        if (!this.f122969i) {
            LiveRoomPlayStatusStruct liveRoomPlayStatusStruct = new LiveRoomPlayStatusStruct();
            w wVar = this.player;
            long j16 = wVar != null ? ((t) wVar).E : this.f122978u;
            int playStatus = getPlayStatus();
            w wVar2 = this.player;
            if (wVar2 == null || (str = ((t) wVar2).f423681m) == null) {
                str = this.f122979v;
            }
            long j17 = wVar2 != null ? ((t) wVar2).j() : this.f122980w;
            ha haVar = this.f122982y;
            String strValueOf = String.valueOf((haVar == null || (feedData2 = haVar.f424940f) == null || (liveInfo = feedData2.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0)));
            ha haVar2 = this.f122982y;
            String nickName = (haVar2 == null || (feedData = haVar2.f424940f) == null) ? null : feedData.getNickName();
            zm.a(liveRoomPlayStatusStruct, j16, playStatus, str, j17, strValueOf, nickName == null ? "" : nickName);
        }
        q2 q2Var = this.f122976s;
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
        m2.j("LiveFeedPlayerView", sb6.toString(), null);
        w wVar4 = this.player;
        if (wVar4 != null) {
            w.s(wVar4, true, false, false, 6, null);
        }
        setPlayStatus(0);
        this.f122978u = 0;
        this.f122979v = "";
        this.f122980w = 0L;
        this.f122969i = true;
        this.f122972o = null;
        this.f122973p = null;
        this.f122974q = null;
        this.f122983z = 0;
        this.A = 0;
        this.B = 0.0f;
        this.f122981x = false;
        g gVar = this.E;
        if (gVar != null) {
            gVar.c();
        }
        pa paVar = this.lifecycle;
        if (paVar != null) {
            pa.v(paVar, this.f122982y, null, 2, null);
        }
        this.isNeverStart = true;
    }

    @Override // android.view.View
    public String toString() {
        return hashCode() + " feedId: " + getBindFeedId();
    }

    @Override // xm2.o9
    public void u() {
    }

    @Override // xm2.o9
    public void v(s4 video, boolean z16, FeedData feedData) {
        o.g(video, "video");
        o.g(feedData, "feedData");
        Y("setVideoMediaInfo " + video.getUrl());
        this.f122982y = new ha(video.getUrl(), video.getPath(), video.m(), video.e(), video, feedData);
        qf qfVar = this.f122975r;
        if (qfVar != null) {
            qfVar.n(feedData, null);
        }
    }

    @Override // pp2.k4
    public boolean w(double d16, boolean z16, int i16) {
        return false;
    }

    @Override // pp2.k4
    /* renamed from: x */
    public boolean getE() {
        return this.f122981x;
    }

    @Override // xm2.o9
    public int z() {
        String str;
        FeedData feedData;
        FeedData feedData2;
        Y("pauseWithCancel: isPause=false");
        if (!this.isNeverStart) {
            LiveRoomPlayStatusStruct liveRoomPlayStatusStruct = new LiveRoomPlayStatusStruct();
            int playStatus = getPlayStatus();
            w wVar = this.player;
            if (wVar == null || (str = ((t) wVar).f423681m) == null) {
                str = this.f122979v;
            }
            long j16 = wVar != null ? ((t) wVar).j() : this.f122980w;
            ha haVar = this.f122982y;
            String strValueOf = String.valueOf((haVar == null || (feedData2 = haVar.f424940f) == null) ? null : Long.valueOf(feedData2.getLiveId()));
            ha haVar2 = this.f122982y;
            String nickName = (haVar2 == null || (feedData = haVar2.f424940f) == null) ? null : feedData.getNickName();
            zm.a(liveRoomPlayStatusStruct, 4L, playStatus, str, j16, strValueOf, nickName == null ? "" : nickName);
        }
        q2 q2Var = this.f122976s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        w wVar2 = this.player;
        if (wVar2 != null) {
            w.s(wVar2, false, false, false, 6, null);
        }
        setPlayStatus(0);
        this.f122979v = "";
        this.f122980w = 0L;
        return 0;
    }

    @Override // xm2.o9
    public Object getPlayer() {
        return this.player;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f122969i = true;
        this.f122970m = true;
        this.f122979v = "";
        final b0 b0Var = b0.f50648d;
        this.D = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.video.LiveFeedPlayerView$voipCallEvent$1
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
                m2.j("LiveFeedPlayerView", sb6.toString(), null);
                if (x00Var.f214525b == 3) {
                    this.f122984d.setMute(true);
                }
                return true;
            }
        };
        this.enterLiveStep = h.a(x9.f425277d);
        this.G = "";
        this.M = y0.b();
        this.scene = y.f423695e;
        this.R = -1;
        this.isNeverStart = true;
        this.liveFreeTimeManager = h.a(new ea(this));
        U();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedPlayerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f122969i = true;
        this.f122970m = true;
        this.f122979v = "";
        final b0 b0Var = b0.f50648d;
        this.D = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.video.LiveFeedPlayerView$voipCallEvent$1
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
                m2.j("LiveFeedPlayerView", sb6.toString(), null);
                if (x00Var.f214525b == 3) {
                    this.f122984d.setMute(true);
                }
                return true;
            }
        };
        this.enterLiveStep = h.a(x9.f425277d);
        this.G = "";
        this.M = y0.b();
        this.scene = y.f423695e;
        this.R = -1;
        this.isNeverStart = true;
        this.liveFreeTimeManager = h.a(new ea(this));
        U();
    }
}
