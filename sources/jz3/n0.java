package jz3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderAutoSeekTPProxy;
import com.tencent.mm.plugin.finder.video.FinderFluentVideoView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import nt0.kc;
import pp2.k4;
import pp2.q6;
import wq4.sm2;
import wq4.um2;

/* loaded from: classes4.dex */
public final class n0 extends v0 implements n04.d {
    public static final /* synthetic */ int F1 = 0;
    public long A1;
    public long B1;
    public long C1;
    public k4 D1;
    public kotlinx.coroutines.q2 E1;

    /* renamed from: q1, reason: collision with root package name */
    public View f285055q1;

    /* renamed from: r1, reason: collision with root package name */
    public View f285056r1;

    /* renamed from: s1, reason: collision with root package name */
    public final oh5.g f285057s1;

    /* renamed from: t1, reason: collision with root package name */
    public final oh5.g f285058t1;

    /* renamed from: u1, reason: collision with root package name */
    public final HashMap f285059u1;

    /* renamed from: v1, reason: collision with root package name */
    public final oh5.g f285060v1;

    /* renamed from: w1, reason: collision with root package name */
    public final oh5.g f285061w1;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f285062x1;

    /* renamed from: y1, reason: collision with root package name */
    public boolean f285063y1;

    /* renamed from: z1, reason: collision with root package name */
    public long f285064z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f285057s1 = oh5.h.a(new k0(this));
        this.f285058t1 = oh5.h.a(new f0(this));
        this.f285059u1 = new HashMap();
        this.f285060v1 = oh5.h.a(new l0(this));
        this.f285061w1 = oh5.h.a(new e0(this));
        this.f285064z1 = kc.c();
    }

    public static final /* synthetic */ View T(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getFinderMediaLayout$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View view = n0Var.f285056r1;
        SnsMethodCalculate.markEndTimeMs("access$getFinderMediaLayout$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return view;
    }

    public static final /* synthetic */ View U(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMemberWaterMark", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View memberWaterMark = n0Var.getMemberWaterMark();
        SnsMethodCalculate.markEndTimeMs("access$getMemberWaterMark", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return memberWaterMark;
    }

    public static final /* synthetic */ k4 V(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        k4 k4Var = n0Var.D1;
        SnsMethodCalculate.markEndTimeMs("access$getPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return k4Var;
    }

    public static final /* synthetic */ String W(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getPublishId", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        String publishId = n0Var.getPublishId();
        SnsMethodCalculate.markEndTimeMs("access$getPublishId", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return publishId;
    }

    public static final /* synthetic */ ImageView X(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getThumbImg", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        ImageView thumbImg = n0Var.getThumbImg();
        SnsMethodCalculate.markEndTimeMs("access$getThumbImg", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return thumbImg;
    }

    public static final /* synthetic */ FrameLayout Y(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getVideoPlayerContainer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        FrameLayout videoPlayerContainer = n0Var.getVideoPlayerContainer();
        SnsMethodCalculate.markEndTimeMs("access$getVideoPlayerContainer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return videoPlayerContainer;
    }

    public static final /* synthetic */ void Z(n0 n0Var, long j16) {
        SnsMethodCalculate.markStartTimeMs("access$setPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0Var.B1 = j16;
        SnsMethodCalculate.markEndTimeMs("access$setPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    public static final void a0(n0 n0Var) {
        View loadingView;
        SnsMethodCalculate.markStartTimeMs("access$showLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        FrameLayout videoPlayerContainer = n0Var.getVideoPlayerContainer();
        if (kotlin.jvm.internal.o.a(videoPlayerContainer != null ? Float.valueOf(videoPlayerContainer.getAlpha()) : null, 1.0f) && (loadingView = n0Var.getLoadingView()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderMediaImproveTimelineItem", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadingView, "com/tencent/mm/plugin/sns/ui/improve/item/FinderMediaImproveTimelineItem", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("access$showLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    private final sm2 getFinderMedia() {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("getFinderMedia", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("getFinderMedia", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return null;
        }
        um2 um2Var = pVarK.m1().ContentObj.f408754o;
        if (x8.L0(um2Var.getList(7))) {
            SnsMethodCalculate.markEndTimeMs("getFinderMedia", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return null;
        }
        sm2 sm2Var = (sm2) um2Var.getList(7).get(0);
        SnsMethodCalculate.markEndTimeMs("getFinderMedia", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return sm2Var;
    }

    private final View getLoadingView() {
        SnsMethodCalculate.markStartTimeMs("getLoadingView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View view = (View) ((oh5.n) this.f285061w1).getValue();
        SnsMethodCalculate.markEndTimeMs("getLoadingView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return view;
    }

    private final View getMemberWaterMark() {
        SnsMethodCalculate.markStartTimeMs("getMemberWaterMark", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View view = (View) ((oh5.n) this.f285058t1).getValue();
        SnsMethodCalculate.markEndTimeMs("getMemberWaterMark", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return view;
    }

    private final String getPublishId() {
        SnsMethodCalculate.markStartTimeMs("getPublishId", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        String stringExtra = ((Activity) context).getIntent().getStringExtra("new_feed_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        SnsMethodCalculate.markEndTimeMs("getPublishId", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return stringExtra;
    }

    private final ImageView getThumbImg() {
        SnsMethodCalculate.markStartTimeMs("getThumbImg", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        ImageView imageView = (ImageView) ((oh5.n) this.f285057s1).getValue();
        SnsMethodCalculate.markEndTimeMs("getThumbImg", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return imageView;
    }

    private final FrameLayout getVideoPlayerContainer() {
        SnsMethodCalculate.markStartTimeMs("getVideoPlayerContainer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f285060v1).getValue();
        SnsMethodCalculate.markEndTimeMs("getVideoPlayerContainer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return frameLayout;
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new d0(this, null), continuation);
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return objG;
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View view = this.f285056r1;
        SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return view;
    }

    public final void b0(ViewGroup.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("calculateParamSize", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        sm2 finderMedia = getFinderMedia();
        if (finderMedia == null) {
            SnsMethodCalculate.markEndTimeMs("calculateParamSize", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return;
        }
        Pair pairJ = tv0.y.j((int) finderMedia.getFloat(3), (int) finderMedia.getFloat(4), getContext(), false);
        Object first = pairJ.first;
        kotlin.jvm.internal.o.f(first, "first");
        layoutParams.width = ((Number) first).intValue();
        Object second = pairJ.second;
        kotlin.jvm.internal.o.f(second, "second");
        layoutParams.height = ((Number) second).intValue();
        x("MicroMsg.Improve.FinderMediaTimelineItem", "calculateParamSize width:" + layoutParams.width + " height:" + layoutParams.height);
        SnsMethodCalculate.markEndTimeMs("calculateParamSize", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    @Override // jz3.v0, kz3.f1, jz3.s0
    public Object c(c75.s0 s0Var, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        kz3.g gVar;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        Iterator it = kz3.f1.J(this).iterator();
        while (true) {
            if (!it.hasNext()) {
                gVar = null;
                break;
            }
            gVar = (kz3.g) it.next();
            if (gVar instanceof kz3.g0) {
                break;
            }
        }
        if (gVar == null) {
            ArrayList<kz3.g> clickInstanceList = getClickInstanceList();
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kz3.g0 g0Var = new kz3.g0(context, new g0(this));
            kz3.g.l(g0Var, this.f285056r1, false, true, false, 10, null);
            clickInstanceList.add(g0Var);
        }
        Object objC = super.c(s0Var, aVar, i16, z16, continuation);
        if (objC == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return objC;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return f0Var;
    }

    public final void c0() {
        SnsMethodCalculate.markStartTimeMs("dismissLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View loadingView = getLoadingView();
        if (loadingView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderMediaImproveTimelineItem", "dismissLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadingView, "com/tencent/mm/plugin/sns/ui/improve/item/FinderMediaImproveTimelineItem", "dismissLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("dismissLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return;
        }
        ((w8) ((y00.v0) bv4.n0.c(y00.v0.class))).getClass();
        boolean z16 = false;
        if (!(((Number) ((o32.g) ((oh5.n) a20.Jb).getValue()).p()).intValue() == 1)) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return;
        }
        um2 um2Var = pVarK.m1().ContentObj.f408754o;
        if ((um2Var.getInteger(25) & 4) > 0) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return;
        }
        kotlinx.coroutines.q2 q2Var = this.E1;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        if (z16) {
            x("MicroMsg.Improve.FinderMediaTimelineItem", "play 1#1");
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return;
        }
        n04.e0.d().k();
        n04.g.a().e(this);
        this.E1 = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new j0(this, um2Var, null), 3, null);
        x("MicroMsg.Improve.FinderMediaTimelineItem", "play 4");
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    public final void d0() {
        SnsMethodCalculate.markStartTimeMs("stopPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        x("MicroMsg.Improve.FinderMediaTimelineItem", "stopPlay " + this.D1);
        if (this.C1 != 0) {
            this.B1 += kc.c() - this.C1;
        }
        kotlinx.coroutines.q2 q2Var = this.E1;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        Object obj = this.D1;
        Object obj2 = obj instanceof q6 ? (q6) obj : null;
        if (obj2 != null) {
            ((FinderAutoSeekTPProxy) obj2).j0("errorToStop");
        }
        Object obj3 = this.D1;
        View view = obj3 instanceof View ? (View) obj3 : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            x("MicroMsg.Improve.FinderMediaTimelineItem", "stopPlay removeView " + this.D1);
            FrameLayout videoPlayerContainer = getVideoPlayerContainer();
            if (videoPlayerContainer != null) {
                videoPlayerContainer.removeView(view);
            }
            if (kotlin.jvm.internal.o.b(parent, getVideoPlayerContainer()) || parent == null) {
                k4 k4Var = this.D1;
                SnsMethodCalculate.markStartTimeMs("asyncReleasePlayer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                ah0.v.N("MicroMsg.Improve.FinderMediaTimelineItem", new b0(k4Var, this));
                SnsMethodCalculate.markEndTimeMs("asyncReleasePlayer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            }
        }
        k4 k4Var2 = this.D1;
        q6 q6Var = k4Var2 instanceof q6 ? (q6) k4Var2 : null;
        if (q6Var != null) {
            ((FinderFluentVideoView) q6Var).k0();
        }
        this.D1 = null;
        kotlinx.coroutines.q2 q2Var2 = this.E1;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        this.f285063y1 = false;
        this.C1 = 0L;
        c0();
        SnsMethodCalculate.markEndTimeMs("stopPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        x("MicroMsg.Improve.FinderMediaTimelineItem", "onUIPause " + this.D1);
        Object obj = this.D1;
        View view = obj instanceof View ? (View) obj : null;
        if (kotlin.jvm.internal.o.b(view != null ? view.getParent() : null, getVideoPlayerContainer())) {
            k4 k4Var = this.D1;
            q6 q6Var = k4Var instanceof q6 ? (q6) k4Var : null;
            boolean z16 = false;
            if (q6Var != null && ((FinderFluentVideoView) q6Var).isFluentView) {
                z16 = true;
            }
            if (!z16) {
                d0();
                SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                return;
            }
        }
        x("MicroMsg.Improve.FinderMediaTimelineItem", "onUIPause " + this.D1 + " return for detach.");
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        FrameLayout videoPlayerContainer = getVideoPlayerContainer();
        if (videoPlayerContainer == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return null;
        }
        int[] iArr = new int[2];
        videoPlayerContainer.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, videoPlayerContainer.getMeasuredWidth() + i16, videoPlayerContainer.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return rect;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return 18;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        View viewInflate = ad.b(getContext()).inflate(R.layout.crp, (ViewGroup) this, false);
        this.f285055q1 = viewInflate;
        this.f285056r1 = viewInflate != null ? viewInflate.findViewById(R.id.n8j) : null;
        View view = this.f285055q1;
        View viewFindViewById = view != null ? view.findViewById(R.id.cks) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setTag("KEY_INTENT_COVER_CONTAINER_TAG");
        }
        Pair pairI = tv0.y.i(getContext());
        Object first = pairI.first;
        kotlin.jvm.internal.o.f(first, "first");
        int iIntValue = ((Number) first).intValue();
        Object second = pairI.second;
        kotlin.jvm.internal.o.f(second, "second");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iIntValue, ((Number) second).intValue());
        b0(layoutParams);
        View view2 = this.f285055q1;
        kotlin.jvm.internal.o.d(view2);
        oh5.l lVar = new oh5.l(view2, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        return "FinderImproveMediaTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        super.o();
        View view = this.f285055q1;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            return;
        }
        b0(layoutParams);
        View view2 = this.f285055q1;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
        ImageView thumbImg = getThumbImg();
        if (thumbImg != null) {
            thumbImg.setImageResource(R.color.f35333d);
        }
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        x("MicroMsg.Improve.FinderMediaTimelineItem", "pause " + this.D1);
        d0();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        x("MicroMsg.Improve.FinderMediaTimelineItem", "stop " + this.D1);
        d0();
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
    }
}
