package jz3;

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
import com.tencent.mm.memory.ui.QPictureView;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.ad;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class i4 extends v0 implements n04.d {

    /* renamed from: w1, reason: collision with root package name */
    public static final /* synthetic */ int f285006w1 = 0;

    /* renamed from: q1, reason: collision with root package name */
    public ViewGroup f285007q1;

    /* renamed from: r1, reason: collision with root package name */
    public ImproveVideoFrameLayout f285008r1;

    /* renamed from: s1, reason: collision with root package name */
    public MaskImageView f285009s1;

    /* renamed from: t1, reason: collision with root package name */
    public View f285010t1;

    /* renamed from: u1, reason: collision with root package name */
    public SnsTimelineVideoView f285011u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f285012v1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f285012v1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object D(kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.i4.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new d4(null), continuation);
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return objG;
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        ViewGroup viewGroup = this.f285007q1;
        SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return viewGroup;
    }

    public final List T(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getMediaList$plugin_sns_release", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        kotlin.jvm.internal.o.g(timeLineObject, "<this>");
        r50 r50Var = timeLineObject.ContentObj;
        LinkedList linkedList = r50Var != null ? r50Var.f408750h : null;
        SnsMethodCalculate.markEndTimeMs("getMediaList$plugin_sns_release", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return linkedList;
    }

    public final void U(ViewGroup.LayoutParams layoutParams) {
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        SnsMethodCalculate.markStartTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null || (timeLineObjectM1 = pVarK.m1()) == null) {
            SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
            return;
        }
        Pair pairK = tv0.y.k(timeLineObjectM1, getContext(), false);
        Object first = pairK.first;
        kotlin.jvm.internal.o.f(first, "first");
        layoutParams.width = ((Number) first).intValue();
        Object second = pairK.second;
        kotlin.jvm.internal.o.f(second, "second");
        layoutParams.height = ((Number) second).intValue();
        x("MicroMsg.Improve.VideoTimelineItem", "width:" + pairK.first + " height:" + pairK.second);
        SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.v0, kz3.f1, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(c75.s0 r21, pz3.a r22, int r23, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.i4.c(c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        nz3.p pVarK;
        pz3.a data;
        nz3.p pVarK2;
        TimeLineObject timeLineObjectM1;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        pz3.a data2 = getData();
        if (data2 == null || (pVarK = data2.k()) == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
            return;
        }
        TimeLineObject timeLineObjectM12 = pVarK.m1();
        List listT = T(timeLineObjectM12);
        if (listT == null || listT.isEmpty()) {
            w("MicroMsg.Improve.VideoTimelineItem", "play error, null media");
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
            return;
        }
        q84 q84Var = (q84) ph5.n0.V(listT);
        if (q84Var.f408100e == 8) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.VideoTimelineItem", "background video no auto play", null);
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
            return;
        }
        View view = this.f285010t1;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markStartTimeMs("setupVideoView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        ImproveVideoFrameLayout improveVideoFrameLayout = this.f285008r1;
        if (improveVideoFrameLayout == null || (data = getData()) == null || (pVarK2 = data.k()) == null || (timeLineObjectM1 = pVarK2.m1()) == null) {
            SnsMethodCalculate.markEndTimeMs("setupVideoView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        } else {
            if (improveVideoFrameLayout.getChildCount() == 0) {
                SnsTimelineVideoView snsTimelineVideoViewB = n04.e0.d().b(timeLineObjectM1.Id);
                if (snsTimelineVideoViewB != null) {
                    if (snsTimelineVideoViewB.getParent() != null && snsTimelineVideoViewB.getParent() != improveVideoFrameLayout) {
                        snsTimelineVideoViewB.f160778h2 = true;
                        ViewParent parent = snsTimelineVideoViewB.getParent();
                        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) parent).removeView(snsTimelineVideoViewB);
                    }
                    if (snsTimelineVideoViewB.getParent() == null) {
                        improveVideoFrameLayout.addView(snsTimelineVideoViewB, new FrameLayout.LayoutParams(-1, -1));
                        x("MicroMsg.Improve.VideoTimelineItem", "lxl reAttach succ");
                    }
                } else {
                    SnsTimelineVideoView snsTimelineVideoViewC = n04.e0.d().c(getContext());
                    if (snsTimelineVideoViewC.getParent() != null) {
                        snsTimelineVideoViewC.Y();
                        snsTimelineVideoViewC.f160778h2 = true;
                        ViewGroup viewGroup = (ViewGroup) snsTimelineVideoViewC.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(snsTimelineVideoViewC);
                        }
                    }
                    improveVideoFrameLayout.addView(snsTimelineVideoViewC, new FrameLayout.LayoutParams(-1, -1));
                    snsTimelineVideoViewC.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
                    x("MicroMsg.Improve.VideoTimelineItem", "SnsVideoViewMgr getAvailableVideoView:" + snsTimelineVideoViewC);
                }
            }
            this.f285011u1 = (SnsTimelineVideoView) improveVideoFrameLayout.getChildAt(0);
            x("MicroMsg.Improve.VideoTimelineItem", "setupVideoView video view:" + this.f285011u1);
            SnsTimelineVideoView snsTimelineVideoView = this.f285011u1;
            if (snsTimelineVideoView != null) {
                snsTimelineVideoView.setVisibility(0);
            }
            SnsTimelineVideoView snsTimelineVideoView2 = this.f285011u1;
            if (snsTimelineVideoView2 != null) {
                snsTimelineVideoView2.setVideoScaleType(com.tencent.mm.pluginsdk.ui.k1.COVER);
            }
            SnsTimelineVideoView snsTimelineVideoView3 = this.f285011u1;
            if (snsTimelineVideoView3 != null) {
                snsTimelineVideoView3.setVideoCallback(null);
            }
            SnsTimelineVideoView snsTimelineVideoView4 = this.f285011u1;
            if (snsTimelineVideoView4 != null) {
                snsTimelineVideoView4.setWindowType(1);
            }
            SnsMethodCalculate.markEndTimeMs("setupVideoView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        }
        n04.b0 b0Var = new n04.b0();
        b0Var.f307991a = q84Var;
        b0Var.f307992b = pVarK.c1();
        b0Var.f307994d = pVarK.f1();
        b0Var.f307993c = pVarK.getCreateTime();
        SnsTimelineVideoView snsTimelineVideoView5 = this.f285011u1;
        if (snsTimelineVideoView5 != null) {
            snsTimelineVideoView5.setWindowType(1);
        }
        xw3.n.f428006a.c(pVarK.g1(), b0Var.f307991a, true);
        SnsTimelineVideoView snsTimelineVideoView6 = this.f285011u1;
        if (snsTimelineVideoView6 != null) {
            snsTimelineVideoView6.setFirstFrameRenderCallback(new h4(this));
        }
        n04.e0.d().l(this.f285011u1, b0Var, "", 0, true, timeLineObjectM12.Id);
        n04.g.a().d();
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        int[] iArr = new int[2];
        ImproveVideoFrameLayout improveVideoFrameLayout = this.f285008r1;
        if (improveVideoFrameLayout != null) {
            improveVideoFrameLayout.getLocationOnScreen(iArr);
        }
        int i16 = iArr[0];
        int i17 = iArr[1];
        ImproveVideoFrameLayout improveVideoFrameLayout2 = this.f285008r1;
        int measuredWidth = improveVideoFrameLayout2 != null ? improveVideoFrameLayout2.getMeasuredWidth() : 0;
        ImproveVideoFrameLayout improveVideoFrameLayout3 = this.f285008r1;
        Rect rect = new Rect(i16, i17, measuredWidth + i16, (improveVideoFrameLayout3 != null ? improveVideoFrameLayout3.getMeasuredHeight() : 0) + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return rect;
    }

    @Override // jz3.c2
    public QPictureView getTagImgView() {
        SnsMethodCalculate.markStartTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        MaskImageView maskImageView = this.f285009s1;
        SnsMethodCalculate.markEndTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return maskImageView;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return 38;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        View viewInflate = ad.b(getContext()).inflate(R.layout.csr, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f285007q1 = viewGroup;
        ImproveVideoFrameLayout improveVideoFrameLayout = (ImproveVideoFrameLayout) viewGroup.findViewById(R.id.f41784hc0);
        this.f285008r1 = improveVideoFrameLayout;
        if (improveVideoFrameLayout != null) {
            improveVideoFrameLayout.setVideoRemoveCallback(new a4(this));
        }
        MaskImageView maskImageView = (MaskImageView) viewGroup.findViewById(R.id.f41785hc1);
        this.f285009s1 = maskImageView;
        if (maskImageView != null) {
            maskImageView.setScaleType(y45.i2.CENTER_CROP);
        }
        this.f285010t1 = viewGroup.findViewById(R.id.hbz);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
        U(layoutParams);
        oh5.l lVar = new oh5.l(viewGroup, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        return "VideoImproveTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        super.o();
        ViewGroup viewGroup = this.f285007q1;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
            return;
        }
        U(layoutParams);
        ViewGroup viewGroup2 = this.f285007q1;
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        super.onAttachedToWindow();
        View view = this.f285010t1;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem", "onAttachedToWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem", "onAttachedToWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        MaskImageView maskImageView = this.f285009s1;
        if (maskImageView != null) {
            maskImageView.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
    }
}
