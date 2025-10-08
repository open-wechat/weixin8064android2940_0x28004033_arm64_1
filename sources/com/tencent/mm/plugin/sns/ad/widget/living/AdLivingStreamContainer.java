package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.l0;
import bv3.t0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.flow.q2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.chromium.base.BaseSwitches;
import wk5.n0;
import wq4.a21;
import wq4.jp1;
import wq4.q84;
import wq4.v61;
import wq4.xy3;
import y45.r1;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\b\u0016\u0012\b\u0010\u00bb\u0001\u001a\u00030\u00ba\u0001\u00a2\u0006\u0006\b\u00bc\u0001\u0010\u00bd\u0001B!\b\u0016\u0012\b\u0010\u00bb\u0001\u001a\u00030\u00ba\u0001\u0012\n\u0010\u00bf\u0001\u001a\u0005\u0018\u00010\u00be\u0001\u00a2\u0006\u0006\b\u00bc\u0001\u0010\u00c0\u0001B*\b\u0016\u0012\b\u0010\u00bb\u0001\u001a\u00030\u00ba\u0001\u0012\n\u0010\u00bf\u0001\u001a\u0005\u0018\u00010\u00be\u0001\u0012\u0007\u0010\u00c1\u0001\u001a\u00020\u0003\u00a2\u0006\u0006\b\u00bc\u0001\u0010\u00c2\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\t\u001a\u00020\u0007H\u0007J\b\u0010\n\u001a\u00020\u0007H\u0007R$\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010!\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010M\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010]\u001a\u0004\u0018\u00010V8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010d\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010l\u001a\u00020e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0017\u0010r\u001a\u00020m8\u0006\u00a2\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\"\u0010v\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bs\u0010_\u001a\u0004\bt\u0010a\"\u0004\bu\u0010cR\"\u0010~\u001a\u00020w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R(\u0010\u0085\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u0089\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0086\u0001\u0010_\u001a\u0005\b\u0087\u0001\u0010a\"\u0005\b\u0088\u0001\u0010cR)\u0010\u008d\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u0080\u0001\u001a\u0006\b\u008b\u0001\u0010\u0082\u0001\"\u0006\b\u008c\u0001\u0010\u0084\u0001R&\u0010\u0091\u0001\u001a\u00020w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008e\u0001\u0010y\u001a\u0005\b\u008f\u0001\u0010{\"\u0005\b\u0090\u0001\u0010}R&\u0010\u0095\u0001\u001a\u00020w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0092\u0001\u0010y\u001a\u0005\b\u0093\u0001\u0010{\"\u0005\b\u0094\u0001\u0010}R&\u0010\u0099\u0001\u001a\u00020w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0096\u0001\u0010y\u001a\u0005\b\u0097\u0001\u0010{\"\u0005\b\u0098\u0001\u0010}R)\u0010\u009d\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0080\u0001\u001a\u0006\b\u009b\u0001\u0010\u0082\u0001\"\u0006\b\u009c\u0001\u0010\u0084\u0001R&\u0010\u00a1\u0001\u001a\u00020w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009e\u0001\u0010y\u001a\u0005\b\u009f\u0001\u0010{\"\u0005\b\u00a0\u0001\u0010}R)\u0010\u00a5\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a2\u0001\u0010\u0080\u0001\u001a\u0006\b\u00a3\u0001\u0010\u0082\u0001\"\u0006\b\u00a4\u0001\u0010\u0084\u0001R)\u0010\u00a9\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a6\u0001\u0010\u0080\u0001\u001a\u0006\b\u00a7\u0001\u0010\u0082\u0001\"\u0006\b\u00a8\u0001\u0010\u0084\u0001R)\u0010\u00ad\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00aa\u0001\u0010\u0080\u0001\u001a\u0006\b\u00ab\u0001\u0010\u0082\u0001\"\u0006\b\u00ac\u0001\u0010\u0084\u0001R)\u0010\u00b1\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ae\u0001\u0010\u0080\u0001\u001a\u0006\b\u00af\u0001\u0010\u0082\u0001\"\u0006\b\u00b0\u0001\u0010\u0084\u0001R)\u0010\u00b5\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b2\u0001\u0010\u0080\u0001\u001a\u0006\b\u00b3\u0001\u0010\u0082\u0001\"\u0006\b\u00b4\u0001\u0010\u0084\u0001R\u001a\u0010\u00b9\u0001\u001a\u0005\u0018\u00010\u00b6\u00018BX\u0082\u0004\u00a2\u0006\b\u001a\u0006\b\u00b7\u0001\u0010\u00b8\u0001\u00a8\u0006\u00c3\u0001"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/living/AdLivingStreamContainer;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/x;", "", "getAdLivingDisplayType", "", "enabled", "Loh5/f0;", "setEventListenerEnabled", "onUIPause", "onUIDestroy", "d", "Landroid/widget/FrameLayout;", "getMPlayerContainer", "()Landroid/widget/FrameLayout;", "setMPlayerContainer", "(Landroid/widget/FrameLayout;)V", "mPlayerContainer", "e", "getMPlayerContainerBackground", "setMPlayerContainerBackground", "mPlayerContainerBackground", "Landroid/widget/ImageView;", "f", "Landroid/widget/ImageView;", "getMBackgroundMaskView", "()Landroid/widget/ImageView;", "setMBackgroundMaskView", "(Landroid/widget/ImageView;)V", "mBackgroundMaskView", "g", "getMThumbView", "setMThumbView", "mThumbView", "h", "getMStatusIcon", "setMStatusIcon", "mStatusIcon", "Landroid/widget/ProgressBar;", "i", "Landroid/widget/ProgressBar;", "getMLoading", "()Landroid/widget/ProgressBar;", "setMLoading", "(Landroid/widget/ProgressBar;)V", "mLoading", "Lkotlinx/coroutines/x0;", "m", "Lkotlinx/coroutines/x0;", "getScope", "()Lkotlinx/coroutines/x0;", "setScope", "(Lkotlinx/coroutines/x0;)V", "scope", "Ly00/i0;", "n", "Ly00/i0;", "getMPlayer", "()Ly00/i0;", "setMPlayer", "(Ly00/i0;)V", "mPlayer", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", "o", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", "getMFinderObject", "()Lcom/tencent/mm/protocal/protobuf/FinderObject;", "setMFinderObject", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "mFinderObject", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "p", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "getMSnsInfo", "()Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "setMSnsInfo", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "mSnsInfo", "Lwq4/a21;", "q", "Lwq4/a21;", "getMGetLiveInfoResp", "()Lwq4/a21;", "setMGetLiveInfoResp", "(Lwq4/a21;)V", "mGetLiveInfoResp", "Lwq4/v61;", "r", "Lwq4/v61;", "getMFinderJoinLiveResp", "()Lwq4/v61;", "setMFinderJoinLiveResp", "(Lwq4/v61;)V", "mFinderJoinLiveResp", "s", "Z", "getMNeedExitAdRoomReq", "()Z", "setMNeedExitAdRoomReq", "(Z)V", "mNeedExitAdRoomReq", "", "t", "J", "getStartEnterAdLiveRoomTime", "()J", "setStartEnterAdLiveRoomTime", "(J)V", "startEnterAdLiveRoomTime", "Lcom/tencent/mm/sdk/platformtools/q3;", "u", "Lcom/tencent/mm/sdk/platformtools/q3;", "getMmHandler", "()Lcom/tencent/mm/sdk/platformtools/q3;", "mmHandler", BaseSwitches.V, "getMIsEnterAdRoom", "setMIsEnterAdRoom", "mIsEnterAdRoom", "", "w", "Ljava/lang/String;", "getMAdData", "()Ljava/lang/String;", "setMAdData", "(Ljava/lang/String;)V", "mAdData", "x", "I", "getMSource", "()I", "setMSource", "(I)V", "mSource", "y", "getMIsPlayCompleted", "setMIsPlayCompleted", "mIsPlayCompleted", "z", "getMPlayerStatus", "setMPlayerStatus", "mPlayerStatus", ExifInterface.GPS_DIRECTION_TRUE, "getMSnsId", "setMSnsId", "mSnsId", "U", "getMUxInfo", "setMUxInfo", "mUxInfo", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "getMAdExtInfo", "setMAdExtInfo", "mAdExtInfo", ExifInterface.LONGITUDE_WEST, "getMScene", "setMScene", "mScene", "p0", "getMFinderUsername", "setMFinderUsername", "mFinderUsername", "x0", "getMDisplayType", "setMDisplayType", "mDisplayType", "y0", "getMShowFrontImage", "setMShowFrontImage", "mShowFrontImage", "l1", "getMShowBrandWallpaperImage", "setMShowBrandWallpaperImage", "mShowBrandWallpaperImage", "p1", "getMHorizontalGravity", "setMHorizontalGravity", "mHorizontalGravity", "q1", "getMVerticalGravity", "setMVerticalGravity", "mVerticalGravity", "Luq3/f0;", "getAdFinderLiveStreamInfo", "()Luq3/f0;", "adFinderLiveStreamInfo", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdLivingStreamContainer extends FrameLayout implements androidx.lifecycle.x {

    /* renamed from: s1 */
    public static final /* synthetic */ int f153837s1 = 0;
    public long A;
    public long B;
    public long C;
    public boolean D;
    public boolean E;
    public long F;
    public final h2 G;
    public final h2 H;
    public d I;

    /* renamed from: J */
    public c f153838J;
    public boolean K;
    public ImageView L;
    public ImageView M;
    public boolean N;
    public final di5.a P;
    public final di5.a Q;
    public final di5.p R;
    public final q0 S;

    /* renamed from: T */
    public String mSnsId;

    /* renamed from: U, reason: from kotlin metadata */
    public String mUxInfo;

    /* renamed from: V */
    public String mAdExtInfo;

    /* renamed from: W */
    public int mScene;

    /* renamed from: d, reason: from kotlin metadata */
    public FrameLayout mPlayerContainer;

    /* renamed from: e, reason: from kotlin metadata */
    public FrameLayout mPlayerContainerBackground;

    /* renamed from: f, reason: from kotlin metadata */
    public ImageView mBackgroundMaskView;

    /* renamed from: g, reason: from kotlin metadata */
    public ImageView mThumbView;

    /* renamed from: h, reason: from kotlin metadata */
    public ImageView mStatusIcon;

    /* renamed from: i, reason: from kotlin metadata */
    public ProgressBar mLoading;

    /* renamed from: l1, reason: from kotlin metadata */
    public int mShowBrandWallpaperImage;

    /* renamed from: m, reason: from kotlin metadata */
    public x0 scope;

    /* renamed from: n, reason: from kotlin metadata */
    public y00.i0 mPlayer;

    /* renamed from: o, reason: from kotlin metadata */
    public FinderObject mFinderObject;

    /* renamed from: p, reason: from kotlin metadata */
    public SnsInfo mSnsInfo;

    /* renamed from: p0, reason: from kotlin metadata */
    public String mFinderUsername;

    /* renamed from: p1, reason: from kotlin metadata */
    public int mHorizontalGravity;

    /* renamed from: q, reason: from kotlin metadata */
    public a21 mGetLiveInfoResp;

    /* renamed from: q1, reason: from kotlin metadata */
    public int mVerticalGravity;

    /* renamed from: r, reason: from kotlin metadata */
    public v61 mFinderJoinLiveResp;

    /* renamed from: r1 */
    public final IListener f153855r1;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean mNeedExitAdRoomReq;

    /* renamed from: t, reason: from kotlin metadata */
    public long startEnterAdLiveRoomTime;

    /* renamed from: u, reason: from kotlin metadata */
    public final q3 mmHandler;

    /* renamed from: v */
    public boolean mIsEnterAdRoom;

    /* renamed from: w, reason: from kotlin metadata */
    public String mAdData;

    /* renamed from: x, reason: from kotlin metadata */
    public int mSource;

    /* renamed from: x0, reason: from kotlin metadata */
    public int mDisplayType;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean mIsPlayCompleted;

    /* renamed from: y0, reason: from kotlin metadata */
    public int mShowFrontImage;

    /* renamed from: z, reason: from kotlin metadata */
    public int mPlayerStatus;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdLivingStreamContainer(Context context) {
        this(context, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer r7, java.lang.String r8, wq4.q84 r9, int r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            java.lang.String r0 = "access$createBlurBitmap"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r7.getClass()
            java.lang.String r2 = "createBlurBitmap"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            boolean r3 = r12 instanceof com.tencent.mm.plugin.sns.ad.widget.living.e
            if (r3 == 0) goto L22
            r3 = r12
            com.tencent.mm.plugin.sns.ad.widget.living.e r3 = (com.tencent.mm.plugin.sns.ad.widget.living.e) r3
            int r4 = r3.f153917f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L22
            int r4 = r4 - r5
            r3.f153917f = r4
            goto L27
        L22:
            com.tencent.mm.plugin.sns.ad.widget.living.e r3 = new com.tencent.mm.plugin.sns.ad.widget.living.e
            r3.<init>(r7, r12)
        L27:
            java.lang.Object r7 = r3.f153915d
            uh5.a r12 = uh5.a.f373049d
            int r4 = r3.f153917f
            r5 = 1
            if (r4 == 0) goto L41
            if (r4 != r5) goto L36
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            throw r7
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.mm.plugin.sns.ad.widget.living.u r7 = com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e
            com.tencent.mm.sdk.platformtools.u2 r7 = r7.b()
            java.lang.Object r7 = r7.get(r8)
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            if (r7 != 0) goto L68
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293216c
            com.tencent.mm.plugin.sns.ad.widget.living.f r8 = new com.tencent.mm.plugin.sns.ad.widget.living.f
            r4 = 0
            r8.<init>(r9, r10, r11, r4)
            r3.f153917f = r5
            java.lang.Object r7 = kotlinx.coroutines.l.g(r7, r8, r3)
            if (r7 != r12) goto L66
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L6c
        L66:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
        L68:
            r12 = r7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L6c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer.a(com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer, java.lang.String, wq4.q84, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ uq3.f0 b(AdLivingStreamContainer adLivingStreamContainer) {
        SnsMethodCalculate.markStartTimeMs("access$getAdFinderLiveStreamInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        uq3.f0 adFinderLiveStreamInfo = adLivingStreamContainer.getAdFinderLiveStreamInfo();
        SnsMethodCalculate.markEndTimeMs("access$getAdFinderLiveStreamInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return adFinderLiveStreamInfo;
    }

    public static final /* synthetic */ int c(AdLivingStreamContainer adLivingStreamContainer) {
        SnsMethodCalculate.markStartTimeMs("access$getAdLivingDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int adLivingDisplayType = adLivingStreamContainer.getAdLivingDisplayType();
        SnsMethodCalculate.markEndTimeMs("access$getAdLivingDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return adLivingDisplayType;
    }

    public static final void d(AdLivingStreamContainer adLivingStreamContainer, int i16, int i17) {
        Integer numValueOf;
        int i18;
        int i19;
        uq3.e0 e0VarB;
        Integer numValueOf2;
        uq3.e0 e0VarB2;
        SnsMethodCalculate.markStartTimeMs("access$layoutPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        adLivingStreamContainer.getClass();
        SnsMethodCalculate.markStartTimeMs("layoutPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i26 = adLivingStreamContainer.getLayoutParams().width;
        int i27 = adLivingStreamContainer.getLayoutParams().height;
        FrameLayout frameLayout = adLivingStreamContainer.mPlayerContainer;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && i26 > 0 && i27 > 0 && i17 > 0 && i16 > 0) {
            FrameLayout frameLayout2 = adLivingStreamContainer.mPlayerContainer;
            if (frameLayout2 != null) {
                frameLayout2.setTranslationX(0.0f);
            }
            FrameLayout frameLayout3 = adLivingStreamContainer.mPlayerContainer;
            if (frameLayout3 != null) {
                frameLayout3.setTranslationY(0.0f);
            }
            int adLivingDisplayType = adLivingStreamContainer.getAdLivingDisplayType();
            if (i26 / i27 <= i16 / i17) {
                if (adLivingDisplayType == 1) {
                    int iA = i26 - bv3.d0.a(16);
                    int iA2 = i27 - bv3.d0.a(16);
                    int i28 = (iA * i17) / i16;
                    uq3.f0 adFinderLiveStreamInfo = adLivingStreamContainer.getAdFinderLiveStreamInfo();
                    if (adFinderLiveStreamInfo == null || (e0VarB2 = adFinderLiveStreamInfo.b()) == null) {
                        numValueOf2 = null;
                    } else {
                        SnsMethodCalculate.markStartTimeMs("getVerticalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
                        SnsMethodCalculate.markEndTimeMs("getVerticalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
                        numValueOf2 = Integer.valueOf(e0VarB2.f374886b);
                    }
                    int i29 = (numValueOf2 != null && numValueOf2.intValue() == 1) ? 0 : (numValueOf2 != null && numValueOf2.intValue() == 2) ? iA2 - i28 : (numValueOf2 != null && numValueOf2.intValue() == 0) ? (iA2 - i28) / 2 : (iA2 - i28) / 2;
                    layoutParams2.width = iA;
                    layoutParams2.height = i28;
                    layoutParams2.leftMargin = bv3.d0.a(8);
                    layoutParams2.rightMargin = bv3.d0.a(8);
                    layoutParams2.topMargin = i29 + bv3.d0.a(8);
                    layoutParams2.bottomMargin = 0;
                } else if (adLivingDisplayType != 2) {
                    int i36 = (i26 * i17) / i16;
                    int i37 = (i27 - i36) / 2;
                    layoutParams2.width = i26;
                    layoutParams2.height = i36;
                    layoutParams2.leftMargin = 0;
                    layoutParams2.rightMargin = 0;
                    layoutParams2.topMargin = i37;
                    layoutParams2.bottomMargin = i37;
                } else {
                    int i38 = (i27 * i16) / i17;
                    int i39 = (i38 - i26) / 2;
                    layoutParams2.width = i38;
                    layoutParams2.height = i27;
                    layoutParams2.leftMargin = 0;
                    layoutParams2.rightMargin = 0;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    FrameLayout frameLayout4 = adLivingStreamContainer.mPlayerContainer;
                    if (frameLayout4 != null) {
                        frameLayout4.setTranslationX(-i39);
                    }
                }
            } else if (adLivingDisplayType == 1) {
                int iA3 = i26 - bv3.d0.a(16);
                int iA4 = i27 - bv3.d0.a(16);
                int i46 = (iA4 * i16) / i17;
                uq3.f0 adFinderLiveStreamInfo2 = adLivingStreamContainer.getAdFinderLiveStreamInfo();
                if (adFinderLiveStreamInfo2 == null || (e0VarB = adFinderLiveStreamInfo2.b()) == null) {
                    numValueOf = null;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getHorizontalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
                    SnsMethodCalculate.markEndTimeMs("getHorizontalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
                    numValueOf = Integer.valueOf(e0VarB.f374885a);
                }
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    i19 = 0;
                } else {
                    if (numValueOf == null) {
                        i18 = 2;
                    } else {
                        i18 = 2;
                        if (numValueOf.intValue() == 2) {
                            i19 = iA3 - i46;
                        }
                    }
                    i19 = (numValueOf != null && numValueOf.intValue() == 0) ? (iA3 - i46) / i18 : (iA3 - i46) / i18;
                }
                layoutParams2.width = i46;
                layoutParams2.height = iA4;
                layoutParams2.leftMargin = i19 + bv3.d0.a(8);
                layoutParams2.rightMargin = bv3.d0.a(8);
                layoutParams2.topMargin = bv3.d0.a(8);
                layoutParams2.bottomMargin = 0;
            } else if (adLivingDisplayType != 2) {
                int i47 = (i27 * i16) / i17;
                int i48 = (i26 - i47) / 2;
                layoutParams2.width = i47;
                layoutParams2.height = i27;
                layoutParams2.leftMargin = i48;
                layoutParams2.rightMargin = i48;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            } else {
                int i49 = (i26 * i17) / i16;
                int i56 = (i49 - i27) / 2;
                layoutParams2.width = i26;
                layoutParams2.height = i49;
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = 0;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
                FrameLayout frameLayout5 = adLivingStreamContainer.mPlayerContainer;
                if (frameLayout5 != null) {
                    frameLayout5.setTranslationY(-i56);
                }
            }
            FrameLayout frameLayout6 = adLivingStreamContainer.mPlayerContainer;
            if (frameLayout6 != null) {
                frameLayout6.setLayoutParams(layoutParams2);
            }
            if (adLivingDisplayType == 1) {
                FrameLayout frameLayout7 = adLivingStreamContainer.mPlayerContainer;
                if (frameLayout7 != null) {
                    frameLayout7.setOutlineProvider(new r1(bv3.d0.a(10)));
                }
                FrameLayout frameLayout8 = adLivingStreamContainer.mPlayerContainer;
                if (frameLayout8 != null) {
                    frameLayout8.setClipToOutline(true);
                }
            } else {
                FrameLayout frameLayout9 = adLivingStreamContainer.mPlayerContainer;
                if (frameLayout9 != null) {
                    frameLayout9.setOutlineProvider(null);
                }
                FrameLayout frameLayout10 = adLivingStreamContainer.mPlayerContainer;
                if (frameLayout10 != null) {
                    frameLayout10.setClipToOutline(false);
                }
            }
        }
        m2.j("MicroMsg.AdLivingStreamContainer", "layoutPlayerContainer, container width is " + i26 + ", container height is " + i27 + ", size width is " + i16 + ", size height is " + i17, null);
        SnsMethodCalculate.markEndTimeMs("layoutPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        SnsMethodCalculate.markEndTimeMs("access$layoutPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            java.lang.String r0 = "access$tryDownloadBitmap"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r7.getClass()
            java.lang.String r2 = "tryDownloadBitmap"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            boolean r3 = r9 instanceof com.tencent.mm.plugin.sns.ad.widget.living.s
            if (r3 == 0) goto L23
            r3 = r9
            com.tencent.mm.plugin.sns.ad.widget.living.s r3 = (com.tencent.mm.plugin.sns.ad.widget.living.s) r3
            int r4 = r3.f153976f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L23
            int r4 = r4 - r5
            r3.f153976f = r4
            goto L28
        L23:
            com.tencent.mm.plugin.sns.ad.widget.living.s r3 = new com.tencent.mm.plugin.sns.ad.widget.living.s
            r3.<init>(r7, r9)
        L28:
            java.lang.Object r7 = r3.f153974d
            uh5.a r9 = uh5.a.f373049d
            int r4 = r3.f153976f
            r5 = 1
            if (r4 == 0) goto L42
            if (r4 != r5) goto L37
            kotlin.ResultKt.throwOnFailure(r7)
            goto L68
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            throw r7
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            if (r8 == 0) goto L50
            boolean r7 = wk5.n0.K(r8)
            if (r7 == 0) goto L4e
            goto L50
        L4e:
            r7 = 0
            goto L51
        L50:
            r7 = r5
        L51:
            if (r7 == 0) goto L58
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            r9 = 0
            goto L6e
        L58:
            qu3.r r7 = qu3.r.f340370a
            r3.f153976f = r5
            r4 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r7 = r7.a(r8, r4, r3)
            if (r7 != r9) goto L68
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L6e
        L68:
            r9 = r7
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L6e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer.e(com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final uq3.f0 getAdFinderLiveStreamInfo() {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("getAdFinderLiveStreamInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        SnsInfo snsInfo = this.mSnsInfo;
        uq3.f0 f0Var = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adFinderLiveStreamInfo;
        SnsMethodCalculate.markEndTimeMs("getAdFinderLiveStreamInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return f0Var;
    }

    private final int getAdLivingDisplayType() {
        int i16;
        ADXml adXml;
        sq3.a aVar;
        Integer num;
        SnsMethodCalculate.markStartTimeMs("getAdLivingDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        SnsInfo snsInfo = this.mSnsInfo;
        if (snsInfo != null && (adXml = snsInfo.getAdXml()) != null && (aVar = adXml.dynamicCommonConfig) != null && (num = aVar.f357973c) != null) {
            int iIntValue = num.intValue();
            SnsMethodCalculate.markEndTimeMs("getAdLivingDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return iIntValue;
        }
        uq3.f0 adFinderLiveStreamInfo = getAdFinderLiveStreamInfo();
        if (adFinderLiveStreamInfo != null) {
            SnsMethodCalculate.markStartTimeMs("getDisplayType", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
            i16 = adFinderLiveStreamInfo.f374895c;
            SnsMethodCalculate.markEndTimeMs("getDisplayType", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        } else {
            i16 = 0;
        }
        SnsMethodCalculate.markEndTimeMs("getAdLivingDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("calcEnterAdLiveRoomParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        m2.j("MicroMsg.AdLivingStreamContainer", "calcEnterAdLiveRoomParams, startEnterAdLiveRoomTime is " + this.startEnterAdLiveRoomTime + ", enterAdLiveRoomTimeInterval is " + this.F + ", update enterAdLiveRoomTimeInterval is " + (System.currentTimeMillis() - this.startEnterAdLiveRoomTime), null);
        if (this.startEnterAdLiveRoomTime > 0) {
            this.F += System.currentTimeMillis() - this.startEnterAdLiveRoomTime;
            this.startEnterAdLiveRoomTime = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("calcEnterAdLiveRoomParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("doAdChannelReport", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        boolean z16 = this.E;
        m2.j("MicroMsg.AdLivingStreamContainer", "doAdChannelReport, snsId is " + this.mSnsId + ", uxInfo is " + this.mUxInfo + ", adExtInfo is " + this.mAdExtInfo + ", scene is " + this.mScene + ", mTotalPlayTime is " + this.A + ", joinLiveFlag is " + (z16 ? 1 : 0) + ", mJoinLiveStartTimestamp is " + this.B + ", mJoinLiveEndTimestamp is " + this.C, null);
        a aVar = new a();
        String str = this.mSnsId;
        String str2 = this.mUxInfo;
        String str3 = this.mAdExtInfo;
        int i16 = this.mScene;
        Long lValueOf = Long.valueOf(this.A);
        Integer numValueOf = Integer.valueOf(z16 ? 1 : 0);
        Long lValueOf2 = Long.valueOf(this.B);
        Long lValueOf3 = Long.valueOf(this.C);
        int i17 = this.mDisplayType;
        int i18 = this.mShowFrontImage;
        int i19 = this.mShowBrandWallpaperImage;
        int i26 = this.mHorizontalGravity;
        int i27 = this.mVerticalGravity;
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
        aVar.f153882a = str;
        aVar.f153883b = str2;
        aVar.f153884c = str3;
        aVar.f153885d = i16;
        aVar.f153886e = lValueOf;
        aVar.f153887f = numValueOf;
        aVar.f153888g = lValueOf2;
        aVar.f153889h = lValueOf3;
        aVar.f153890i = i17;
        aVar.f153891j = i18;
        aVar.f153892k = i19;
        aVar.f153893l = i26;
        aVar.f153894m = i27;
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
        t0.a(aVar);
        SnsMethodCalculate.markEndTimeMs("doAdChannelReport", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final String getMAdData() {
        SnsMethodCalculate.markStartTimeMs("getMAdData", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        String str = this.mAdData;
        SnsMethodCalculate.markEndTimeMs("getMAdData", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return str;
    }

    public final String getMAdExtInfo() {
        SnsMethodCalculate.markStartTimeMs("getMAdExtInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        String str = this.mAdExtInfo;
        SnsMethodCalculate.markEndTimeMs("getMAdExtInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return str;
    }

    public final ImageView getMBackgroundMaskView() {
        SnsMethodCalculate.markStartTimeMs("getMBackgroundMaskView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        ImageView imageView = this.mBackgroundMaskView;
        SnsMethodCalculate.markEndTimeMs("getMBackgroundMaskView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return imageView;
    }

    public final int getMDisplayType() {
        SnsMethodCalculate.markStartTimeMs("getMDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mDisplayType;
        SnsMethodCalculate.markEndTimeMs("getMDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final v61 getMFinderJoinLiveResp() {
        SnsMethodCalculate.markStartTimeMs("getMFinderJoinLiveResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        v61 v61Var = this.mFinderJoinLiveResp;
        SnsMethodCalculate.markEndTimeMs("getMFinderJoinLiveResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return v61Var;
    }

    public final FinderObject getMFinderObject() {
        SnsMethodCalculate.markStartTimeMs("getMFinderObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        FinderObject finderObject = this.mFinderObject;
        SnsMethodCalculate.markEndTimeMs("getMFinderObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return finderObject;
    }

    public final String getMFinderUsername() {
        SnsMethodCalculate.markStartTimeMs("getMFinderUsername", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        String str = this.mFinderUsername;
        SnsMethodCalculate.markEndTimeMs("getMFinderUsername", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return str;
    }

    public final a21 getMGetLiveInfoResp() {
        SnsMethodCalculate.markStartTimeMs("getMGetLiveInfoResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        a21 a21Var = this.mGetLiveInfoResp;
        SnsMethodCalculate.markEndTimeMs("getMGetLiveInfoResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return a21Var;
    }

    public final int getMHorizontalGravity() {
        SnsMethodCalculate.markStartTimeMs("getMHorizontalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mHorizontalGravity;
        SnsMethodCalculate.markEndTimeMs("getMHorizontalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final boolean getMIsEnterAdRoom() {
        SnsMethodCalculate.markStartTimeMs("getMIsEnterAdRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        boolean z16 = this.mIsEnterAdRoom;
        SnsMethodCalculate.markEndTimeMs("getMIsEnterAdRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return z16;
    }

    public final boolean getMIsPlayCompleted() {
        SnsMethodCalculate.markStartTimeMs("getMIsPlayCompleted", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        boolean z16 = this.mIsPlayCompleted;
        SnsMethodCalculate.markEndTimeMs("getMIsPlayCompleted", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return z16;
    }

    public final ProgressBar getMLoading() {
        SnsMethodCalculate.markStartTimeMs("getMLoading", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        ProgressBar progressBar = this.mLoading;
        SnsMethodCalculate.markEndTimeMs("getMLoading", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return progressBar;
    }

    public final boolean getMNeedExitAdRoomReq() {
        SnsMethodCalculate.markStartTimeMs("getMNeedExitAdRoomReq", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        boolean z16 = this.mNeedExitAdRoomReq;
        SnsMethodCalculate.markEndTimeMs("getMNeedExitAdRoomReq", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return z16;
    }

    public final y00.i0 getMPlayer() {
        SnsMethodCalculate.markStartTimeMs("getMPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        y00.i0 i0Var = this.mPlayer;
        SnsMethodCalculate.markEndTimeMs("getMPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i0Var;
    }

    public final FrameLayout getMPlayerContainer() {
        SnsMethodCalculate.markStartTimeMs("getMPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        FrameLayout frameLayout = this.mPlayerContainer;
        SnsMethodCalculate.markEndTimeMs("getMPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return frameLayout;
    }

    public final FrameLayout getMPlayerContainerBackground() {
        SnsMethodCalculate.markStartTimeMs("getMPlayerContainerBackground", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        FrameLayout frameLayout = this.mPlayerContainerBackground;
        SnsMethodCalculate.markEndTimeMs("getMPlayerContainerBackground", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return frameLayout;
    }

    public final int getMPlayerStatus() {
        SnsMethodCalculate.markStartTimeMs("getMPlayerStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mPlayerStatus;
        SnsMethodCalculate.markEndTimeMs("getMPlayerStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final int getMScene() {
        SnsMethodCalculate.markStartTimeMs("getMScene", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mScene;
        SnsMethodCalculate.markEndTimeMs("getMScene", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final int getMShowBrandWallpaperImage() {
        SnsMethodCalculate.markStartTimeMs("getMShowBrandWallpaperImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mShowBrandWallpaperImage;
        SnsMethodCalculate.markEndTimeMs("getMShowBrandWallpaperImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final int getMShowFrontImage() {
        SnsMethodCalculate.markStartTimeMs("getMShowFrontImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mShowFrontImage;
        SnsMethodCalculate.markEndTimeMs("getMShowFrontImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final String getMSnsId() {
        SnsMethodCalculate.markStartTimeMs("getMSnsId", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        String str = this.mSnsId;
        SnsMethodCalculate.markEndTimeMs("getMSnsId", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return str;
    }

    public final SnsInfo getMSnsInfo() {
        SnsMethodCalculate.markStartTimeMs("getMSnsInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        SnsInfo snsInfo = this.mSnsInfo;
        SnsMethodCalculate.markEndTimeMs("getMSnsInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return snsInfo;
    }

    public final int getMSource() {
        SnsMethodCalculate.markStartTimeMs("getMSource", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mSource;
        SnsMethodCalculate.markEndTimeMs("getMSource", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final ImageView getMStatusIcon() {
        SnsMethodCalculate.markStartTimeMs("getMStatusIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        ImageView imageView = this.mStatusIcon;
        SnsMethodCalculate.markEndTimeMs("getMStatusIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return imageView;
    }

    public final ImageView getMThumbView() {
        SnsMethodCalculate.markStartTimeMs("getMThumbView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        ImageView imageView = this.mThumbView;
        SnsMethodCalculate.markEndTimeMs("getMThumbView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return imageView;
    }

    public final String getMUxInfo() {
        SnsMethodCalculate.markStartTimeMs("getMUxInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        String str = this.mUxInfo;
        SnsMethodCalculate.markEndTimeMs("getMUxInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return str;
    }

    public final int getMVerticalGravity() {
        SnsMethodCalculate.markStartTimeMs("getMVerticalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        int i16 = this.mVerticalGravity;
        SnsMethodCalculate.markEndTimeMs("getMVerticalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return i16;
    }

    public final q3 getMmHandler() {
        SnsMethodCalculate.markStartTimeMs("getMmHandler", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        q3 q3Var = this.mmHandler;
        SnsMethodCalculate.markEndTimeMs("getMmHandler", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return q3Var;
    }

    public final x0 getScope() {
        SnsMethodCalculate.markStartTimeMs("getScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        x0 x0Var = this.scope;
        SnsMethodCalculate.markEndTimeMs("getScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return x0Var;
    }

    public final long getStartEnterAdLiveRoomTime() {
        SnsMethodCalculate.markStartTimeMs("getStartEnterAdLiveRoomTime", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        long j16 = this.startEnterAdLiveRoomTime;
        SnsMethodCalculate.markEndTimeMs("getStartEnterAdLiveRoomTime", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return j16;
    }

    public final void h() {
        xy3 xy3Var;
        xy3 xy3Var2;
        xy3 xy3Var3;
        SnsMethodCalculate.markStartTimeMs("doEnterAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        if (this.startEnterAdLiveRoomTime == 0) {
            this.startEnterAdLiveRoomTime = System.currentTimeMillis();
        }
        StringBuilder sb6 = new StringBuilder("doEnterAdLiveRoom, enable is ");
        a21 a21Var = this.mGetLiveInfoResp;
        int integer = 0;
        sb6.append((a21Var == null || (xy3Var3 = (xy3) a21Var.getCustom(17)) == null) ? null : Boolean.valueOf(xy3Var3.getBoolean(0)));
        sb6.append(", mIsEnterAdRoom is ");
        sb6.append(this.mIsEnterAdRoom);
        sb6.append(", startEnterAdLiveRoomTime is ");
        sb6.append(this.startEnterAdLiveRoomTime);
        m2.j("MicroMsg.AdLivingStreamContainer", sb6.toString(), null);
        a21 a21Var2 = this.mGetLiveInfoResp;
        if ((a21Var2 == null || (xy3Var2 = (xy3) a21Var2.getCustom(17)) == null || !xy3Var2.getBoolean(0)) ? false : true) {
            if (this.mIsEnterAdRoom) {
                SnsMethodCalculate.markEndTimeMs("doEnterAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                return;
            }
            a21 a21Var3 = this.mGetLiveInfoResp;
            if (a21Var3 != null && (xy3Var = (xy3) a21Var3.getCustom(17)) != null) {
                integer = xy3Var.getInteger(1);
            }
            int i16 = integer * 1000;
            StringBuilder sb7 = new StringBuilder("doEnterAdLiveRoom, timeInterval is ");
            sb7.append(i16);
            sb7.append(", enterAdLiveRoomTimeInterval is ");
            sb7.append(this.F);
            sb7.append(", remainTime is ");
            long j16 = i16;
            sb7.append(j16 - this.F);
            m2.j("MicroMsg.AdLivingStreamContainer", sb7.toString(), null);
            long j17 = this.F;
            if (j17 >= j16) {
                i();
                SnsMethodCalculate.markEndTimeMs("doEnterAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                return;
            } else {
                long j18 = j16 - j17;
                q3 q3Var = this.mmHandler;
                q3Var.removeCallbacksAndMessages(null);
                q3Var.postDelayed(new g(this), j18);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doEnterAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x006f A[Catch: all -> 0x0179, TryCatch #0 {all -> 0x0179, blocks: (B:63:0x0010, B:65:0x0014, B:67:0x0020, B:69:0x0026, B:71:0x002c, B:73:0x0032, B:76:0x003a, B:78:0x0040, B:80:0x004d, B:83:0x0055, B:85:0x005b, B:90:0x006b, B:92:0x006f, B:97:0x007b, B:99:0x007f, B:101:0x0087, B:103:0x008b, B:112:0x00ca, B:113:0x0175), top: B:119:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer.i():void");
    }

    public final Boolean j() {
        uq3.d0 d0VarA;
        Long lA;
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        uq3.f0 adFinderLiveStreamInfo = getAdFinderLiveStreamInfo();
        if (adFinderLiveStreamInfo == null || (d0VarA = adFinderLiveStreamInfo.a()) == null || (lA = d0VarA.a()) == null) {
            Boolean bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return bool;
        }
        long jLongValue = lA.longValue();
        y00.i0 i0Var = this.mPlayer;
        Boolean boolValueOf = i0Var != null ? Boolean.valueOf(((fg2.i0) i0Var).C("MicroMsg.AdLivingStreamContainer", jLongValue)) : null;
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        return boolValueOf;
    }

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("pausePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            m2.j("MicroMsg.AdLivingStreamContainer", "pausePlayerStream, mIsPlayCompleted is " + this.mIsPlayCompleted, null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "pausePlayerStream, exp is" + th6, null);
        }
        if (this.mIsPlayCompleted) {
            SnsMethodCalculate.markEndTimeMs("pausePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        this.mmHandler.removeCallbacksAndMessages(null);
        this.D = true;
        ImageView imageView = this.mStatusIcon;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ProgressBar progressBar = this.mLoading;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        f();
        y00.i0 i0Var = this.mPlayer;
        if (i0Var != null) {
            ((fg2.i0) i0Var).E();
        }
        SnsMethodCalculate.markEndTimeMs("pausePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void l() {
        SnsMethodCalculate.markStartTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            if (getContext() instanceof androidx.lifecycle.y) {
                Object context = getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                ((androidx.lifecycle.y) context).getLifecycle().c(this);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "removeObserver, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.M;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        FrameLayout frameLayout = this.mPlayerContainer;
        if (frameLayout != null) {
            frameLayout.setOutlineProvider(null);
        }
        FrameLayout frameLayout2 = this.mPlayerContainer;
        if (frameLayout2 != null) {
            frameLayout2.setClipToOutline(false);
        }
        FrameLayout frameLayout3 = this.mPlayerContainer;
        if (frameLayout3 != null) {
            frameLayout3.setTranslationX(0.0f);
        }
        FrameLayout frameLayout4 = this.mPlayerContainer;
        if (frameLayout4 != null) {
            frameLayout4.setTranslationY(0.0f);
        }
        try {
            this.mPlayerStatus = 0;
            this.mFinderObject = null;
            this.K = false;
            this.mSnsInfo = null;
            this.mmHandler.removeCallbacksAndMessages(null);
            h2 h2Var = this.G;
            Boolean bool = Boolean.FALSE;
            ((p2) h2Var).e(bool);
            ((p2) this.H).e(bool);
            setEventListenerEnabled(false);
            q();
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "reset, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void n(q84 q84Var, Integer num, Integer num2) {
        SnsMethodCalculate.markStartTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        if (this.mBackgroundMaskView == null) {
            SnsMethodCalculate.markEndTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        float f16 = layoutParams.width;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 == null) {
            SnsMethodCalculate.markEndTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        float f17 = layoutParams2.height;
        if (!(f16 == 0.0f)) {
            if (!(f17 == 0.0f)) {
                SnsMethodCalculate.markStartTimeMs("cancelScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                x0 x0Var = this.scope;
                if (x0Var != null) {
                    y0.c(x0Var, null);
                }
                this.scope = null;
                SnsMethodCalculate.markEndTimeMs("cancelScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                o0 o0Var = p1.f293214a;
                this.scope = y0.a(kotlinx.coroutines.internal.b0.f293133a.plus(this.S));
                m2.j("MicroMsg.AdLivingStreamContainer", "scope launch", null);
                x0 x0Var2 = this.scope;
                if (x0Var2 != null) {
                    kotlinx.coroutines.l.d(x0Var2, null, null, new q(this, q84Var, iIntValue, iIntValue2, null), 3, null);
                }
                SnsMethodCalculate.markEndTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setBackgroundViews", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void o() {
        int i16;
        uq3.e0 e0VarB;
        uq3.e0 e0VarB2;
        uq3.e0 e0VarB3;
        String strA;
        uq3.e0 e0VarB4;
        String strB;
        uq3.d0 d0VarA;
        ADXml adXml;
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("setReportParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        String strV = pw3.x0.V(this.mSnsInfo);
        kotlin.jvm.internal.o.f(strV, "getSnsStringId(...)");
        this.mSnsId = strV;
        SnsInfo snsInfo = this.mSnsInfo;
        String str = null;
        String str2 = (snsInfo == null || (adInfo = snsInfo.getAdInfo(this.mSource)) == null) ? null : adInfo.uxInfo;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        this.mUxInfo = str2;
        SnsInfo snsInfo2 = this.mSnsInfo;
        if (snsInfo2 != null && (adXml = snsInfo2.getAdXml()) != null) {
            str = adXml.adExtInfo;
        }
        if (str == null) {
            str = "";
        }
        this.mAdExtInfo = str;
        this.mScene = this.mSource == 0 ? 1 : 2;
        uq3.f0 adFinderLiveStreamInfo = getAdFinderLiveStreamInfo();
        if (adFinderLiveStreamInfo != null && (d0VarA = adFinderLiveStreamInfo.a()) != null) {
            SnsMethodCalculate.markStartTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
            String str4 = d0VarA.f374881d;
            SnsMethodCalculate.markEndTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
            if (str4 != null) {
                str3 = str4;
            }
        }
        this.mFinderUsername = str3;
        this.mDisplayType = getAdLivingDisplayType();
        uq3.f0 adFinderLiveStreamInfo2 = getAdFinderLiveStreamInfo();
        int i17 = 0;
        this.mShowFrontImage = (adFinderLiveStreamInfo2 == null || (e0VarB4 = adFinderLiveStreamInfo2.b()) == null || (strB = e0VarB4.b()) == null || !(n0.K(strB) ^ true)) ? 0 : 1;
        uq3.f0 adFinderLiveStreamInfo3 = getAdFinderLiveStreamInfo();
        this.mShowBrandWallpaperImage = (adFinderLiveStreamInfo3 == null || (e0VarB3 = adFinderLiveStreamInfo3.b()) == null || (strA = e0VarB3.a()) == null || !(n0.K(strA) ^ true)) ? 0 : 1;
        uq3.f0 adFinderLiveStreamInfo4 = getAdFinderLiveStreamInfo();
        if (adFinderLiveStreamInfo4 == null || (e0VarB2 = adFinderLiveStreamInfo4.b()) == null) {
            i16 = 0;
        } else {
            SnsMethodCalculate.markStartTimeMs("getHorizontalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
            SnsMethodCalculate.markEndTimeMs("getHorizontalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
            i16 = e0VarB2.f374885a;
        }
        this.mHorizontalGravity = i16;
        uq3.f0 adFinderLiveStreamInfo5 = getAdFinderLiveStreamInfo();
        if (adFinderLiveStreamInfo5 != null && (e0VarB = adFinderLiveStreamInfo5.b()) != null) {
            SnsMethodCalculate.markStartTimeMs("getVerticalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
            SnsMethodCalculate.markEndTimeMs("getVerticalGravity", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
            i17 = e0VarB.f374886b;
        }
        this.mVerticalGravity = i17;
        SnsMethodCalculate.markEndTimeMs("setReportParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        super.onDetachedFromWindow();
        m2.j("MicroMsg.AdLivingStreamContainer", "onDetachedFromWindow", null);
        try {
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "onDetachedFromWindow, exp is" + th6, null);
        }
        if (this.mSource == 0) {
            m();
            SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        k();
        FrameLayout frameLayout = this.mPlayerContainerBackground;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        h2 h2Var = this.G;
        Boolean bool = Boolean.FALSE;
        ((p2) h2Var).e(bool);
        ((p2) this.H).e(bool);
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        super.onFinishInflate();
        try {
            this.mPlayerContainer = (FrameLayout) findViewById(R.id.icp);
            this.mPlayerContainerBackground = (FrameLayout) findViewById(R.id.cga);
            this.M = (ImageView) findViewById(R.id.gfg);
            this.L = (ImageView) findViewById(R.id.pft);
            this.mBackgroundMaskView = (ImageView) findViewById(R.id.aan);
            this.mThumbView = (ImageView) findViewById(R.id.o78);
            ImageView imageView = (ImageView) findViewById(R.id.nhu);
            this.mStatusIcon = imageView;
            if (imageView != null) {
                imageView.setImageDrawable(is4.a.i(getContext(), R.raw.shortvideo_play_btn));
            }
            this.mLoading = (ProgressBar) findViewById(R.id.ozc);
            ImageView imageView2 = this.mStatusIcon;
            if (imageView2 != null) {
                imageView2.setContentDescription(getContext().getString(R.string.hjf));
            }
            if (getContext() instanceof androidx.lifecycle.y) {
                Object context = getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                ((androidx.lifecycle.y) context).getLifecycle().a(this);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "onFinishInflate, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        super.onStartTemporaryDetach();
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    @l0(androidx.lifecycle.m.ON_DESTROY)
    public final void onUIDestroy() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            v.f153980e.b().c(-1);
            m();
            l();
            m2.j("MicroMsg.AdLivingStreamContainer", "on Activity Destroy", null);
        } catch (IllegalStateException e16) {
            m2.e("MicroMsg.AdLivingStreamContainer", "on Activity Destroy, exp is" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    @l0(androidx.lifecycle.m.ON_PAUSE)
    public final void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            k();
            m2.j("MicroMsg.AdLivingStreamContainer", "onUIPause", null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "onUIPause, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void p() {
        FinderObject finderObject;
        y00.i0 i0Var;
        ProgressBar progressBar;
        jp1 liveInfo;
        jp1 liveInfo2;
        SnsMethodCalculate.markStartTimeMs("startPlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            finderObject = this.mFinderObject;
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "startPlayerStream, exp is" + th6, null);
        }
        if (finderObject == null) {
            m2.s("MicroMsg.AdLivingStreamContainer", "startPlayerStream but mFinderObject is null", null);
            SnsMethodCalculate.markEndTimeMs("startPlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        if (!((finderObject == null || (liveInfo2 = finderObject.getLiveInfo()) == null || liveInfo2.getInteger(2) != 1) ? false : true)) {
            this.mIsPlayCompleted = true;
            StringBuilder sb6 = new StringBuilder("startPlayerStream but mFinderObject liveStatus is ");
            FinderObject finderObject2 = this.mFinderObject;
            sb6.append((finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo.getInteger(2)));
            sb6.append(", not open");
            m2.s("MicroMsg.AdLivingStreamContainer", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("startPlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            return;
        }
        if (this.mPlayer == null) {
            y00.l0 l0Var = (y00.l0) bv4.n0.c(y00.l0.class);
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            y00.i0 i0VarDa = ((v00.q) l0Var).da((AppCompatActivity) context);
            this.mPlayer = i0VarDa;
            ((fg2.i0) i0VarDa).f(y00.a.f428570e, 13);
        }
        ImageView imageView = this.mStatusIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (!this.K && (progressBar = this.mLoading) != null) {
            progressBar.setVisibility(0);
        }
        h();
        this.mPlayerStatus = 1;
        this.D = false;
        if (!this.N) {
            this.N = true;
            y00.i0 i0Var2 = this.mPlayer;
            if (i0Var2 != null) {
                ((fg2.i0) i0Var2).e(null);
            }
        }
        FrameLayout frameLayout = this.mPlayerContainer;
        if (frameLayout != null && (i0Var = this.mPlayer) != null) {
            FinderObject finderObject3 = this.mFinderObject;
            kotlin.jvm.internal.o.d(finderObject3);
            y00.i0.b(i0Var, finderObject3, frameLayout, this.P, this.Q, this.R, false, 32, null);
        }
        SnsMethodCalculate.markEndTimeMs("startPlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void q() {
        SnsMethodCalculate.markStartTimeMs("stopPlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            SnsMethodCalculate.markStartTimeMs("cancelScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            x0 x0Var = this.scope;
            if (x0Var != null) {
                y0.c(x0Var, null);
            }
            this.scope = null;
            SnsMethodCalculate.markEndTimeMs("cancelScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            if (!v.f153980e.c() || this.N) {
                SnsMethodCalculate.markStartTimeMs("stopPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                FrameLayout frameLayout = this.mPlayerContainerBackground;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                ImageView imageView = this.mStatusIcon;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ProgressBar progressBar = this.mLoading;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                y00.i0 i0Var = this.mPlayer;
                if (i0Var != null) {
                    y00.i0.c(i0Var, null, 1, null);
                }
                SnsMethodCalculate.markEndTimeMs("stopPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                y00.i0 i0Var2 = this.mPlayer;
                if (i0Var2 != null) {
                    ((fg2.i0) i0Var2).o();
                }
                this.N = false;
                m2.j("MicroMsg.AdLivingStreamContainer", "stopPlayerStream", null);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "stopPlayerStream, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("stopPlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setEventListenerEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        try {
            m2.j("MicroMsg.AdLivingStreamContainer", "setEventListenerEnabled: " + z16, null);
            IListener iListener = this.f153855r1;
            if (z16) {
                if (getContext() instanceof MMActivity) {
                    Context context = getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    MMActivity mMActivity = (MMActivity) context;
                    if (mMActivity.isFinishing() || mMActivity.isDestroyed()) {
                        m2.s("MicroMsg.AdLivingStreamContainer", "setEventListenerEnabled, but activity isFinishing or isDestroyed", null);
                        SnsMethodCalculate.markEndTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
                        return;
                    }
                }
                iListener.alive();
            } else {
                iListener.dead();
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "setEventListenerEnabled, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMAdData(String str) {
        SnsMethodCalculate.markStartTimeMs("setMAdData", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mAdData = str;
        SnsMethodCalculate.markEndTimeMs("setMAdData", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMAdExtInfo(String str) {
        SnsMethodCalculate.markStartTimeMs("setMAdExtInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mAdExtInfo = str;
        SnsMethodCalculate.markEndTimeMs("setMAdExtInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMBackgroundMaskView(ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("setMBackgroundMaskView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mBackgroundMaskView = imageView;
        SnsMethodCalculate.markEndTimeMs("setMBackgroundMaskView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMDisplayType(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mDisplayType = i16;
        SnsMethodCalculate.markEndTimeMs("setMDisplayType", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMFinderJoinLiveResp(v61 v61Var) {
        SnsMethodCalculate.markStartTimeMs("setMFinderJoinLiveResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mFinderJoinLiveResp = v61Var;
        SnsMethodCalculate.markEndTimeMs("setMFinderJoinLiveResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMFinderObject(FinderObject finderObject) {
        SnsMethodCalculate.markStartTimeMs("setMFinderObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mFinderObject = finderObject;
        SnsMethodCalculate.markEndTimeMs("setMFinderObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMFinderUsername(String str) {
        SnsMethodCalculate.markStartTimeMs("setMFinderUsername", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mFinderUsername = str;
        SnsMethodCalculate.markEndTimeMs("setMFinderUsername", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMGetLiveInfoResp(a21 a21Var) {
        SnsMethodCalculate.markStartTimeMs("setMGetLiveInfoResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mGetLiveInfoResp = a21Var;
        SnsMethodCalculate.markEndTimeMs("setMGetLiveInfoResp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMHorizontalGravity(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMHorizontalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mHorizontalGravity = i16;
        SnsMethodCalculate.markEndTimeMs("setMHorizontalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMIsEnterAdRoom(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMIsEnterAdRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mIsEnterAdRoom = z16;
        SnsMethodCalculate.markEndTimeMs("setMIsEnterAdRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMIsPlayCompleted(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMIsPlayCompleted", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mIsPlayCompleted = z16;
        SnsMethodCalculate.markEndTimeMs("setMIsPlayCompleted", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMLoading(ProgressBar progressBar) {
        SnsMethodCalculate.markStartTimeMs("setMLoading", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mLoading = progressBar;
        SnsMethodCalculate.markEndTimeMs("setMLoading", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMNeedExitAdRoomReq(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMNeedExitAdRoomReq", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mNeedExitAdRoomReq = z16;
        SnsMethodCalculate.markEndTimeMs("setMNeedExitAdRoomReq", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMPlayer(y00.i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("setMPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mPlayer = i0Var;
        SnsMethodCalculate.markEndTimeMs("setMPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMPlayerContainer(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("setMPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mPlayerContainer = frameLayout;
        SnsMethodCalculate.markEndTimeMs("setMPlayerContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMPlayerContainerBackground(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("setMPlayerContainerBackground", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mPlayerContainerBackground = frameLayout;
        SnsMethodCalculate.markEndTimeMs("setMPlayerContainerBackground", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMPlayerStatus(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMPlayerStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mPlayerStatus = i16;
        SnsMethodCalculate.markEndTimeMs("setMPlayerStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMScene(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMScene", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mScene = i16;
        SnsMethodCalculate.markEndTimeMs("setMScene", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMShowBrandWallpaperImage(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMShowBrandWallpaperImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mShowBrandWallpaperImage = i16;
        SnsMethodCalculate.markEndTimeMs("setMShowBrandWallpaperImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMShowFrontImage(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMShowFrontImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mShowFrontImage = i16;
        SnsMethodCalculate.markEndTimeMs("setMShowFrontImage", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMSnsId(String str) {
        SnsMethodCalculate.markStartTimeMs("setMSnsId", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mSnsId = str;
        SnsMethodCalculate.markEndTimeMs("setMSnsId", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMSnsInfo(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("setMSnsInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mSnsInfo = snsInfo;
        SnsMethodCalculate.markEndTimeMs("setMSnsInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMSource(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMSource", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mSource = i16;
        SnsMethodCalculate.markEndTimeMs("setMSource", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMStatusIcon(ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("setMStatusIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mStatusIcon = imageView;
        SnsMethodCalculate.markEndTimeMs("setMStatusIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMThumbView(ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("setMThumbView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mThumbView = imageView;
        SnsMethodCalculate.markEndTimeMs("setMThumbView", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMUxInfo(String str) {
        SnsMethodCalculate.markStartTimeMs("setMUxInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mUxInfo = str;
        SnsMethodCalculate.markEndTimeMs("setMUxInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setMVerticalGravity(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMVerticalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.mVerticalGravity = i16;
        SnsMethodCalculate.markEndTimeMs("setMVerticalGravity", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setScope(x0 x0Var) {
        SnsMethodCalculate.markStartTimeMs("setScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.scope = x0Var;
        SnsMethodCalculate.markEndTimeMs("setScope", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    public final void setStartEnterAdLiveRoomTime(long j16) {
        SnsMethodCalculate.markStartTimeMs("setStartEnterAdLiveRoomTime", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        this.startEnterAdLiveRoomTime = j16;
        SnsMethodCalculate.markEndTimeMs("setStartEnterAdLiveRoomTime", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdLivingStreamContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLivingStreamContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.mNeedExitAdRoomReq = true;
        this.mmHandler = new q3(Looper.getMainLooper());
        this.mAdData = "";
        this.D = true;
        zk5.u uVar = zk5.u.DROP_OLDEST;
        this.G = q2.a(1, 0, uVar);
        this.H = q2.a(1, 0, uVar);
        this.P = new h(this);
        this.Q = new i(this);
        this.R = new k(this);
        int i17 = q0.J0;
        this.S = new r(p0.f293213d, this);
        this.mSnsId = "";
        this.mUxInfo = "";
        this.mAdExtInfo = "";
        this.mFinderUsername = "";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f153855r1 = new IListener<SnsAdLivingStreamJumpEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$mSnsAdLivingStreamJumpEventListener$1
            {
                this.__eventId = -677890376;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$mSnsAdLivingStreamJumpEventListener$1");
                SnsAdLivingStreamJumpEvent event = (SnsAdLivingStreamJumpEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$mSnsAdLivingStreamJumpEventListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                String str = event.f52135g.f212446a;
                AdLivingStreamContainer adLivingStreamContainer = this.f153866d;
                String strV = pw3.x0.V(adLivingStreamContainer.getMSnsInfo());
                m2.j("MicroMsg.AdLivingStreamContainer", "snsId is " + str + ", mSnsId is " + strV, null);
                if (kotlin.jvm.internal.o.b(strV, str)) {
                    adLivingStreamContainer.k();
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$mSnsAdLivingStreamJumpEventListener$1");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$mSnsAdLivingStreamJumpEventListener$1");
                    z16 = false;
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$mSnsAdLivingStreamJumpEventListener$1");
                return z16;
            }
        };
    }
}
