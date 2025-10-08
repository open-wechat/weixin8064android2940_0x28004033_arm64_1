package com.tencent.mm.plugin.finder.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010_\u001a\u00020^\u0012\b\u0010a\u001a\u0004\u0018\u00010`\u00a2\u0006\u0004\bb\u0010cB#\b\u0016\u0012\u0006\u0010_\u001a\u00020^\u0012\b\u0010a\u001a\u0004\u0018\u00010`\u0012\u0006\u0010d\u001a\u00020\u0005\u00a2\u0006\u0004\bb\u0010eJ\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tR\u001a\u0010\u0010\u001a\u00020\t8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\t8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0018\u001a\u00020\u00018\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u00058\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u00058\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001b\u0010)\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u000fR\u001b\u0010.\u001a\u00020*8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010-R\u001b\u00101\u001a\u00020*8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b0\u0010-R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010=\u001a\u00020\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u0010\u001b\u001a\u0004\b;\u0010<R+\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\t0>j\b\u0012\u0004\u0012\u00020\t`?8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010\u001b\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\u001b\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u0010\u001b\u001a\u0004\bJ\u0010GR#\u0010O\u001a\n L*\u0004\u0018\u00010\t0\t8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u0010\u001b\u001a\u0004\bN\u0010\u000fR\u001b\u0010R\u001a\u00020\u00018DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010\u001b\u001a\u0004\bQ\u0010\u0017R\u001b\u0010U\u001a\u00020\u00018DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bS\u0010\u001b\u001a\u0004\bT\u0010\u0017R\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bW\u0010\u001b\u001a\u0004\bX\u0010YR\u001b\u0010]\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b[\u0010\u001b\u001a\u0004\b\\\u0010\"\u00a8\u0006f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/GestureDetector$OnGestureListener;", "", "getIsPlay", "", "playState", "Loh5/f0;", "setPlayState", "Landroid/view/View;", "getBulletBtnLayout", "getSubtitleBtnLayout", "d", "Landroid/view/View;", "getBgView", "()Landroid/view/View;", "bgView", "e", "getFgView", "fgView", "f", "Landroid/widget/FrameLayout;", "getIconLayout", "()Landroid/widget/FrameLayout;", "iconLayout", "Lcom/tencent/mm/plugin/finder/view/HorizontalVideoSeekBarLayout;", "g", "Loh5/g;", "getLongVideoSeekBarLayout", "()Lcom/tencent/mm/plugin/finder/view/HorizontalVideoSeekBarLayout;", "longVideoSeekBarLayout", "h", "I", "getRealScreenHeight", "()I", "realScreenHeight", "i", "getRealScreenWidth", "realScreenWidth", "m", "getSeekTimeLayout", "seekTimeLayout", "Landroid/widget/TextView;", "n", "getCurrentTimeTv", "()Landroid/widget/TextView;", "currentTimeTv", "o", "getTotalTimeTv", "totalTimeTv", "Lxm2/n9;", "p", "Lxm2/n9;", "getFullSeekBar", "()Lxm2/n9;", "setFullSeekBar", "(Lxm2/n9;)V", "fullSeekBar", "s", "getEnableLongPressSpeedPlay", "()Z", "enableLongPressSpeedPlay", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "x", "getHiddenViewList", "()Ljava/util/ArrayList;", "hiddenViewList", "Lkotlinx/coroutines/x0;", "y", "getSeekBarCoroutineScope", "()Lkotlinx/coroutines/x0;", "seekBarCoroutineScope", "z", "getIconLayoutCoroutineScope", "iconLayoutCoroutineScope", "kotlin.jvm.PlatformType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getPlayIconLayout", "playIconLayout", "B", "getTopMask", "topMask", "C", "getBottomMask", "bottomMask", "Llo2/g;", "D", "getFastSeekHelper", "()Llo2/g;", "fastSeekHelper", "H", "getTouchSlop", "touchSlop", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class HorizontalVideoPreviewLayout extends FrameLayout implements GestureDetector.OnGestureListener {
    public static final /* synthetic */ int M = 0;

    /* renamed from: A */
    public final oh5.g playIconLayout;

    /* renamed from: B, reason: from kotlin metadata */
    public final oh5.g topMask;

    /* renamed from: C, reason: from kotlin metadata */
    public final oh5.g bottomMask;

    /* renamed from: D, reason: from kotlin metadata */
    public final oh5.g fastSeekHelper;
    public int E;
    public int F;
    public boolean G;

    /* renamed from: H, reason: from kotlin metadata */
    public final oh5.g touchSlop;
    public long I;

    /* renamed from: J */
    public long f123684J;
    public kotlinx.coroutines.q2 K;
    public SeekBar L;

    /* renamed from: d, reason: from kotlin metadata */
    public final View bgView;

    /* renamed from: e, reason: from kotlin metadata */
    public final View fgView;

    /* renamed from: f, reason: from kotlin metadata */
    public final FrameLayout iconLayout;

    /* renamed from: g, reason: from kotlin metadata */
    public final oh5.g longVideoSeekBarLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public final int realScreenHeight;

    /* renamed from: i, reason: from kotlin metadata */
    public final int realScreenWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public final oh5.g seekTimeLayout;

    /* renamed from: n, reason: from kotlin metadata */
    public final oh5.g currentTimeTv;

    /* renamed from: o, reason: from kotlin metadata */
    public final oh5.g totalTimeTv;

    /* renamed from: p, reason: from kotlin metadata */
    public xm2.n9 fullSeekBar;

    /* renamed from: q */
    public final GestureDetector f123695q;

    /* renamed from: r */
    public boolean f123696r;

    /* renamed from: s, reason: from kotlin metadata */
    public final oh5.g enableLongPressSpeedPlay;

    /* renamed from: t */
    public FinderThumbPlayerProxy f123698t;

    /* renamed from: u */
    public FinderVideoLayout f123699u;

    /* renamed from: v */
    public final HorizontalVideoPreviewLayout$screenBroadcastReceiver$1 f123700v;

    /* renamed from: w */
    public int f123701w;

    /* renamed from: x, reason: from kotlin metadata */
    public final oh5.g hiddenViewList;

    /* renamed from: y, reason: from kotlin metadata */
    public final oh5.g seekBarCoroutineScope;

    /* renamed from: z, reason: from kotlin metadata */
    public final oh5.g iconLayoutCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout$screenBroadcastReceiver$1] */
    public HorizontalVideoPreviewLayout(Context context) {
        WeImageView weImageView;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View view = new View(getContext());
        view.setBackgroundColor(-16777216);
        this.bgView = view;
        View view2 = new View(getContext());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setBackgroundColor(view2.getResources().getColor(R.color.tx));
        this.fgView = view2;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.iconLayout = frameLayout;
        this.longVideoSeekBarLayout = oh5.h.a(new rn(this));
        this.seekTimeLayout = oh5.h.a(new un(this));
        this.currentTimeTv = oh5.h.a(new ln(this));
        this.totalTimeTv = oh5.h.a(new xn(this));
        this.enableLongPressSpeedPlay = oh5.h.a(mn.f124652d);
        this.f123700v = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout$screenBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (kotlin.jvm.internal.o.b("android.intent.action.SCREEN_OFF", intent != null ? intent.getAction() : null)) {
                    HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f123705a;
                    kotlinx.coroutines.u2.e(horizontalVideoPreviewLayout.getIconLayoutCoroutineScope().getF7257e(), null, 1, null);
                    horizontalVideoPreviewLayout.q();
                    horizontalVideoPreviewLayout.r();
                }
            }
        };
        this.f123701w = -1;
        this.hiddenViewList = oh5.h.a(on.f124773d);
        this.seekBarCoroutineScope = oh5.h.a(tn.f125095d);
        this.iconLayoutCoroutineScope = oh5.h.a(pn.f124811d);
        this.playIconLayout = oh5.h.a(new sn(this));
        this.topMask = oh5.h.a(new wn(this));
        this.bottomMask = oh5.h.a(new kn(this));
        this.fastSeekHelper = oh5.h.a(new nn(this));
        setId(R.id.eh_);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
        int dimension = (int) getResources().getDimension(R.dimen.cz);
        int dimension2 = (int) getResources().getDimension(R.dimen.db);
        View playIconLayout = getPlayIconLayout();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(playIconLayout, layoutParams);
        getFastSeekHelper().c((WeImageView) getPlayIconLayout().findViewById(R.id.g99), (WeImageView) getPlayIconLayout().findViewById(R.id.ttp), (WeImageView) getPlayIconLayout().findViewById(R.id.ttq), new xm(this), ym.f125391d);
        ((WeImageView) getPlayIconLayout().findViewById(R.id.g99)).setOnClickListener(new zm(this));
        FrameLayout topMask = getTopMask();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 48;
        addView(topMask, layoutParams2);
        frameLayout.post(new an(this));
        FrameLayout bottomMask = getBottomMask();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 80;
        addView(bottomMask, layoutParams3);
        float f16 = dimension2 / 2.0f;
        frameLayout.setPivotX(f16);
        frameLayout.setPivotY(f16);
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.T().p()).intValue() == 0) {
            weImageView = new WeImageView(getContext());
            int dimension3 = (int) weImageView.getContext().getResources().getDimension(R.dimen.dv);
            weImageView.setImageResource(R.raw.arrow_left_regular);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
            weImageView.setPadding(dimension3, dimension3, dimension3, dimension3);
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.ntj));
        } else {
            weImageView = new WeImageView(getContext());
            int dimension4 = (int) weImageView.getContext().getResources().getDimension(R.dimen.dv);
            weImageView.setImageResource(R.raw.icons_outlined_channels_turn);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
            weImageView.setPadding(dimension4, dimension4, dimension4, dimension4);
            weImageView.setScaleX(-1.0f);
            weImageView.setRotation(90.0f);
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.egx));
        }
        frameLayout.addView(weImageView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(dimension2, dimension2);
        layoutParams4.setMarginEnd(dimension);
        layoutParams4.bottomMargin = dimension;
        layoutParams4.gravity = 8388661;
        addView(frameLayout, layoutParams4);
        this.f123695q = new GestureDetector(getContext(), this);
        setClickable(true);
        Point pointB = com.tencent.mm.ui.nk.b(getContext());
        int iMax = Math.max(pointB.x, pointB.y);
        this.realScreenHeight = iMax;
        this.realScreenWidth = Math.min(pointB.x, pointB.y);
        getLongVideoSeekBarLayout().setVisibility(4);
        if (((Number) a20Var.T().p()).intValue() == 2) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
        }
        HorizontalVideoSeekBarLayout longVideoSeekBarLayout = getLongVideoSeekBarLayout();
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iMax, -2);
        layoutParams5.gravity = 8388611;
        addView(longVideoSeekBarLayout, layoutParams5);
        View seekTimeLayout = getSeekTimeLayout();
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 17;
        addView(seekTimeLayout, layoutParams6);
        View seekTimeLayout2 = getSeekTimeLayout();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(seekTimeLayout2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        seekTimeLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(seekTimeLayout2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams7 = getLongVideoSeekBarLayout().getBulletBtnLayout().getLayoutParams();
        LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            float f17 = 24;
            layoutParams8.width = is4.a.a(getContext(), is4.a.m(getContext()) * f17);
            layoutParams8.height = is4.a.a(getContext(), f17 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getBulletBtnLayout().setLayoutParams(layoutParams8);
        }
        ViewGroup.LayoutParams layoutParams9 = getLongVideoSeekBarLayout().getSpeedCtrlBtn().getLayoutParams();
        LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
        if (layoutParams10 != null) {
            float f18 = 24;
            layoutParams10.width = is4.a.a(getContext(), is4.a.m(getContext()) * f18);
            layoutParams10.height = is4.a.a(getContext(), f18 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getSpeedCtrlBtn().setLayoutParams(layoutParams10);
        }
        ViewGroup.LayoutParams layoutParams11 = getLongVideoSeekBarLayout().getSubtitleBtnLayout().getLayoutParams();
        LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
        if (layoutParams12 != null) {
            float f19 = 24;
            layoutParams12.width = is4.a.a(getContext(), is4.a.m(getContext()) * f19);
            layoutParams12.height = is4.a.a(getContext(), f19 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getSubtitleBtnLayout().setLayoutParams(layoutParams12);
        }
        this.touchSlop = oh5.h.a(new yn(this));
    }

    public static final void d(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout, xm2.m7 m7Var, int i16, int i17, long j16, boolean z16) {
        horizontalVideoPreviewLayout.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("HorizontalVideoPreviewLayout", "reportSeek: currentPlaySec=" + i16 + ", seekTimeSec=" + i17 + ", videoDurationMs=" + j16 + ", isTouchSeek=" + z16 + ", feedId=" + ah0.v.t(m7Var.f425061a.getExpectId()), null);
        if (i16 == i17) {
            return;
        }
        Context context = horizontalVideoPreviewLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[13];
        lVarArr[0] = new oh5.l("view_id", "finder_feed_progress_bar");
        lVarArr[1] = new oh5.l("behaviour_session_id", al2VarJ3 != null ? al2VarJ3.getString(0) : null);
        lVarArr[2] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[3] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        FeedData feedData = m7Var.f425061a;
        lVarArr[5] = new oh5.l("feed_id", ah0.v.t(feedData.getExpectId()));
        lVarArr[6] = new oh5.l("is_pcr90", Integer.valueOf(((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).B3(feedData.getExpectId()) > 0 ? 1 : 0));
        lVarArr[7] = new oh5.l("is_pause", Integer.valueOf(m7Var.f425071k ? 1 : 0));
        lVarArr[8] = new oh5.l("time_point_before_dpb", Integer.valueOf(i16));
        lVarArr[9] = new oh5.l("time_point_after_dpb", Integer.valueOf(i17));
        lVarArr[10] = new oh5.l("video_duration_time", Long.valueOf(j16));
        lVarArr[11] = new oh5.l("screen_type", 1);
        lVarArr[12] = new oh5.l("is_finger_drag", Integer.valueOf(z16 ? 1 : 0));
        ((kq1.a) vVar).lc("drag_feed_progress_bar", ph5.c1.j(lVarArr), 25496);
    }

    private final boolean getEnableLongPressSpeedPlay() {
        return ((Boolean) this.enableLongPressSpeedPlay.getValue()).booleanValue();
    }

    public final lo2.g getFastSeekHelper() {
        return (lo2.g) this.fastSeekHelper.getValue();
    }

    private final ArrayList<View> getHiddenViewList() {
        return (ArrayList) this.hiddenViewList.getValue();
    }

    public final kotlinx.coroutines.x0 getIconLayoutCoroutineScope() {
        return (kotlinx.coroutines.x0) this.iconLayoutCoroutineScope.getValue();
    }

    private final kotlinx.coroutines.x0 getSeekBarCoroutineScope() {
        return (kotlinx.coroutines.x0) this.seekBarCoroutineScope.getValue();
    }

    public final int getTouchSlop() {
        return ((Number) this.touchSlop.getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.plugin.finder.video.FinderVideoLayout r20, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r21, c75.s0 r22, boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout.e(com.tencent.mm.plugin.finder.video.FinderVideoLayout, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, c75.s0, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.view.HorizontalVideoSeekBarLayout r0 = r4.getLongVideoSeekBarLayout()
            int r0 = r0.getVisibility()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L13
        L11:
            r2 = r1
            goto L26
        L13:
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r0 = r4.f123698t
            if (r0 == 0) goto L1c
            int r0 = r0.getVideoDuration()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r3 = 60
            if (r0 < r3) goto L22
            goto L26
        L22:
            boolean r0 = r4.f123696r
            if (r0 == 0) goto L11
        L26:
            if (r2 == 0) goto L31
            android.widget.SeekBar r0 = r4.L
            if (r0 != 0) goto L2d
            goto L3a
        L2d:
            r0.setVisibility(r1)
            goto L3a
        L31:
            android.widget.SeekBar r0 = r4.L
            if (r0 != 0) goto L36
            goto L3a
        L36:
            r1 = 4
            r0.setVisibility(r1)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout.f():void");
    }

    public final void g(FinderVideoLayout originVideoLayout) {
        kotlin.jvm.internal.o.g(originVideoLayout, "originVideoLayout");
        kotlinx.coroutines.u2.e(getSeekBarCoroutineScope().getF7257e(), null, 1, null);
        kotlinx.coroutines.u2.e(getIconLayoutCoroutineScope().getF7257e(), null, 1, null);
        originVideoLayout.setLongVideoSeekBar(null);
        this.f123699u = null;
        FinderHorizontalLongVideoPlayerSeekBar longVideoSeekBar = getLongVideoSeekBarLayout().getLongVideoSeekBar();
        longVideoSeekBar.setIplaySeekCallback(null);
        longVideoSeekBar.setPlayBtnOnClickListener(null);
        longVideoSeekBar.setOnSeekStart(null);
        longVideoSeekBar.setOnSeekEnd(null);
        longVideoSeekBar.setPlayStatusListener(null);
    }

    public final View getBgView() {
        return this.bgView;
    }

    public final FrameLayout getBottomMask() {
        return (FrameLayout) this.bottomMask.getValue();
    }

    public final View getBulletBtnLayout() {
        return getLongVideoSeekBarLayout().getBulletBtnLayout();
    }

    public final TextView getCurrentTimeTv() {
        Object value = this.currentTimeTv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final View getFgView() {
        return this.fgView;
    }

    public final xm2.n9 getFullSeekBar() {
        return this.fullSeekBar;
    }

    public final FrameLayout getIconLayout() {
        return this.iconLayout;
    }

    public final boolean getIsPlay() {
        return getLongVideoSeekBarLayout().getLongVideoSeekBar().f181004z;
    }

    public final HorizontalVideoSeekBarLayout getLongVideoSeekBarLayout() {
        return (HorizontalVideoSeekBarLayout) this.longVideoSeekBarLayout.getValue();
    }

    public final View getPlayIconLayout() {
        return (View) this.playIconLayout.getValue();
    }

    public final int getRealScreenHeight() {
        return this.realScreenHeight;
    }

    public final int getRealScreenWidth() {
        return this.realScreenWidth;
    }

    public final View getSeekTimeLayout() {
        Object value = this.seekTimeLayout.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View getSubtitleBtnLayout() {
        return getLongVideoSeekBarLayout().getSubtitleBtnLayout();
    }

    public final FrameLayout getTopMask() {
        return (FrameLayout) this.topMask.getValue();
    }

    public final TextView getTotalTimeTv() {
        Object value = this.totalTimeTv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final void h() {
        FinderVideoLayout finderVideoLayout;
        xm2.m7 playInfo;
        FinderVideoLayout finderVideoLayout2;
        g42.g videoPlayBehavior;
        boolean z16 = !getLongVideoSeekBarLayout().getLongVideoSeekBar().f181004z;
        if (z16) {
            FinderVideoLayout finderVideoLayout3 = this.f123699u;
            if (finderVideoLayout3 != null) {
                finderVideoLayout3.setSelectedToPlay(true);
            }
            xm2.n9 n9Var = this.fullSeekBar;
            if (n9Var != null) {
                n9Var.v("HorizontalClick");
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy = this.f123698t;
            if (finderThumbPlayerProxy != null) {
                finderThumbPlayerProxy.play();
            }
            n(true, 1);
            lo2.g.e(getFastSeekHelper(), 0L, null, 2, null);
        } else {
            xm2.n9 n9Var2 = this.fullSeekBar;
            if (n9Var2 != null) {
                xm2.n9.j(n9Var2, null, false, 3, null);
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f123698t;
            if (finderThumbPlayerProxy2 != null) {
                finderThumbPlayerProxy2.pause();
            }
            n(false, 0);
            getFastSeekHelper().f();
            lo2.g.e(getFastSeekHelper(), 0L, null, 3, null);
        }
        j(z16);
        if (z16 || (finderVideoLayout = this.f123699u) == null || (playInfo = finderVideoLayout.getPlayInfo()) == null || (finderVideoLayout2 = this.f123699u) == null || (videoPlayBehavior = finderVideoLayout2.getVideoPlayBehavior()) == null) {
            return;
        }
        long expectId = playInfo.f425061a.getExpectId();
        oe2.p4 p4Var = playInfo.f425063c;
        ((g42.h) videoPlayBehavior).c(expectId, p4Var.f319079e, p4Var);
    }

    public final boolean i(ViewGroup viewGroup, View view) {
        boolean z16;
        g4.w1 w1Var = new g4.w1(viewGroup);
        loop0: while (true) {
            z16 = true;
            while (w1Var.hasNext()) {
                View view2 = (View) w1Var.next();
                if (!kotlin.jvm.internal.o.b(view2, view)) {
                    if (view2.getVisibility() != 0) {
                        continue;
                    } else {
                        ViewGroup viewGroup2 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                        if (viewGroup2 == null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "hideOtherView", "(Landroid/view/ViewGroup;Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "hideOtherView", "(Landroid/view/ViewGroup;Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            getHiddenViewList().add(view2);
                        } else if (z16 && i(viewGroup2, view)) {
                            break;
                        }
                    }
                }
                z16 = false;
            }
        }
        if (z16) {
            viewGroup.setVisibility(8);
            getHiddenViewList().add(viewGroup);
        }
        return z16;
    }

    public abstract void j(boolean z16);

    public abstract void k();

    public final void l() {
        for (View view : getHiddenViewList()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "restoreOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "restoreOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        getHiddenViewList().clear();
    }

    public final void m(FinderThumbPlayerProxy videoView, int i16) {
        kotlin.jvm.internal.o.g(videoView, "videoView");
        getCurrentTimeTv().setText(md2.j4.f304079a.l(a4.a.b(i16, 0, videoView.getVideoDuration())));
    }

    public final void n(boolean z16, int i16) {
        getLongVideoSeekBarLayout().getLongVideoSeekBar().setIsPlay(z16);
        setPlayState(i16);
    }

    public void o() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(this.f123700v, intentFilter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.f123700v);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        if (getEnableLongPressSpeedPlay()) {
            t(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        h();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    public abstract void p(c75.s0 s0Var);

    public final void q() {
        int i16 = this.f123701w;
        FrameLayout frameLayout = this.iconLayout;
        if (i16 != 0) {
            frameLayout.setVisibility(((Number) a20.f118939a.T().p()).intValue() != 2 ? 4 : 0);
        } else {
            kotlinx.coroutines.u2.e(getIconLayoutCoroutineScope().getF7257e(), null, 1, null);
            frameLayout.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r() {
        /*
            r4 = this;
            int r0 = r4.f123701w
            r1 = 0
            if (r0 == 0) goto L30
            r2 = 1
            r3 = 4
            if (r0 == r2) goto L21
            r2 = 2
            if (r0 == r2) goto L12
            r2 = 3
            if (r0 == r2) goto L12
            if (r0 == r3) goto L21
            goto L3e
        L12:
            android.widget.FrameLayout r0 = r4.getTopMask()
            r0.setVisibility(r3)
            android.widget.FrameLayout r0 = r4.getBottomMask()
            r0.setVisibility(r1)
            goto L3e
        L21:
            android.widget.FrameLayout r0 = r4.getTopMask()
            r0.setVisibility(r3)
            android.widget.FrameLayout r0 = r4.getBottomMask()
            r0.setVisibility(r3)
            goto L3e
        L30:
            android.widget.FrameLayout r0 = r4.getTopMask()
            r0.setVisibility(r1)
            android.widget.FrameLayout r0 = r4.getBottomMask()
            r0.setVisibility(r1)
        L3e:
            android.widget.FrameLayout r0 = r4.getBottomMask()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            com.tencent.mm.plugin.finder.view.HorizontalVideoSeekBarLayout r1 = r4.getLongVideoSeekBarLayout()
            int r1 = r1.getHeight()
            android.content.Context r2 = r4.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165488(0x7f070130, float:1.7945195E38)
            float r2 = r2.getDimension(r3)
            int r2 = (int) r2
            int r1 = r1 + r2
            r0.height = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout.r():void");
    }

    public void s() throws JSONException {
        int i16;
        xm2.ha f118002p;
        int i17 = this.f123701w;
        boolean z16 = (i17 == 1 || i17 == 4) ? false : true;
        HorizontalVideoSeekBarLayout longVideoSeekBarLayout = getLongVideoSeekBarLayout();
        fk2.p5 p5Var = fk2.p5.f230556a;
        if (z16) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            FinderThumbPlayerProxy finderThumbPlayerProxy = this.f123698t;
            if (finderThumbPlayerProxy != null && (f118002p = finderThumbPlayerProxy.getF118002p()) != null) {
                jSONObject.put("feedid", ah0.v.t(f118002p.f424940f.getFeedId()));
            }
            fk2.p5.e(p5Var, al2VarJ3, "accelerate_play", 0, jSONObject, false, 16, null);
            i16 = 0;
        } else {
            i16 = 4;
        }
        longVideoSeekBarLayout.setVisibility(i16);
        if (z16) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar2 != null ? jzVar2.J3() : null, "transpose_video_card", 1, null, false, 24, null);
        }
        q();
        if (this.f123701w == 0) {
            ((WeImageView) getPlayIconLayout().findViewById(R.id.g99)).setVisibility(0);
        } else {
            ((WeImageView) getPlayIconLayout().findViewById(R.id.g99)).setVisibility(4);
            if (this.f123701w == 4) {
                lo2.g.e(getFastSeekHelper(), 0L, null, 2, null);
            }
        }
        r();
        int i18 = this.f123701w;
        if (i18 == 2) {
            FinderHorizontalLongVideoPlayerSeekBar longVideoSeekBar = getLongVideoSeekBarLayout().getLongVideoSeekBar();
            int dimension = (int) getContext().getResources().getDimension(R.dimen.dv);
            View viewFindViewById = longVideoSeekBar.findViewById(R.id.kxi);
            viewFindViewById.getLayoutParams().height = dimension;
            viewFindViewById.setBackground(viewFindViewById.getContext().getResources().getDrawable(R.drawable.d4f));
            View viewFindViewById2 = longVideoSeekBar.findViewById(R.id.kxk);
            viewFindViewById2.getLayoutParams().height = dimension;
            viewFindViewById2.setBackground(viewFindViewById2.getContext().getResources().getDrawable(R.drawable.d4f));
            View viewFindViewById3 = longVideoSeekBar.findViewById(R.id.kxj);
            viewFindViewById3.getLayoutParams().height = dimension;
            viewFindViewById3.setBackground(viewFindViewById3.getContext().getResources().getDrawable(R.drawable.d4h));
            longVideoSeekBar.findViewById(R.id.kxm).setPadding(0, 0, 0, 0);
        } else if (i18 == 3) {
            FinderHorizontalLongVideoPlayerSeekBar longVideoSeekBar2 = getLongVideoSeekBarLayout().getLongVideoSeekBar();
            int dimension2 = (int) getContext().getResources().getDimension(R.dimen.bl);
            View viewFindViewById4 = longVideoSeekBar2.findViewById(R.id.kxi);
            viewFindViewById4.getLayoutParams().height = dimension2;
            viewFindViewById4.setBackground(viewFindViewById4.getContext().getResources().getDrawable(R.drawable.d4e));
            View viewFindViewById5 = longVideoSeekBar2.findViewById(R.id.kxk);
            viewFindViewById5.getLayoutParams().height = dimension2;
            viewFindViewById5.setBackground(viewFindViewById5.getContext().getResources().getDrawable(R.drawable.d4e));
            View viewFindViewById6 = longVideoSeekBar2.findViewById(R.id.kxj);
            viewFindViewById6.getLayoutParams().height = dimension2;
            viewFindViewById6.setBackground(viewFindViewById6.getContext().getResources().getDrawable(R.drawable.d4g));
            int dimension3 = (int) getContext().getResources().getDimension(R.dimen.bn);
            longVideoSeekBar2.findViewById(R.id.kxm).setPadding(dimension3, dimension3, dimension3, dimension3);
        }
        f();
    }

    public final void setFullSeekBar(xm2.n9 n9Var) {
        this.fullSeekBar = n9Var;
    }

    public final void setPlayState(int i16) throws JSONException {
        if (this.f123701w == i16) {
            return;
        }
        this.f123701w = i16;
        kotlinx.coroutines.u2.e(getSeekBarCoroutineScope().getF7257e(), null, 1, null);
        s();
        if (i16 == 2) {
            l();
            getHiddenViewList().clear();
            i(getLongVideoSeekBarLayout(), getLongVideoSeekBarLayout().getLongVideoSeekBar());
        } else if (i16 != 3) {
            l();
        } else {
            kotlinx.coroutines.q2 q2Var = this.K;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            this.K = kotlinx.coroutines.l.d(getSeekBarCoroutineScope(), null, null, new vn(this, null), 3, null);
        }
        f();
    }

    public boolean t(boolean z16) {
        boolean z17 = this.f123696r != z16;
        this.f123696r = z16;
        f();
        return z17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout$screenBroadcastReceiver$1] */
    public HorizontalVideoPreviewLayout(Context context, AttributeSet attributeSet) {
        WeImageView weImageView;
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View view = new View(getContext());
        view.setBackgroundColor(-16777216);
        this.bgView = view;
        View view2 = new View(getContext());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setBackgroundColor(view2.getResources().getColor(R.color.tx));
        this.fgView = view2;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.iconLayout = frameLayout;
        this.longVideoSeekBarLayout = oh5.h.a(new rn(this));
        this.seekTimeLayout = oh5.h.a(new un(this));
        this.currentTimeTv = oh5.h.a(new ln(this));
        this.totalTimeTv = oh5.h.a(new xn(this));
        this.enableLongPressSpeedPlay = oh5.h.a(mn.f124652d);
        this.f123700v = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout$screenBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (kotlin.jvm.internal.o.b("android.intent.action.SCREEN_OFF", intent != null ? intent.getAction() : null)) {
                    HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f123705a;
                    kotlinx.coroutines.u2.e(horizontalVideoPreviewLayout.getIconLayoutCoroutineScope().getF7257e(), null, 1, null);
                    horizontalVideoPreviewLayout.q();
                    horizontalVideoPreviewLayout.r();
                }
            }
        };
        this.f123701w = -1;
        this.hiddenViewList = oh5.h.a(on.f124773d);
        this.seekBarCoroutineScope = oh5.h.a(tn.f125095d);
        this.iconLayoutCoroutineScope = oh5.h.a(pn.f124811d);
        this.playIconLayout = oh5.h.a(new sn(this));
        this.topMask = oh5.h.a(new wn(this));
        this.bottomMask = oh5.h.a(new kn(this));
        this.fastSeekHelper = oh5.h.a(new nn(this));
        setId(R.id.eh_);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
        int dimension = (int) getResources().getDimension(R.dimen.cz);
        int dimension2 = (int) getResources().getDimension(R.dimen.db);
        View playIconLayout = getPlayIconLayout();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(playIconLayout, layoutParams);
        getFastSeekHelper().c((WeImageView) getPlayIconLayout().findViewById(R.id.g99), (WeImageView) getPlayIconLayout().findViewById(R.id.ttp), (WeImageView) getPlayIconLayout().findViewById(R.id.ttq), new xm(this), ym.f125391d);
        ((WeImageView) getPlayIconLayout().findViewById(R.id.g99)).setOnClickListener(new zm(this));
        FrameLayout topMask = getTopMask();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 48;
        addView(topMask, layoutParams2);
        frameLayout.post(new an(this));
        FrameLayout bottomMask = getBottomMask();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 80;
        addView(bottomMask, layoutParams3);
        float f16 = dimension2 / 2.0f;
        frameLayout.setPivotX(f16);
        frameLayout.setPivotY(f16);
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.T().p()).intValue() == 0) {
            weImageView = new WeImageView(getContext());
            int dimension3 = (int) weImageView.getContext().getResources().getDimension(R.dimen.dv);
            weImageView.setImageResource(R.raw.arrow_left_regular);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
            weImageView.setPadding(dimension3, dimension3, dimension3, dimension3);
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.ntj));
        } else {
            weImageView = new WeImageView(getContext());
            int dimension4 = (int) weImageView.getContext().getResources().getDimension(R.dimen.dv);
            weImageView.setImageResource(R.raw.icons_outlined_channels_turn);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
            weImageView.setPadding(dimension4, dimension4, dimension4, dimension4);
            weImageView.setScaleX(-1.0f);
            weImageView.setRotation(90.0f);
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.egx));
        }
        frameLayout.addView(weImageView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(dimension2, dimension2);
        layoutParams4.setMarginEnd(dimension);
        layoutParams4.bottomMargin = dimension;
        layoutParams4.gravity = 8388661;
        addView(frameLayout, layoutParams4);
        this.f123695q = new GestureDetector(getContext(), this);
        setClickable(true);
        Point pointB = com.tencent.mm.ui.nk.b(getContext());
        int iMax = Math.max(pointB.x, pointB.y);
        this.realScreenHeight = iMax;
        this.realScreenWidth = Math.min(pointB.x, pointB.y);
        getLongVideoSeekBarLayout().setVisibility(4);
        if (((Number) a20Var.T().p()).intValue() == 2) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
        }
        HorizontalVideoSeekBarLayout longVideoSeekBarLayout = getLongVideoSeekBarLayout();
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iMax, -2);
        layoutParams5.gravity = 8388611;
        addView(longVideoSeekBarLayout, layoutParams5);
        View seekTimeLayout = getSeekTimeLayout();
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 17;
        addView(seekTimeLayout, layoutParams6);
        View seekTimeLayout2 = getSeekTimeLayout();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(seekTimeLayout2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        seekTimeLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(seekTimeLayout2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams7 = getLongVideoSeekBarLayout().getBulletBtnLayout().getLayoutParams();
        LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            float f17 = 24;
            layoutParams8.width = is4.a.a(getContext(), is4.a.m(getContext()) * f17);
            layoutParams8.height = is4.a.a(getContext(), f17 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getBulletBtnLayout().setLayoutParams(layoutParams8);
        }
        ViewGroup.LayoutParams layoutParams9 = getLongVideoSeekBarLayout().getSpeedCtrlBtn().getLayoutParams();
        LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
        if (layoutParams10 != null) {
            float f18 = 24;
            layoutParams10.width = is4.a.a(getContext(), is4.a.m(getContext()) * f18);
            layoutParams10.height = is4.a.a(getContext(), f18 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getSpeedCtrlBtn().setLayoutParams(layoutParams10);
        }
        ViewGroup.LayoutParams layoutParams11 = getLongVideoSeekBarLayout().getSubtitleBtnLayout().getLayoutParams();
        LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
        if (layoutParams12 != null) {
            float f19 = 24;
            layoutParams12.width = is4.a.a(getContext(), is4.a.m(getContext()) * f19);
            layoutParams12.height = is4.a.a(getContext(), f19 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getSubtitleBtnLayout().setLayoutParams(layoutParams12);
        }
        this.touchSlop = oh5.h.a(new yn(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout$screenBroadcastReceiver$1] */
    public HorizontalVideoPreviewLayout(Context context, AttributeSet attributeSet, int i16) {
        WeImageView weImageView;
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View view = new View(getContext());
        view.setBackgroundColor(-16777216);
        this.bgView = view;
        View view2 = new View(getContext());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setBackgroundColor(view2.getResources().getColor(R.color.tx));
        this.fgView = view2;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.iconLayout = frameLayout;
        this.longVideoSeekBarLayout = oh5.h.a(new rn(this));
        this.seekTimeLayout = oh5.h.a(new un(this));
        this.currentTimeTv = oh5.h.a(new ln(this));
        this.totalTimeTv = oh5.h.a(new xn(this));
        this.enableLongPressSpeedPlay = oh5.h.a(mn.f124652d);
        this.f123700v = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout$screenBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (kotlin.jvm.internal.o.b("android.intent.action.SCREEN_OFF", intent != null ? intent.getAction() : null)) {
                    HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f123705a;
                    kotlinx.coroutines.u2.e(horizontalVideoPreviewLayout.getIconLayoutCoroutineScope().getF7257e(), null, 1, null);
                    horizontalVideoPreviewLayout.q();
                    horizontalVideoPreviewLayout.r();
                }
            }
        };
        this.f123701w = -1;
        this.hiddenViewList = oh5.h.a(on.f124773d);
        this.seekBarCoroutineScope = oh5.h.a(tn.f125095d);
        this.iconLayoutCoroutineScope = oh5.h.a(pn.f124811d);
        this.playIconLayout = oh5.h.a(new sn(this));
        this.topMask = oh5.h.a(new wn(this));
        this.bottomMask = oh5.h.a(new kn(this));
        this.fastSeekHelper = oh5.h.a(new nn(this));
        setId(R.id.eh_);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
        int dimension = (int) getResources().getDimension(R.dimen.cz);
        int dimension2 = (int) getResources().getDimension(R.dimen.db);
        View playIconLayout = getPlayIconLayout();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(playIconLayout, layoutParams);
        getFastSeekHelper().c((WeImageView) getPlayIconLayout().findViewById(R.id.g99), (WeImageView) getPlayIconLayout().findViewById(R.id.ttp), (WeImageView) getPlayIconLayout().findViewById(R.id.ttq), new xm(this), ym.f125391d);
        ((WeImageView) getPlayIconLayout().findViewById(R.id.g99)).setOnClickListener(new zm(this));
        FrameLayout topMask = getTopMask();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 48;
        addView(topMask, layoutParams2);
        frameLayout.post(new an(this));
        FrameLayout bottomMask = getBottomMask();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 80;
        addView(bottomMask, layoutParams3);
        float f16 = dimension2 / 2.0f;
        frameLayout.setPivotX(f16);
        frameLayout.setPivotY(f16);
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.T().p()).intValue() == 0) {
            weImageView = new WeImageView(getContext());
            int dimension3 = (int) weImageView.getContext().getResources().getDimension(R.dimen.dv);
            weImageView.setImageResource(R.raw.arrow_left_regular);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
            weImageView.setPadding(dimension3, dimension3, dimension3, dimension3);
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.ntj));
        } else {
            weImageView = new WeImageView(getContext());
            int dimension4 = (int) weImageView.getContext().getResources().getDimension(R.dimen.dv);
            weImageView.setImageResource(R.raw.icons_outlined_channels_turn);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
            weImageView.setPadding(dimension4, dimension4, dimension4, dimension4);
            weImageView.setScaleX(-1.0f);
            weImageView.setRotation(90.0f);
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.egx));
        }
        frameLayout.addView(weImageView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(dimension2, dimension2);
        layoutParams4.setMarginEnd(dimension);
        layoutParams4.bottomMargin = dimension;
        layoutParams4.gravity = 8388661;
        addView(frameLayout, layoutParams4);
        this.f123695q = new GestureDetector(getContext(), this);
        setClickable(true);
        Point pointB = com.tencent.mm.ui.nk.b(getContext());
        int iMax = Math.max(pointB.x, pointB.y);
        this.realScreenHeight = iMax;
        this.realScreenWidth = Math.min(pointB.x, pointB.y);
        getLongVideoSeekBarLayout().setVisibility(4);
        if (((Number) a20Var.T().p()).intValue() == 2) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
        }
        HorizontalVideoSeekBarLayout longVideoSeekBarLayout = getLongVideoSeekBarLayout();
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iMax, -2);
        layoutParams5.gravity = 8388611;
        addView(longVideoSeekBarLayout, layoutParams5);
        View seekTimeLayout = getSeekTimeLayout();
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 17;
        addView(seekTimeLayout, layoutParams6);
        View seekTimeLayout2 = getSeekTimeLayout();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(seekTimeLayout2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        seekTimeLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(seekTimeLayout2, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams7 = getLongVideoSeekBarLayout().getBulletBtnLayout().getLayoutParams();
        LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            float f17 = 24;
            layoutParams8.width = is4.a.a(getContext(), is4.a.m(getContext()) * f17);
            layoutParams8.height = is4.a.a(getContext(), f17 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getBulletBtnLayout().setLayoutParams(layoutParams8);
        }
        ViewGroup.LayoutParams layoutParams9 = getLongVideoSeekBarLayout().getSpeedCtrlBtn().getLayoutParams();
        LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
        if (layoutParams10 != null) {
            float f18 = 24;
            layoutParams10.width = is4.a.a(getContext(), is4.a.m(getContext()) * f18);
            layoutParams10.height = is4.a.a(getContext(), f18 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getSpeedCtrlBtn().setLayoutParams(layoutParams10);
        }
        ViewGroup.LayoutParams layoutParams11 = getLongVideoSeekBarLayout().getSubtitleBtnLayout().getLayoutParams();
        LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
        if (layoutParams12 != null) {
            float f19 = 24;
            layoutParams12.width = is4.a.a(getContext(), is4.a.m(getContext()) * f19);
            layoutParams12.height = is4.a.a(getContext(), f19 * is4.a.m(getContext()));
            getLongVideoSeekBarLayout().getSubtitleBtnLayout().setLayoutParams(layoutParams12);
        }
        this.touchSlop = oh5.h.a(new yn(this));
    }
}
