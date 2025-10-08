package com.tencent.mm.plugin.finder.video;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.mmdata.rpt.LiveRoomPlayStatusStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.ratio.RatioLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.u;
import d05.z;
import di5.q;
import dl.ka;
import dz0.qa;
import f12.a1;
import fk2.j1;
import fk2.k1;
import java.util.LinkedList;
import k62.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import l52.c0;
import l52.p1;
import l52.q0;
import l52.r1;
import l62.k;
import ld2.g2;
import md2.j4;
import md2.k4;
import nt0.kc;
import oe2.m1;
import oe2.r4;
import oe2.s0;
import oe2.s4;
import oh5.g;
import oh5.h;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;
import pp2.b7;
import pp2.f5;
import pp2.k9;
import pp2.l7;
import pp2.ma;
import qb2.f8;
import sb5.m;
import v52.a5;
import vi0.g0;
import wd2.e4;
import wq4.b02;
import wq4.jp1;
import wq4.q04;
import wq4.rz3;
import wq4.tz3;
import wq4.u52;
import wq4.uz3;
import wq4.xz3;
import xh0.a;
import xh0.d0;
import xh0.t;
import xh0.w;
import xh0.y;
import xm2.f3;
import xm2.g3;
import xm2.g9;
import xm2.h3;
import xm2.ha;
import xm2.ia;
import xm2.j3;
import xm2.j9;
import xm2.l3;
import xm2.n3;
import xm2.o3;
import xm2.p3;
import xm2.pa;
import xm2.s3;
import xm2.u3;
import xm2.v3;
import xm2.w3;
import y62.zm;
import y72.e;
import y72.j;
import y72.n;
import yc2.d;
import yc2.h0;
import yc2.h4;
import yc2.u1;
import yc2.y4;

@Metadata(d1 = {"\u0000\u00fc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u00b0\u0001B!\b\u0016\u0012\b\u0010\u00a9\u0001\u001a\u00030\u00a8\u0001\u0012\n\u0010\u00ab\u0001\u001a\u0005\u0018\u00010\u00aa\u0001\u00a2\u0006\u0006\b\u00ac\u0001\u0010\u00ad\u0001B*\b\u0016\u0012\b\u0010\u00a9\u0001\u001a\u00030\u00a8\u0001\u0012\n\u0010\u00ab\u0001\u001a\u0005\u0018\u00010\u00aa\u0001\u0012\u0007\u0010\u00ae\u0001\u001a\u00020\u0015\u00a2\u0006\u0006\b\u00ac\u0001\u0010\u00af\u0001J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\u0000H\u0016J\b\u0010#\u001a\u00020\u001dH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\b\u0010%\u001a\u00020\bH\u0016J\n\u0010'\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\bH\u0016J\u0010\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\bH\u0016J\u0010\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\bH\u0016J\u0010\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\bH\u0016J\u0010\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\bH\u0016J\n\u00102\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u00104\u001a\u0004\u0018\u000103H\u0016J\u0010\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0016J\u0010\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016J\u0010\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\bH\u0016J\u0010\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020\bH\u0016J\u0010\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020?H\u0016J\u0012\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016J\u0010\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020EH\u0016J\u0012\u0010J\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016J\n\u0010K\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010M\u001a\u0004\u0018\u00010LH\u0016J\n\u0010O\u001a\u0004\u0018\u00010NH\u0016J\n\u0010Q\u001a\u0004\u0018\u00010PH\u0016J\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150RJ\u0012\u0010V\u001a\u00020\n2\b\u0010U\u001a\u0004\u0018\u00010TH\u0016J\b\u0010X\u001a\u00020WH\u0016J\b\u0010Z\u001a\u00020YH\u0016R$\u0010b\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010C\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010p\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010w\u001a\u00020\b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010~\u001a\u00020\u00158\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}RC\u0010\u0086\u0001\u001a\u001c\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R&\u0010\u0088\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0087\u0001\u0010r\u001a\u0005\b\u0088\u0001\u0010t\"\u0005\b\u0089\u0001\u0010vR!\u0010\u008f\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001d\u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0006\u00a2\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R&\u0010\u0097\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0096\u0001\u0010r\u001a\u0005\b\u0097\u0001\u0010t\"\u0005\b\u0098\u0001\u0010vR(\u0010\u009e\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u008c\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R&\u0010\u00a0\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009f\u0001\u0010r\u001a\u0005\b\u00a0\u0001\u0010t\"\u0005\b\u00a1\u0001\u0010vR&\u0010\u00a3\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a2\u0001\u0010r\u001a\u0005\b\u00a3\u0001\u0010t\"\u0005\b\u00a4\u0001\u0010vR&\u0010\u00a6\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a5\u0001\u0010r\u001a\u0005\b\u00a6\u0001\u0010t\"\u0005\b\u00a7\u0001\u0010v\u00a8\u0006\u00b1\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderLivePlayView;", "Lxm2/g9;", "Lpp2/l7;", "Lxm2/j9;", "Lsb5/m;", "Lcom/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniPlayerProxy;", "", "getCoverUrl", "", "isLowDelayMode", "Loh5/f0;", "setPlayerAudioJitterBufferConfig", "getEventDetector", "Lsb5/k;", "getEventDetectorAdapter", "isFull", "setFullScreenEnjoy", "Landroid/view/View;", "getRenderView", "", "getVideoRatio", "", "tag", "setContextTag", "getVideoAdapter", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "setContextSimpleName", "getContextTag", "getCurrentPlaySecond", "", "getCurrentPlayMs", "getVideoDuration", "getVideoDurationMs", "getVideoViewFocused", "getVideoView", "getCurrentStartPlayMs", "getIsShouldPlayResume", "getIsNeverStart", "Landroid/view/ViewParent;", "getParentView", "shouldPlayResume", "setIsShouldPlayResume", "focused", "setVideoViewFocused", "isPreview", "setPreview", "isInterceptDetach", "setInterceptDetach", "isMute", "setMute", "getVideoMediaId", "Lxm2/ha;", "getVideoMediaInfo", "Lpp2/ma;", "_callback", "setIMMVideoViewCallback", "Lcom/tencent/mm/pluginsdk/ui/k1;", "scaleType", "setScaleType", "isShow", "setIsShowBasicControls", "loop", "setLoop", "Landroid/graphics/SurfaceTexture;", "texture", "setCustomSurfaceTexture", "Lxm2/pa;", "lifecycle", "setVideoPlayLifecycle", "Lxm2/ia;", "muteListener", "setVideoMuteListener", "Laq2/a;", "videoPlayTrace", "setFinderVideoPlayTrace", "getCurPlayUrl", "", "getPlayer", "Landroid/graphics/Bitmap;", "getBitmap", "Landroid/widget/ImageView;", "getCoverImage", "Loh5/l;", "getVideoParam", "Ll52/r1;", "callback", "setPlayCallback", "Landroid/util/Size;", "getContentContainerSize", "Landroid/view/ViewGroup;", "getContentContainer", "Lxh0/w;", "d", "Lxh0/w;", "getTxLivePlayer", "()Lxh0/w;", "setTxLivePlayer", "(Lxh0/w;)V", "txLivePlayer", "i", "Lxm2/pa;", "getLifecycle", "()Lxm2/pa;", "setLifecycle", "(Lxm2/pa;)V", "Lpp2/b7;", "r", "Lpp2/b7;", "getLiveFeedDecorator", "()Lpp2/b7;", "setLiveFeedDecorator", "(Lpp2/b7;)V", "liveFeedDecorator", "z", "Z", "B", "()Z", "setPreloadedView", "(Z)V", "isPreloadedView", "C", "I", "getPlayStatus", "()I", "setPlayStatus", "(I)V", "playStatus", "Lkotlin/Function3;", "F", "Ldi5/q;", "getOnVideoLayoutChangeCallback", "()Ldi5/q;", "setOnVideoLayoutChangeCallback", "(Ldi5/q;)V", "onVideoLayoutChangeCallback", "G", "isLiveFreeTimerInit", "setLiveFreeTimerInit", "Ll62/k;", "L", "Loh5/g;", "getLiveFreeTimeManager", "()Ll62/k;", "liveFreeTimeManager", "Lxh0/a;", "R", "Lxh0/a;", "getPlayListener", "()Lxh0/a;", "playListener", ExifInterface.LATITUDE_SOUTH, "isViewFocused", "setViewFocused", "Ljava/util/LinkedList;", "Lwq4/xz3;", ExifInterface.GPS_DIRECTION_TRUE, "getEnterLiveStep", "()Ljava/util/LinkedList;", "enterLiveStep", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "isShouldPlayResume", "setShouldPlayResume", ExifInterface.LONGITUDE_WEST, "isNeverStart", "setNeverStart", "l1", "isSupportPauseResume", "setSupportPauseResume", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xm2/d3", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderLivePlayView extends FinderLiveFeedMiniPlayerProxy implements g9, l7, j9, m {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f122822p1 = 0;
    public final x0 A;
    public q2 B;

    /* renamed from: C, reason: from kotlin metadata */
    public int playStatus;
    public String D;
    public long E;

    /* renamed from: F, reason: from kotlin metadata */
    public q onVideoLayoutChangeCallback;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean isLiveFreeTimerInit;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public r1 f122823J;
    public boolean K;

    /* renamed from: L, reason: from kotlin metadata */
    public final g liveFreeTimeManager;
    public ni0.g M;
    public final h3 N;
    public int P;
    public boolean Q;

    /* renamed from: R, reason: from kotlin metadata */
    public final a playListener;

    /* renamed from: S, reason: from kotlin metadata */
    public boolean isViewFocused;

    /* renamed from: T, reason: from kotlin metadata */
    public final g enterLiveStep;
    public String U;

    /* renamed from: V, reason: from kotlin metadata */
    public boolean isShouldPlayResume;

    /* renamed from: W, reason: from kotlin metadata */
    public volatile boolean isNeverStart;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public w txLivePlayer;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f122825e;

    /* renamed from: f, reason: collision with root package name */
    public w3 f122826f;

    /* renamed from: g, reason: collision with root package name */
    public int f122827g;

    /* renamed from: h, reason: collision with root package name */
    public h1 f122828h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public pa lifecycle;

    /* renamed from: l1, reason: collision with root package name and from kotlin metadata */
    public boolean isSupportPauseResume;

    /* renamed from: m, reason: collision with root package name */
    public boolean f122831m;

    /* renamed from: n, reason: collision with root package name */
    public ha f122832n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f122833o;

    /* renamed from: p, reason: collision with root package name */
    public RatioLayout f122834p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f122835p0;

    /* renamed from: q, reason: collision with root package name */
    public LiveVoiceRoomLayoutView f122836q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public b7 liveFeedDecorator;

    /* renamed from: s, reason: collision with root package name */
    public int f122838s;

    /* renamed from: t, reason: collision with root package name */
    public int f122839t;

    /* renamed from: u, reason: collision with root package name */
    public int f122840u;

    /* renamed from: v, reason: collision with root package name */
    public int f122841v;

    /* renamed from: w, reason: collision with root package name */
    public int f122842w;

    /* renamed from: x, reason: collision with root package name */
    public Size f122843x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f122844x0;

    /* renamed from: y, reason: collision with root package name */
    public long f122845y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f122846y0;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public boolean isPreloadedView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePlayView(Context context) {
        super(context);
        o.g(context, "context");
        this.f122838s = -1;
        this.f122839t = -1;
        this.f122840u = -1;
        j8 j8Var = j8.f96799a;
        this.f122843x = new Size(j8Var.c(), j8Var.a());
        this.A = y0.b();
        this.D = "";
        this.liveFreeTimeManager = h.a(new o3(this));
        this.N = new h3(this);
        this.playListener = new s3(this);
        this.enterLiveStep = h.a(g3.f424918d);
        this.U = "";
        this.isNeverStart = true;
        Q();
    }

    public static final void Y(FinderLivePlayView finderLivePlayView, int i16, String str) {
        FeedData feedData;
        jp1 liveInfo;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        w wVar = finderLivePlayView.txLivePlayer;
        if (wVar != null) {
            w.s(wVar, false, false, false, 6, null);
        }
        ha haVar = finderLivePlayView.f122832n;
        rz3 rz3Var = null;
        if (haVar != null && (feedData = haVar.f424940f) != null && (liveInfo = feedData.getLiveInfo()) != null && (tz3Var = (tz3) liveInfo.getCustom(23)) != null && (gVar = tz3Var.f411177m) != null) {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar.g());
            rz3Var = uz3Var.f412116f;
        }
        finderLivePlayView.X(str, i16, rz3Var, "restart", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(com.tencent.mm.plugin.finder.video.FinderLivePlayView r10) {
        /*
            android.content.Context r0 = r10.getContext()
            int r0 = com.tencent.mm.sdk.platformtools.w4.i(r0)
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = r3
        L10:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "onPlayEvent PLAY_ERR_NET_DISCONNECT, non_network:"
            r1.<init>(r4)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r10.V(r1)
            xh0.w r4 = r10.txLivePlayer
            if (r4 == 0) goto L2d
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            xh0.w.s(r4, r5, r6, r7, r8, r9)
        L2d:
            r10.l(r3)
            xm2.ha r1 = r10.f122832n
            if (r1 == 0) goto L51
            com.tencent.mm.plugin.finder.storage.FeedData r1 = r1.f424940f
            if (r1 == 0) goto L51
            wq4.jp1 r1 = r1.getLiveInfo()
            if (r1 == 0) goto L51
            r4 = 45
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r4)
            wq4.bj1 r1 = (wq4.bj1) r1
            if (r1 == 0) goto L51
            int r1 = r1.getInteger(r3)
            int r4 = xb5.x.f422316a
            if (r1 != r2) goto L51
            goto L52
        L51:
            r2 = r3
        L52:
            if (r2 == 0) goto L5a
            java.lang.String r1 = "onPlayEvent PLAY_ERR_NET_DISCONNECT but is olympics live, ignore"
            r10.V(r1)
            goto L60
        L5a:
            xb5.d r1 = xb5.d.f422270e
            r1 = 6
            r10.Z(r1)
        L60:
            if (r0 != 0) goto Lba
            xm2.ha r0 = r10.f122832n
            r1 = 0
            if (r0 == 0) goto L74
            com.tencent.mm.plugin.finder.storage.FeedData r0 = r0.f424940f
            if (r0 == 0) goto L74
            long r4 = r0.getFeedId()
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            goto L75
        L74:
            r0 = r1
        L75:
            xm2.ha r2 = r10.f122832n
            if (r2 == 0) goto L82
            com.tencent.mm.plugin.finder.storage.FeedData r2 = r2.f424940f
            if (r2 == 0) goto L82
            java.lang.String r2 = r2.getNonceId()
            goto L83
        L82:
            r2 = r1
        L83:
            xm2.ha r4 = r10.f122832n
            if (r4 == 0) goto L8f
            com.tencent.mm.plugin.finder.storage.FeedData r4 = r4.f424940f
            if (r4 == 0) goto L8f
            wq4.jp1 r1 = r4.getLiveInfo()
        L8f:
            r10.k(r0, r2, r1)
            xm2.ha r0 = r10.f122832n
            if (r0 == 0) goto Lba
            com.tencent.mm.plugin.finder.storage.FeedData r0 = r0.f424940f
            if (r0 == 0) goto Lba
            wq4.jp1 r0 = r0.getLiveInfo()
            if (r0 == 0) goto Lba
            yc2.y4 r1 = yc2.y4.f434721a
            long r2 = r0.getLong(r3)
            xm2.ha r10 = r10.f122832n
            if (r10 == 0) goto Lb4
            com.tencent.mm.plugin.finder.storage.FeedData r10 = r10.f424940f
            if (r10 == 0) goto Lb4
            java.lang.String r10 = r10.getNickName()
            if (r10 != 0) goto Lb6
        Lb4:
            java.lang.String r10 = ""
        Lb6:
            r0 = 3
            r1.a(r2, r10, r0)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderLivePlayView.d(com.tencent.mm.plugin.finder.video.FinderLivePlayView):void");
    }

    public static final void e(FinderLivePlayView finderLivePlayView, boolean z16) throws JSONException {
        String str;
        w wVar;
        FeedData feedData;
        jp1 liveInfo;
        Context context = finderLivePlayView.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        if (context == null) {
            context = w1.f97146a.b();
        }
        if (context instanceof AppCompatActivity) {
            int iM = finderLivePlayView.M(context);
            xz3 xz3Var = (xz3) n0.X(finderLivePlayView.getEnterLiveStep());
            long j16 = 0;
            long j17 = xz3Var != null ? xz3Var.getLong(1) : 0L;
            long jElapsedRealtime = j17 > 0 ? SystemClock.elapsedRealtime() - j17 : 0L;
            StringBuilder sb6 = new StringBuilder("externalDataReport: txLivePlayer=");
            sb6.append(finderLivePlayView.txLivePlayer);
            sb6.append(", isPrepareToPlay=");
            sb6.append(z16);
            sb6.append(", commentScene=");
            sb6.append(iM);
            sb6.append(",finalContext commentScene=");
            MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
            sb6.append(mMFinderUI != null ? Integer.valueOf(mMFinderUI.getA()) : null);
            sb6.append(",firstFrameDuration=");
            sb6.append(jElapsedRealtime);
            finderLivePlayView.V(sb6.toString());
            if (z16) {
                str = finderLivePlayView.U + "_isPrepare";
            } else {
                str = finderLivePlayView.U;
            }
            if (iM != 0 && (wVar = finderLivePlayView.txLivePlayer) != null) {
                t tVar = (t) wVar;
                tVar.e(String.valueOf(iM), str, jElapsedRealtime);
                j4 j4Var = j4.f304079a;
                String strValueOf = String.valueOf(iM);
                ha haVar = finderLivePlayView.f122832n;
                if (haVar != null && (feedData = haVar.f424940f) != null && (liveInfo = feedData.getLiveInfo()) != null) {
                    j16 = liveInfo.getLong(0);
                }
                j4Var.K(strValueOf, j16, str, jElapsedRealtime, finderLivePlayView.getEnterLiveStep(), tVar.i(), (64 & 64) != 0 ? "" : null);
            }
            finderLivePlayView.getEnterLiveStep().clear();
        }
    }

    private final String getCoverUrl() {
        q04 q04Var;
        ha haVar = this.f122832n;
        if (haVar == null || (q04Var = haVar.f424938d) == null) {
            return "";
        }
        String string = q04Var.getString(16);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        String string2 = q04Var.getString(20);
        if (string2 == null) {
            string2 = "";
        }
        String strConcat = string.concat(string2);
        if (!x8.K0(strConcat)) {
            return strConcat;
        }
        String string3 = q04Var.getString(1);
        if (string3 == null) {
            string3 = "";
        }
        String string4 = q04Var.getString(19);
        return string3.concat(string4 != null ? string4 : "");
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
            w wVar = this.txLivePlayer;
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
        w3 w3Var = this.f122826f;
        if (w3Var == null) {
            o.o("textureView");
            throw null;
        }
        TextureView videoView = w3Var.getVideoView();
        if ((videoView != null ? videoView.getSurfaceTexture() : null) == null || !f8.f334356a.c()) {
            return null;
        }
        int i16 = this.f122839t;
        int i17 = this.f122840u;
        float f16 = (i16 * 1.0f) / i17;
        up2.a aVar = up2.a.f374653d;
        w3 w3Var2 = this.f122826f;
        if (w3Var2 == null) {
            o.o("textureView");
            throw null;
        }
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            t tVar = (t) wVar;
            this.D = tVar.f423681m;
            this.E = tVar.j();
        }
        this.txLivePlayer = null;
        l(false);
        b7 b7Var = this.liveFeedDecorator;
        if (b7Var != null) {
            c.f286602a.b(j16, ((qf) b7Var).g());
        }
        w3 w3Var3 = this.f122826f;
        if (w3Var3 == null) {
            o.o("textureView");
            throw null;
        }
        j jVar = new j(aVar, j16, j17, w3Var2, i16, i17, f16, wVar, w3Var3.getVideoView(), false, false);
        w3 w3Var4 = this.f122826f;
        if (w3Var4 == null) {
            o.o("textureView");
            throw null;
        }
        jVar.f432740m = w3Var4;
        K();
        return jVar;
    }

    @Override // xm2.o9
    public boolean D() throws JSONException {
        FeedData feedData;
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        ha haVar = this.f122832n;
        boolean zZd = ((v4) x0Var).Zd((haVar == null || (feedData = haVar.f424940f) == null) ? null : feedData.getLiveInfo());
        V("prepareToPlay: isNeverStart=" + this.isNeverStart + ", isChargeLive=" + zZd);
        if (this.isNeverStart && !zZd) {
            this.isViewFocused = true;
            w wVar = this.txLivePlayer;
            if (wVar != null) {
                ((t) wVar).D(true);
            }
            this.f122844x0 = true;
            S("prepareToPlay");
            this.isViewFocused = false;
        }
        return true;
    }

    @Override // xm2.o9
    public void E() {
        this.lifecycle = null;
    }

    @Override // xm2.o9
    public void G(w txPlayer, int i16, int i17, long j16, Float f16) {
        o.g(txPlayer, "txPlayer");
        this.f122845y = j16;
        this.f122839t = i16;
        this.f122840u = i17;
        m2.j("Finder.FinderLivePlayView", "setLivePlayer videoWidth: " + i16 + " videoHeight: " + i17 + " txPlayer: " + txPlayer, null);
        R(txPlayer, true);
        j();
    }

    @Override // pp2.k4
    public boolean H(Integer num) {
        w wVar;
        d0 d0VarK;
        if (this.f122844x0) {
            w wVar2 = this.txLivePlayer;
            if ((wVar2 != null && ((t) wVar2).u()) && (wVar = this.txLivePlayer) != null && (d0VarK = ((t) wVar).k()) != null) {
                String newSessionId = this.U;
                o.g(newSessionId, "newSessionId");
                if ((newSessionId.length() > 0) && wk5.n0.A(d0VarK.f423623s, "_isPrepare", false, 2, null) && wk5.n0.A(d0VarK.f423623s, newSessionId, false, 2, null)) {
                    m2.j(d0VarK.f423613f, "updateSessionId: newSessionId=" + newSessionId + ", oldSessionId=" + d0VarK.f423623s, null);
                    d0VarK.f423623s = newSessionId;
                }
            }
        }
        this.f122844x0 = false;
        return S("startOrPlay");
    }

    @Override // xm2.o9
    public boolean I() {
        return e.f432722a.c();
    }

    public final void K() {
        View viewFindViewWithTag;
        if (I() && (viewFindViewWithTag = findViewWithTag("nearby-live-fluent-preview-view-tag")) != null) {
            removeView(viewFindViewWithTag);
        }
    }

    public final int M(Context context) {
        if (!(context instanceof AppCompatActivity)) {
            return 0;
        }
        AppCompatActivity activity = (AppCompatActivity) context;
        o.g(activity, "activity");
        int i16 = ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).f126830m;
        return (i16 == 0 && (context instanceof MMFinderUI)) ? ((MMFinderUI) context).getA() : i16;
    }

    public final int N(Context context, int i16, int i17) {
        if (!this.K) {
            k4 k4Var = k4.f304092a;
            o.g(context, "context");
            boolean z16 = context.getResources().getConfiguration().orientation == 2;
            boolean z17 = oj.Q() && oj.s0() && (oj.P(a3.f181960a) || oj.O(a3.f181960a.getContentResolver()) || oj.h(a3.f181960a).x > oj.h(a3.f181960a).y);
            i = (z17 || z16 || i17 <= i16) ? 1 : 0;
            m2.j("FinderLiveUtil", "getCommonRenderMode renderMode: " + i + " videoWidth: " + i16 + " videoHeight: " + i17 + " isLandscape: " + z16 + " isFolderOpen: " + z17, null);
        }
        return i;
    }

    public final MMActivity O(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof MMActivity)) {
            ViewParent parent = view.getParent();
            return O(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return (MMActivity) context;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int[] P(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 184
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderLivePlayView.P(int, int):int[]");
    }

    public final void Q() {
        this.f122825e = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.f122825e;
        if (frameLayout == null) {
            o.o("container");
            throw null;
        }
        addView(frameLayout, layoutParams);
        Context context = getContext();
        o.f(context, "getContext(...)");
        this.f122826f = new w3(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout2 = this.f122825e;
        if (frameLayout2 == null) {
            o.o("container");
            throw null;
        }
        w3 w3Var = this.f122826f;
        if (w3Var == null) {
            o.o("textureView");
            throw null;
        }
        frameLayout2.addView(w3Var, layoutParams2);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f122834p = new RatioLayout(context2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout3 = this.f122825e;
        if (frameLayout3 == null) {
            o.o("container");
            throw null;
        }
        frameLayout3.addView(this.f122834p, layoutParams3);
        View viewInflate = ad.b(getContext()).inflate(R.layout.dli, (ViewGroup) null);
        this.f122836q = (LiveVoiceRoomLayoutView) viewInflate.findViewById(R.id.qrr);
        FrameLayout frameLayout4 = this.f122825e;
        if (frameLayout4 == null) {
            o.o("container");
            throw null;
        }
        frameLayout4.addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f122833o = imageView;
        FrameLayout frameLayout5 = this.f122825e;
        if (frameLayout5 == null) {
            o.o("container");
            throw null;
        }
        frameLayout5.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        int iR = yh0.c.R(false);
        int i16 = (iR == 5 || iR == 6) ? 2 : 0;
        a5 a5Var = (a5) u.f207372a.e(s00.x0.class).c(a5.class);
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        R(((e4) a5Var).A3(context3, i16), false);
    }

    public final void R(w wVar, boolean z16) {
        m2.j("Finder.FinderLivePlayView", "initLivePlayer " + wVar + " currentFeedId: " + this.f122845y, null);
        this.txLivePlayer = wVar;
        if (wVar != null) {
            ((t) wVar).G(y.f423698h, 4);
        }
        w wVar2 = this.txLivePlayer;
        if (wVar2 != null) {
            ((t) wVar2).E(this.playListener);
        }
        w wVar3 = this.txLivePlayer;
        if (wVar3 != null) {
            w3 w3Var = this.f122826f;
            if (w3Var == null) {
                o.o("textureView");
                throw null;
            }
            w.L(wVar3, w3Var, null, 2, null);
        }
        if (z16) {
            w3 w3Var2 = this.f122826f;
            if (w3Var2 == null) {
                o.o("textureView");
                throw null;
            }
            w3Var2.post(new p3(this));
        }
        w wVar4 = this.txLivePlayer;
        if (wVar4 != null) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            ((t) wVar4).K(N(context, this.f122839t, this.f122840u));
        }
        b7 qfVar = this.liveFeedDecorator;
        if (qfVar == null) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            FrameLayout frameLayout = this.f122825e;
            if (frameLayout == null) {
                o.o("container");
                throw null;
            }
            RatioLayout ratioLayout = this.f122834p;
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f122836q;
            j3 j3Var = new j3(this);
            l3 l3Var = new l3(this);
            ((a1) qaVar).getClass();
            qfVar = new qf(frameLayout, 0, ratioLayout, liveVoiceRoomLayoutView, j3Var, l3Var);
        }
        this.liveFeedDecorator = qfVar;
        if (isPlaying()) {
            this.isNeverStart = false;
        }
        b7 b7Var = this.liveFeedDecorator;
        if (b7Var != null) {
            h3 service = this.N;
            o.g(service, "service");
            ((qf) b7Var).f102982w = service;
        }
    }

    public final boolean S(String str) throws JSONException {
        FeedData feedData;
        d0 d0VarK;
        FeedData feedData2;
        jp1 liveInfo;
        FeedData feedData3;
        jp1 liveInfo2;
        FeedData feedData4;
        StringBuilder sb6 = new StringBuilder("internalStartOrPlay, source=");
        sb6.append(str);
        sb6.append(", ");
        ha haVar = this.f122832n;
        jp1 liveInfo3 = null;
        sb6.append((haVar == null || (feedData4 = haVar.f424940f) == null) ? null : Long.valueOf(feedData4.getLiveId()));
        sb6.append(", liveStatus=");
        ha haVar2 = this.f122832n;
        sb6.append((haVar2 == null || (feedData3 = haVar2.f424940f) == null || (liveInfo2 = feedData3.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo2.getInteger(2)));
        sb6.append(", ");
        ha haVar3 = this.f122832n;
        sb6.append(haVar3 != null ? haVar3.f424935a : null);
        sb6.append(", playFlag=");
        k4 k4Var = k4.f304092a;
        sb6.append(k4Var.A0());
        sb6.append(", needPauseAfterFirstFrame=");
        sb6.append(this.f122844x0);
        V(sb6.toString());
        if (k4Var.A0()) {
            ha haVar4 = this.f122832n;
            if ((haVar4 == null || (feedData2 = haVar4.f424940f) == null || (liveInfo = feedData2.getLiveInfo()) == null || liveInfo.getInteger(2) != 2) ? false : true) {
                m2.j("Finder.FinderLivePlayView", "live finish!", null);
                return false;
            }
        }
        if (!this.isViewFocused) {
            m2.j("Finder.FinderLivePlayView", "startOrPlay, return, isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        if (isPlaying()) {
            m2.j("Finder.FinderLivePlayView", "startOrPlay, return, isPlaying!", null);
            a0(false);
            w wVar = this.txLivePlayer;
            if ((wVar == null || (d0VarK = ((t) wVar).k()) == null || !d0VarK.f423630z) ? false : true) {
                setPlayStatus(2);
            }
            ha haVar5 = this.f122832n;
            if (haVar5 != null && (feedData = haVar5.f424940f) != null) {
                liveInfo3 = feedData.getLiveInfo();
            }
            p(liveInfo3);
            return false;
        }
        ha haVar6 = this.f122832n;
        if (haVar6 == null || x8.K0(haVar6.f424935a) || haVar6.f424935a == null) {
            return false;
        }
        q2 q2Var = this.B;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        setPlayStatus(1);
        this.B = l.d(us4.m.a(this), null, null, new n3(this, null), 3, null);
        String str2 = haVar6.f424935a;
        if (str2 == null) {
            str2 = "";
        }
        W(str2);
        this.isNeverStart = false;
        return true;
    }

    public final boolean T(int i16, int i17) {
        boolean z16 = i16 > 0 && i17 > 0;
        m2.j("Finder.FinderLivePlayView", "isLandscapeVideo validVideoSize:" + z16 + " videoRes[" + i16 + ", " + i17 + ']', null);
        return z16 && i16 >= i17;
    }

    public final void U() {
        boolean zE;
        FeedData feedData;
        ha haVar = this.f122832n;
        if (haVar == null || (feedData = haVar.f424940f) == null) {
            zE = false;
        } else {
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            long liveId = feedData.getLiveId();
            ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = liveId;
            kaVar.f213395g = feedData.getUserName();
            kaVar.f213396h = 2;
            kaVar.f213392d = feedData.getPosition();
            kaVar.f213390b = 19;
            zE = feedUpdateEvent.e();
        }
        V("notifyLiveFinish notifySuc:" + zE);
    }

    public final void V(String str) {
        m2.j("Finder.FinderLivePlayView", hashCode() + " === " + str, null);
    }

    public final void W(String str) throws JSONException {
        rz3 rz3Var;
        String string;
        FeedData feedData;
        jp1 liveInfo;
        FeedData feedData2;
        jp1 liveInfo2;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        FeedData feedData3;
        ha haVar = this.f122832n;
        boolean zP = p((haVar == null || (feedData3 = haVar.f424940f) == null) ? null : feedData3.getLiveInfo());
        V("start,canPlay:" + zP + ", " + str + ", " + isPlaying());
        if (zP) {
            ha haVar2 = this.f122832n;
            if (haVar2 == null || (feedData2 = haVar2.f424940f) == null || (liveInfo2 = feedData2.getLiveInfo()) == null || (tz3Var = (tz3) liveInfo2.getCustom(23)) == null || (gVar = tz3Var.f411177m) == null) {
                rz3Var = null;
            } else {
                uz3 uz3Var = new uz3();
                uz3Var.parseFrom(gVar.g());
                rz3Var = uz3Var.f412116f;
            }
            w wVar = this.txLivePlayer;
            if (wVar != null) {
                ((t) wVar).C(g2.c(g2.f297647a, "Finder.FinderLivePlayView", true, null, rz3Var, 0, 0, 52, null));
            }
            w wVar2 = this.txLivePlayer;
            if (wVar2 != null) {
                ((t) wVar2).E(this.playListener);
            }
            ha haVar3 = this.f122832n;
            if (haVar3 == null || (feedData = haVar3.f424940f) == null || (liveInfo = feedData.getLiveInfo()) == null || (string = liveInfo.getString(22)) == null) {
                string = "";
            }
            boolean z16 = true;
            boolean z17 = !(string.length() == 0);
            m2.j("WaveJBM", "FinderLivePlayView set isLowDelayMode[" + z17 + "],gameAppId[" + string + ']', null);
            if (this.f122846y0 && this.isSupportPauseResume) {
                X(str, 1, rz3Var, "resume", false);
                setPlayerAudioJitterBufferConfig(z17);
            } else {
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    if (k1.f230395b == 1 && k1.f230396c == 1) {
                        j1 j1Var = k1.f230397d;
                        if (j1Var != null) {
                            j1Var.f230375c = SystemClock.elapsedRealtime();
                        }
                        if (k1.f230400g) {
                            k1.f230400g = false;
                        } else {
                            k1.f230399f = false;
                        }
                    } else {
                        j1 j1Var2 = k1.f230397d;
                        if (j1Var2 != null) {
                            j1Var2.f230375c = SystemClock.elapsedRealtime();
                        }
                    }
                    j1 j1Var3 = k1.f230397d;
                    if (j1Var3 != null) {
                        j1Var3.f230375c = SystemClock.elapsedRealtime();
                    }
                    X(str, 1, rz3Var, "start", false);
                    setPlayerAudioJitterBufferConfig(z17);
                }
            }
            a0(false);
            h0 h0Var = (h0) bv4.n0.c(h0.class);
            u1 u1Var = u1.f434586f;
            ha haVar4 = this.f122832n;
            FeedData feedData4 = haVar4 != null ? haVar4.f424940f : null;
            h0Var.getClass();
            if (feedData4 != null) {
                d dVar = h0.f433914m;
                h4 h4Var = h0.f433913i;
                dVar.i(u1Var, h4Var.f433966u, String.valueOf(h4Var.f433967v), feedData4, null);
            }
            xb5.d dVar2 = xb5.d.f422270e;
            Z(6);
        }
    }

    public final void X(String str, int i16, rz3 rz3Var, String str2, boolean z16) {
        FeedData feedData;
        jp1 liveInfo;
        FeedData feedData2;
        String nickName;
        String str3;
        FeedData feedData3;
        jp1 liveInfo2;
        FeedData feedData4;
        String nickName2;
        FeedData feedData5;
        FeedData feedData6;
        FeedData feedData7;
        jp1 liveInfo3;
        FeedData feedData8;
        w wVar = this.txLivePlayer;
        long j16 = 0;
        if (wVar != null) {
            String strD = g0.f381988a.d(str);
            String str4 = strD == null ? "" : strD;
            ha haVar = this.f122832n;
            if (haVar == null || (feedData8 = haVar.f424940f) == null || (nickName2 = feedData8.getNickName()) == null) {
                nickName2 = "NULL";
            }
            String str5 = nickName2;
            ha haVar2 = this.f122832n;
            long j17 = (haVar2 == null || (feedData7 = haVar2.f424940f) == null || (liveInfo3 = feedData7.getLiveInfo()) == null) ? 0L : liveInfo3.getLong(0);
            ha haVar3 = this.f122832n;
            long feedId = (haVar3 == null || (feedData6 = haVar3.f424940f) == null) ? 0L : feedData6.getFeedId();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ha haVar4 = this.f122832n;
            ((t) wVar).H(new xh0.g0(str4, str5, j17, feedId, jElapsedRealtime, (haVar4 == null || (feedData5 = haVar4.f424940f) == null) ? null : feedData5.getLiveInfo()));
        }
        this.U = "FinderTab_" + kc.c();
        w wVar2 = this.txLivePlayer;
        if (wVar2 != null) {
            b02 b02Var = new b02();
            Context context = getContext();
            Context contextB = context instanceof AppCompatActivity ? context : null;
            if (contextB == null) {
                contextB = w1.f97146a.b();
            }
            b02Var.set(0, String.valueOf(M(contextB)));
            if (this.f122844x0) {
                str3 = this.U + "_isPrepare";
            } else {
                str3 = this.U;
            }
            b02Var.set(1, str3);
            ha haVar5 = this.f122832n;
            b02Var.set(3, Long.valueOf((haVar5 == null || (feedData4 = haVar5.f424940f) == null) ? 0L : feedData4.getFeedId()));
            ha haVar6 = this.f122832n;
            if (haVar6 != null && (feedData3 = haVar6.f424940f) != null && (liveInfo2 = feedData3.getLiveInfo()) != null) {
                j16 = liveInfo2.getLong(0);
            }
            b02Var.set(4, Long.valueOf(j16));
            b02Var.set(5, 0);
            ((t) wVar2).M(str, i16, rz3Var, b02Var, z16);
        }
        String str6 = str2 + ";url:" + str;
        ha haVar7 = this.f122832n;
        if (haVar7 == null || (feedData = haVar7.f424940f) == null || (liveInfo = feedData.getLiveInfo()) == null) {
            return;
        }
        y4 y4Var = y4.f434721a;
        long j18 = liveInfo.getLong(0);
        ha haVar8 = this.f122832n;
        y4Var.g(str6, j18, (haVar8 == null || (feedData2 = haVar8.f424940f) == null || (nickName = feedData2.getNickName()) == null) ? "" : nickName, 3);
    }

    public final void Z(int i16) {
        String userName;
        FeedData feedData;
        FeedData feedData2;
        FeedData feedData3;
        k4 k4Var = k4.f304092a;
        MMActivity mMActivityO = O(this);
        ha haVar = this.f122832n;
        long liveId = (haVar == null || (feedData3 = haVar.f424940f) == null) ? 0L : feedData3.getLiveId();
        ha haVar2 = this.f122832n;
        if (haVar2 == null || (feedData2 = haVar2.f424940f) == null || (userName = feedData2.getUserName()) == null) {
            userName = "";
        }
        ha haVar3 = this.f122832n;
        k4Var.k3(mMActivityO, liveId, userName, (haVar3 == null || (feedData = haVar3.f424940f) == null) ? 0 : feedData.getPosition(), i16);
    }

    @Override // pp2.k4
    public boolean a(double d16, boolean z16) {
        return false;
    }

    public final void a0(boolean z16) {
        if (this.f122846y0 == z16) {
            return;
        }
        this.f122846y0 = z16;
        V("updateIsPause: " + this.f122846y0);
        v.V(new v3(this));
    }

    @Override // pp2.k4
    public void b() {
        V("onRelease");
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            ((t) wVar).x();
        }
        b7 b7Var = this.liveFeedDecorator;
        if (b7Var != null) {
            ((qf) b7Var).m();
        }
        a0(false);
        y0.e(this.A, null, 1, null);
        this.onVideoLayoutChangeCallback = null;
    }

    public final void b0(boolean z16) {
        if (this.I == (!z16)) {
            return;
        }
        this.I = !z16;
        V("previewInVisible:" + this.I);
        if (this.f122831m) {
            g(this.f122839t, this.f122840u);
        }
    }

    @Override // pp2.k4
    public void c() {
        V("onUIDestroy");
        stop();
        this.onVideoLayoutChangeCallback = null;
    }

    public final void g(int i16, int i17) {
        r1 r1Var;
        boolean z16;
        FeedData feedData;
        FeedData feedData2;
        m2.j("Finder.FinderLivePlayView", "adjustLiveTopMargin videoW:" + i16 + ", videoH:" + i17, null);
        FrameLayout frameLayout = this.f122825e;
        if (frameLayout == null) {
            o.o("container");
            throw null;
        }
        Size sizeI = i(frameLayout, i16, i17);
        if (sizeI.getWidth() > 0 && sizeI.getHeight() > 0 && !o.b(sizeI, this.f122843x)) {
            this.f122843x = sizeI;
            V("curContainerSize:" + this.f122843x);
            if (this.K && (r1Var = this.f122823J) != null) {
                Size size = this.f122843x;
                o.g(size, "size");
                p1 p1Var = (p1) ((c0) r1Var).f295863a.f295876a;
                p1Var.getClass();
                if (p1Var.O2()) {
                    StringBuilder sb6 = new StringBuilder("onLivePlayerSizeChanged:");
                    sb6.append(size);
                    sb6.append(", feedId: ");
                    q0 q0Var = p1Var.B;
                    sb6.append((q0Var == null || (feedData = q0Var.f295959h) == null) ? null : Long.valueOf(feedData.getFeedId()));
                    m2.j("FinderVideoPassive", sb6.toString(), null);
                    FinderMegaVideoMiniView finderMegaVideoMiniViewM2 = p1Var.m2();
                    finderMegaVideoMiniViewM2.getClass();
                    ef2.e eVar = finderMegaVideoMiniViewM2.shapeType;
                    finderMegaVideoMiniViewM2.a(size);
                    if (eVar != finderMegaVideoMiniViewM2.shapeType) {
                        m2.j("FinderMegaVideoMiniView", "shapeType changed: " + eVar + " -> " + finderMegaVideoMiniViewM2.shapeType, null);
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        BallInfo ballInfo = p1Var.f87720d;
                        if (ballInfo.f87639i == null) {
                            ballInfo.f87639i = new Point();
                        }
                        ef2.c cVar = FinderMegaVideoMiniView.f114121s;
                        Resources resources = a3.f181960a.getResources();
                        o.f(resources, "getResources(...)");
                        Size sizeA = cVar.a(resources, p1Var.m2().getShapeType());
                        p1Var.f87720d.f87639i.x = sizeA.getWidth();
                        p1Var.f87720d.f87639i.y = sizeA.getHeight();
                        m2.j("BaseFinderMiniViewHelper", "LiveViewSize update %s", p1Var.f87720d.f87639i);
                        p1Var.G0();
                    }
                } else {
                    StringBuilder sb7 = new StringBuilder("currFeed mediaType: ");
                    q0 q0Var2 = p1Var.B;
                    sb7.append((q0Var2 == null || (feedData2 = q0Var2.f295959h) == null) ? null : Integer.valueOf(feedData2.getMediaType()));
                    sb7.append(", not live feed");
                    m2.j("FinderVideoPassive", sb7.toString(), null);
                }
            }
        }
        this.f122841v = i17;
        this.f122842w = i16;
        q qVar = this.onVideoLayoutChangeCallback;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(i16), Integer.valueOf(this.f122841v), this);
        }
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public Bitmap getBitmap() {
        int width = this.f122842w;
        if (width <= 0) {
            w3 w3Var = this.f122826f;
            if (w3Var == null) {
                o.o("textureView");
                throw null;
            }
            View videoView = w3Var.getVideoView();
            if (videoView == null && (videoView = this.f122826f) == null) {
                o.o("textureView");
                throw null;
            }
            width = videoView.getWidth();
        }
        int height = this.f122841v;
        if (height <= 0) {
            w3 w3Var2 = this.f122826f;
            if (w3Var2 == null) {
                o.o("textureView");
                throw null;
            }
            View videoView2 = w3Var2.getVideoView();
            if (videoView2 == null && (videoView2 = this.f122826f) == null) {
                o.o("textureView");
                throw null;
            }
            height = videoView2.getHeight();
        }
        w3 w3Var3 = this.f122826f;
        if (w3Var3 == null) {
            o.o("textureView");
            throw null;
        }
        TextureView videoView3 = w3Var3.getVideoView();
        if (videoView3 != null) {
            return videoView3.getBitmap(width, height);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy
    public ViewGroup getContentContainer() {
        FrameLayout frameLayout = this.f122825e;
        if (frameLayout != null) {
            return frameLayout;
        }
        o.o("container");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy
    /* renamed from: getContentContainerSize, reason: from getter */
    public Size getF122843x() {
        return this.f122843x;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    /* renamed from: getContextTag, reason: from getter */
    public int getF122838s() {
        return this.f122838s;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public ImageView getCoverImage() {
        Bitmap bitmap = getBitmap();
        if (bitmap == null) {
            return null;
        }
        w3 w3Var = this.f122826f;
        if (w3Var == null) {
            o.o("textureView");
            throw null;
        }
        int width = w3Var.getWidth();
        w3 w3Var2 = this.f122826f;
        if (w3Var2 == null) {
            o.o("textureView");
            throw null;
        }
        int[] iArrP = P(width, w3Var2.getHeight());
        int i16 = iArrP[0];
        int i17 = iArrP[1];
        ImageView imageView = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i17);
        int[] iArr = new int[2];
        w3 w3Var3 = this.f122826f;
        if (w3Var3 == null) {
            o.o("textureView");
            throw null;
        }
        w3Var3.getVideoView().getLocationOnScreen(iArr);
        if (T(this.f122839t, this.f122840u)) {
            layoutParams.topMargin = iArr[1];
        } else {
            layoutParams.leftMargin = iArr[0];
        }
        m2.j("Finder.FinderLivePlayView", "getCoverImage topMargin=" + layoutParams.topMargin + " leftMargin=" + layoutParams.leftMargin, null);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageBitmap(bitmap);
        return imageView;
    }

    @Override // pp2.l7
    public String getCurPlayUrl() {
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            return ((t) wVar).f423681m;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public long getCurrentPlayMs() {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public int getCurrentPlaySecond() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public long getCurrentStartPlayMs() {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public m getEventDetector() {
        return this;
    }

    @Override // sb5.m
    public sb5.k getEventDetectorAdapter() {
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            return ((t) wVar).f423677f;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public boolean getIsNeverStart() {
        return this.isNeverStart;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public boolean getIsShouldPlayResume() {
        return this.isShouldPlayResume;
    }

    public final pa getLifecycle() {
        return this.lifecycle;
    }

    public final b7 getLiveFeedDecorator() {
        return this.liveFeedDecorator;
    }

    public final q getOnVideoLayoutChangeCallback() {
        return this.onVideoLayoutChangeCallback;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public ViewParent getParentView() {
        return getParent();
    }

    public final a getPlayListener() {
        return this.playListener;
    }

    @Override // pp2.l7
    public int getPlayStatus() {
        return this.playStatus;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public Object getPlayer() {
        return this.txLivePlayer;
    }

    @Override // xm2.g9
    public View getRenderView() {
        w3 w3Var = this.f122826f;
        if (w3Var != null) {
            return w3Var.getVideoView();
        }
        o.o("textureView");
        throw null;
    }

    public final w getTxLivePlayer() {
        return this.txLivePlayer;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public j9 getVideoAdapter() {
        return this;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public int getVideoDuration() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public long getVideoDurationMs() {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public String getVideoMediaId() {
        String str;
        ha haVar = this.f122832n;
        return (haVar == null || (str = haVar.f424937c) == null) ? "" : str;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    /* renamed from: getVideoMediaInfo, reason: from getter */
    public ha getF122832n() {
        return this.f122832n;
    }

    public final oh5.l getVideoParam() {
        return new oh5.l(Integer.valueOf(this.f122839t), Integer.valueOf(this.f122840u));
    }

    @Override // xm2.g9
    public float getVideoRatio() {
        int i16;
        int i17 = this.f122840u;
        if (i17 == 0 || (i16 = this.f122839t) == 0) {
            return 0.0f;
        }
        return (i16 * 1.0f) / i17;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public FinderLivePlayView getVideoView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    /* renamed from: getVideoViewFocused, reason: from getter */
    public boolean getIsViewFocused() {
        return this.isViewFocused;
    }

    @Override // xm2.o9
    public void h() {
    }

    public final Size i(View view, int i16, int i17) {
        Size size;
        j8 j8Var = j8.f96799a;
        int iC = j8Var.c();
        int iA = j8Var.a();
        int iC2 = 0;
        boolean z16 = this.I || this.H;
        new Size(0, 0);
        if (z16 || i17 > i16 || iC > iA) {
            size = new Size(iC, iA);
            if (!this.K) {
                ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = -1;
                }
            }
        } else {
            RatioLayout ratioLayout = this.f122834p;
            if ((ratioLayout != null && ratioLayout.getWidth() == 0) || this.K) {
                iC2 = j8Var.c();
            } else {
                RatioLayout ratioLayout2 = this.f122834p;
                if (ratioLayout2 != null) {
                    iC2 = ratioLayout2.getWidth();
                }
            }
            int i18 = (int) ((i17 / i16) * iC2);
            int iE0 = k4.f304092a.E0(i16, i17);
            size = new Size(iC2, i18);
            if (!this.K) {
                ViewGroup.LayoutParams layoutParams2 = view != null ? view.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.width = iC2;
                    marginLayoutParams2.height = i18;
                    marginLayoutParams2.topMargin = iE0;
                }
                FrameLayout frameLayout = this.f122825e;
                if (frameLayout == null) {
                    o.o("container");
                    throw null;
                }
                frameLayout.requestLayout();
            }
        }
        return size;
    }

    @Override // pp2.k4
    public boolean isPlaying() {
        w wVar = this.txLivePlayer;
        return wVar != null && ((t) wVar).u();
    }

    public final boolean j() {
        b7 b7Var = this.liveFeedDecorator;
        if (b7Var != null) {
            ((qf) b7Var).c(this.f122839t, this.f122840u);
        }
        if (!this.f122831m) {
            return true;
        }
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            ((t) wVar).K(N(context, this.f122839t, this.f122840u));
        }
        g(this.f122839t, this.f122840u);
        return false;
    }

    public final void k(Long l16, String str, jp1 jp1Var) {
        if (l16 != null && l16.longValue() != 0) {
            if (!(str == null || str.length() == 0) && jp1Var != null) {
                if (!((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).we(jp1Var)) {
                    m2.j("Finder.FinderLivePlayView", "checkChargeLiveInvalid fail,isn't purchase live!", null);
                    return;
                }
                StringBuilder sb6 = new StringBuilder("checkChargeLiveInvalid ");
                sb6.append(jp1Var.getLong(0));
                sb6.append(" coroutineScope isActive:");
                x0 x0Var = this.A;
                sb6.append(y0.h(x0Var));
                m2.j("Finder.FinderLivePlayView", sb6.toString(), null);
                l.d(x0Var, null, null, new f3(jp1Var, this, l16, str, null), 3, null);
                return;
            }
        }
        StringBuilder sb7 = new StringBuilder("checkChargeLiveInvalid error,objectId:");
        sb7.append(l16);
        sb7.append(",nonceId:");
        sb7.append(str);
        sb7.append(",liveId:");
        sb7.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        m2.e("Finder.FinderLivePlayView", sb7.toString(), null);
    }

    public final void l(boolean z16) {
        FeedData feedData;
        m2.j("Finder.FinderLivePlayView", "checkChargeLivePlayPuase isLiveFreeTimerInit:" + this.isLiveFreeTimerInit + ", freeTimeOver:" + z16, null);
        if (z16) {
            w wVar = this.txLivePlayer;
            if (wVar != null) {
                w.s(wVar, false, false, false, 6, null);
            }
            U();
            return;
        }
        if (this.isLiveFreeTimerInit && getLiveFreeTimeManager().e()) {
            k liveFreeTimeManager = getLiveFreeTimeManager();
            ha haVar = this.f122832n;
            l62.e.a(liveFreeTimeManager, (haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getLiveId(), true, false, 4, null);
        }
    }

    @Override // xm2.o9
    /* renamed from: m */
    public boolean getU() {
        boolean zB = o.b(getTag(R.id.szl), Boolean.TRUE);
        m2.j("Finder.FinderLivePlayView", "isPreviewing: " + this.f122835p0 + " isAnimting: " + zB, null);
        return this.f122835p0 || zB;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        V("FinderLivePlayerView.size:" + getWidth() + ", " + getHeight());
    }

    public final boolean p(jp1 jp1Var) {
        if (!((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).we(jp1Var)) {
            m2.j("Finder.FinderLivePlayView", "checkChargeLivePlayStart live is normal live!", null);
            return true;
        }
        if (jp1Var != null ? qd2.a.f335566a.a(jp1Var, "Finder.FinderLivePlayView_checkChargeLivePlayStart") : false) {
            if (getLiveFreeTimeManager().e()) {
                m2.j("Finder.FinderLivePlayView", "charge live timer is running!", null);
            }
            getLiveFreeTimeManager().c(jp1Var != null ? (u52) jp1Var.getCustom(27) : null);
            return true;
        }
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            w.s(wVar, false, false, false, 6, null);
        }
        U();
        return false;
    }

    @Override // pp2.k4
    public boolean pause() {
        V("pause: isPause=" + this.f122846y0 + ",isMinimizeMode=" + this.K);
        boolean z16 = this.K;
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            ((t) wVar).O(false, true, z16);
        }
        a0(true);
        pa paVar = this.lifecycle;
        if (paVar != null) {
            ha haVar = this.f122832n;
            pa.f(paVar, haVar != null ? haVar.f424938d : null, null, 2, null);
        }
        K();
        return true;
    }

    @Override // pp2.k4
    public boolean play() {
        return true;
    }

    @Override // xm2.j9
    public void setContextSimpleName(String name) {
        o.g(name, "name");
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setContextTag(int i16) {
        this.f122838s = i16;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        o.g(texture, "texture");
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setFinderVideoPlayTrace(aq2.a aVar) {
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setFullScreenEnjoy(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public void setIMMVideoViewCallback(ma _callback) {
        o.g(_callback, "_callback");
        V("setIMMVideoViewCallback _callback:" + _callback.hashCode());
        this.f122828h = _callback;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy
    public void setInterceptDetach(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setIsShouldPlayResume(boolean z16) {
        V("setIsShouldPlayResume: " + z16);
        this.isShouldPlayResume = z16;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setIsShowBasicControls(boolean z16) {
    }

    public final void setLifecycle(pa paVar) {
        this.lifecycle = paVar;
    }

    public final void setLiveFeedDecorator(b7 b7Var) {
        this.liveFeedDecorator = b7Var;
    }

    public final void setLiveFreeTimerInit(boolean z16) {
        this.isLiveFreeTimerInit = z16;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public void setLoop(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public void setMute(boolean z16) {
        V("setMute " + z16);
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            ((t) wVar).D(z16);
        }
    }

    public final void setNeverStart(boolean z16) {
        this.isNeverStart = z16;
    }

    public final void setOnVideoLayoutChangeCallback(q qVar) {
        this.onVideoLayoutChangeCallback = qVar;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy
    public void setPlayCallback(r1 r1Var) {
        V("miniPlayCallback:" + r1Var);
        this.f122823J = r1Var;
    }

    public void setPlayStatus(int i16) {
        this.playStatus = i16;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setPreloadedView(boolean z16) {
        this.isPreloadedView = z16;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy
    public void setPreview(boolean z16) {
        V("setPreview: " + z16);
        this.f122835p0 = z16;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setScaleType(com.tencent.mm.pluginsdk.ui.k1 scaleType) {
        o.g(scaleType, "scaleType");
        m2.j("Finder.FinderLivePlayView", "setScaleType scaleType: " + scaleType, null);
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            ((t) wVar).K((scaleType != com.tencent.mm.pluginsdk.ui.k1.CONTAIN || this.K) ? 0 : 1);
        }
    }

    public final void setShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    public final void setSupportPauseResume(boolean z16) {
        this.isSupportPauseResume = z16;
    }

    public final void setTxLivePlayer(w wVar) {
        this.txLivePlayer = wVar;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setVideoMuteListener(ia muteListener) {
        o.g(muteListener, "muteListener");
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, xm2.o9
    public void setVideoPlayLifecycle(pa paVar) {
        StringBuilder sb6 = new StringBuilder("setVideoPlayLifecycle _callback:");
        sb6.append(paVar != null ? paVar.hashCode() : 0);
        V(sb6.toString());
        this.lifecycle = paVar;
    }

    @Override // com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy, pp2.k4
    public void setVideoViewFocused(boolean z16) {
        getEnterLiveStep().clear();
        LinkedList<xz3> enterLiveStep = getEnterLiveStep();
        xz3 xz3Var = new xz3();
        xz3Var.set(0, "ViewFocus");
        xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
        enterLiveStep.add(xz3Var);
        m2.j("Finder.FinderLivePlayView", "setVideoViewFocused " + z16, null);
        this.isViewFocused = z16;
    }

    public final void setViewFocused(boolean z16) {
        this.isViewFocused = z16;
    }

    @Override // pp2.k4
    public void stop() {
        V("stop");
        l(false);
        w wVar = this.txLivePlayer;
        if (wVar != null) {
            w.s(wVar, true, false, false, 6, null);
        }
        a0(false);
        this.isNeverStart = true;
        this.Q = false;
        pa paVar = this.lifecycle;
        if (paVar != null) {
            pa.v(paVar, this.f122832n, null, 2, null);
        }
        ni0.g gVar = this.M;
        if (gVar != null) {
            gVar.c();
        }
        setPlayStatus(0);
    }

    @Override // xm2.o9
    public void u() {
        Bitmap bitmap = getBitmap();
        if (bitmap != null) {
            w3 w3Var = this.f122826f;
            if (w3Var == null) {
                o.o("textureView");
                throw null;
            }
            int width = w3Var.getWidth();
            w3 w3Var2 = this.f122826f;
            if (w3Var2 == null) {
                o.o("textureView");
                throw null;
            }
            int[] iArrP = P(width, w3Var2.getHeight());
            int i16 = iArrP[0];
            int i17 = iArrP[1];
            ImageView imageView = new ImageView(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i17);
            layoutParams.gravity = 17;
            imageView.setImageBitmap(bitmap);
            FrameLayout frameLayout = this.f122825e;
            if (frameLayout == null) {
                o.o("container");
                throw null;
            }
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setBackgroundColor(-16777216);
            w3 w3Var3 = this.f122826f;
            if (w3Var3 == null) {
                o.o("textureView");
                throw null;
            }
            int width2 = w3Var3.getWidth();
            w3 w3Var4 = this.f122826f;
            if (w3Var4 == null) {
                o.o("textureView");
                throw null;
            }
            frameLayout.addView(imageView2, new FrameLayout.LayoutParams(width2, w3Var4.getHeight()));
            FrameLayout frameLayout2 = this.f122825e;
            if (frameLayout2 != null) {
                frameLayout2.addView(imageView, layoutParams);
            } else {
                o.o("container");
                throw null;
            }
        }
    }

    @Override // xm2.o9
    public void v(s4 video, boolean z16, FeedData feedData) {
        o.g(video, "video");
        o.g(feedData, "feedData");
        V("setVideoMediaInfo " + video.getUrl());
        this.f122832n = new ha(video.getUrl(), video.getPath(), video.m(), video.e(), video, feedData);
        String coverUrl = getCoverUrl();
        if (!(coverUrl == null || coverUrl.length() == 0)) {
            ImageView imageView = this.f122833o;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            m1 m1Var = new m1((ij0.e) ((oh5.n) ((oe2.p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            if (coverUrl == null) {
                coverUrl = "";
            }
            gj0.c cVarA = m1Var.a(new s0(coverUrl));
            cVarA.f247285d = new u3(this);
            cVarA.f();
            b0(false);
        }
        b7 b7Var = this.liveFeedDecorator;
        if (b7Var != null) {
            ((qf) b7Var).n(feedData, null);
        }
    }

    @Override // pp2.k4
    public boolean w(double d16, boolean z16, int i16) {
        return false;
    }

    @Override // pp2.k4
    /* renamed from: x, reason: from getter */
    public boolean getQ() {
        return this.Q;
    }

    @Override // xm2.o9
    public int z() {
        String str;
        FeedData feedData;
        FeedData feedData2;
        V("pauseWithCancel: isPause=" + this.f122846y0);
        if (!this.isNeverStart && !this.f122846y0) {
            LiveRoomPlayStatusStruct liveRoomPlayStatusStruct = new LiveRoomPlayStatusStruct();
            int playStatus = getPlayStatus();
            w wVar = this.txLivePlayer;
            if (wVar == null || (str = ((t) wVar).f423681m) == null) {
                str = this.D;
            }
            long j16 = wVar != null ? ((t) wVar).j() : this.E;
            ha haVar = this.f122832n;
            String strValueOf = String.valueOf((haVar == null || (feedData2 = haVar.f424940f) == null) ? null : Long.valueOf(feedData2.getLiveId()));
            ha haVar2 = this.f122832n;
            String nickName = (haVar2 == null || (feedData = haVar2.f424940f) == null) ? null : feedData.getNickName();
            zm.a(liveRoomPlayStatusStruct, 4L, playStatus, str, j16, strValueOf, nickName == null ? "" : nickName);
        }
        q2 q2Var = this.B;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        w wVar2 = this.txLivePlayer;
        if (wVar2 != null) {
            w.s(wVar2, false, false, false, 6, null);
        }
        setPlayStatus(0);
        this.D = "";
        this.E = 0L;
        a0(true);
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f122838s = -1;
        this.f122839t = -1;
        this.f122840u = -1;
        j8 j8Var = j8.f96799a;
        this.f122843x = new Size(j8Var.c(), j8Var.a());
        this.A = y0.b();
        this.D = "";
        this.liveFreeTimeManager = h.a(new o3(this));
        this.N = new h3(this);
        this.playListener = new s3(this);
        this.enterLiveStep = h.a(g3.f424918d);
        this.U = "";
        this.isNeverStart = true;
        Q();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePlayView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f122838s = -1;
        this.f122839t = -1;
        this.f122840u = -1;
        j8 j8Var = j8.f96799a;
        this.f122843x = new Size(j8Var.c(), j8Var.a());
        this.A = y0.b();
        this.D = "";
        this.liveFreeTimeManager = h.a(new o3(this));
        this.N = new h3(this);
        this.playListener = new s3(this);
        this.enterLiveStep = h.a(g3.f424918d);
        this.U = "";
        this.isNeverStart = true;
        Q();
    }
}
