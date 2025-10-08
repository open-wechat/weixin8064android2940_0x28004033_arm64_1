package com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ie0.a;
import iv3.e6;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import mt3.a1;
import mt3.i0;
import n04.d;
import n04.e0;
import n04.g;
import pw3.p;
import pw3.x0;
import wu3.k0;
import wu3.n;
import wu3.o;
import wu3.r;
import wu3.s;
import wu3.s0;
import wu3.t;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\nB\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0007\u001a\u00020\u0006H\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardTimelineItem;", "Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem;", "Ln04/d;", "Lmt3/i0;", "Landroidx/lifecycle/x;", "Lcom/tencent/mm/plugin/sns/ui/x4;", "Loh5/f0;", "onUIDestroy", "<init>", "()V", "wu3/n", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class AdLookbookCardTimelineItem extends BaseTimeLineItem implements d, i0, x, x4 {

    /* renamed from: t, reason: collision with root package name */
    public n f153486t;

    /* renamed from: u, reason: collision with root package name */
    public SnsInfo f153487u;

    /* renamed from: w, reason: collision with root package name */
    public e6 f153489w;

    /* renamed from: x, reason: collision with root package name */
    public au3.n f153490x;

    /* renamed from: y, reason: collision with root package name */
    public int f153491y;

    /* renamed from: v, reason: collision with root package name */
    public final k0 f153488v = new k0(0);

    /* renamed from: z, reason: collision with root package name */
    public final o f153492z = new o(this);

    public final void G(int i16) {
        SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        m2.j("AdLookbookCardTimelineItem", "adjustContentContainerLayout, w=" + i16, null);
        r rVar = k0.E;
        n nVar = this.f153486t;
        ViewGroup viewGroupD = nVar != null ? nVar.d() : null;
        n nVar2 = this.f153486t;
        ViewGroup viewGroup = nVar2 != null ? nVar2.f159375k0 : null;
        ViewGroup viewGroup2 = nVar2 != null ? nVar2.f159377l0 : null;
        KeyEvent.Callback callback = nVar2 != null ? nVar2.f159373j0 : null;
        rVar.a(viewGroupD, viewGroup, viewGroup2, callback instanceof ViewGroup ? (ViewGroup) callback : null, i16, 0);
        SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    public final void H(boolean z16) {
        View viewC;
        int color;
        int color2;
        View viewC2;
        View viewC3;
        SnsMethodCalculate.markStartTimeMs("setEdgeMaskViewVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        m2.j("AdLookbookCardTimelineItem", "setEdgeMaskViewVisibility, visible=" + z16, null);
        n nVar = this.f153486t;
        Integer numValueOf = (nVar == null || (viewC3 = nVar.c()) == null) ? null : Integer.valueOf(viewC3.getVisibility());
        if (z16) {
            if (numValueOf == null || numValueOf.intValue() != 0) {
                n nVar2 = this.f153486t;
                View viewC4 = nVar2 != null ? nVar2.c() : null;
                if (viewC4 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    a.d(viewC4, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardTimelineItem", "setEdgeMaskViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewC4.setVisibility(((Integer) arrayList.get(0)).intValue());
                    a.f(viewC4, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardTimelineItem", "setEdgeMaskViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                n nVar3 = this.f153486t;
                if (((nVar3 == null || (viewC2 = nVar3.c()) == null) ? null : viewC2.getBackground()) == null) {
                    n nVar4 = this.f153486t;
                    viewC = nVar4 != null ? nVar4.c() : null;
                    if (viewC != null) {
                        SnsMethodCalculate.markStartTimeMs("getMaskBackground", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$Companion");
                        if (oj.C()) {
                            color = Color.parseColor("#00191919");
                            color2 = Color.parseColor("#FF191919");
                        } else {
                            color = Color.parseColor("#00FFFFFF");
                            color2 = Color.parseColor("#FFFFFFFF");
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{color, color2});
                        gradientDrawable.setGradientType(0);
                        SnsMethodCalculate.markEndTimeMs("getMaskBackground", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$Companion");
                        viewC.setBackground(gradientDrawable);
                    }
                }
            }
        } else if (numValueOf == null || numValueOf.intValue() != 8) {
            n nVar5 = this.f153486t;
            viewC = nVar5 != null ? nVar5.c() : null;
            if (viewC != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                a.d(viewC, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardTimelineItem", "setEdgeMaskViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewC.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(viewC, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardTimelineItem", "setEdgeMaskViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("setEdgeMaskViewVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        String strV = x0.V(this.f153487u);
        m2.j("AdLookbookCardTimelineItem", "onAdRemoved, curSnsId=" + strV + ", paramSnsId=" + str, null);
        if ((strV == null || strV.length() == 0) || !strV.equals(str)) {
            p.c("lookbookAd onAdRemoved adChanged", new RuntimeException("adChanged"));
            m2.e("AdLookbookCardTimelineItem", "onAdRemoved, ad changed with no remove", null);
        } else {
            this.f153488v.f();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        hashCode();
        e0.d().k();
        g.a().e(this);
        this.f153488v.o();
        e6 e6Var = this.f153489w;
        if (e6Var != null) {
            e6Var.c();
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        this.f153488v.j();
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        hashCode();
        k0 k0Var = this.f153488v;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pausePlayByActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0Var.l(false);
        s0 s0Var = k0Var.f417435o;
        if (s0Var != null) {
            s0Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("pausePlayByActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        e6 e6Var = this.f153489w;
        if (e6Var != null) {
            e6Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        ViewGroup viewGroupD;
        ViewGroup viewGroupD2;
        ViewGroup viewGroupD3;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        int[] iArr = new int[2];
        n nVar = this.f153486t;
        if (nVar != null && (viewGroupD3 = nVar.d()) != null) {
            viewGroupD3.getLocationOnScreen(iArr);
        }
        int height = 0;
        int i16 = iArr[0];
        int i17 = iArr[1];
        n nVar2 = this.f153486t;
        int width = (nVar2 == null || (viewGroupD2 = nVar2.d()) == null) ? 0 : viewGroupD2.getWidth();
        n nVar3 = this.f153486t;
        if (nVar3 != null && (viewGroupD = nVar3.d()) != null) {
            height = viewGroupD.getHeight();
        }
        Rect rect = new Rect(i16, i17, width + i16, height + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        return rect;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) throws Resources.NotFoundException {
        l1 l1Var;
        l1 l1Var2;
        androidx.lifecycle.o lifecycle;
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        if (!(baseViewHolder instanceof n)) {
            m2.e("AdLookbookCardTimelineItem", "buildContent, holder err", null);
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
            return;
        }
        if (this.f159342f == null) {
            m2.e("AdLookbookCardTimelineItem", "mActivity==null", null);
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
            return;
        }
        this.f153486t = (n) baseViewHolder;
        if (BaseTimeLineItem.s(baseViewHolder) != null) {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.f45523cu4);
            n nVar = (n) baseViewHolder;
            if (!nVar.f159386q) {
                View viewInflate = BaseTimeLineItem.s(baseViewHolder).inflate();
                kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                SnsMethodCalculate.markStartTimeMs("setRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
                nVar.H0 = (ViewGroup) viewInflate;
                SnsMethodCalculate.markEndTimeMs("setRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
                nVar.f159386q = true;
            }
        } else {
            n nVar2 = (n) baseViewHolder;
            if (!nVar2.f159386q) {
                ViewGroup viewGroup = (ViewGroup) nVar2.f159370i.findViewById(R.id.iqu);
                SnsMethodCalculate.markStartTimeMs("setRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
                nVar2.H0 = viewGroup;
                SnsMethodCalculate.markEndTimeMs("setRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
                nVar2.f159386q = true;
            }
        }
        n nVar3 = (n) baseViewHolder;
        OverScrollRecyclerView overScrollRecyclerView = (OverScrollRecyclerView) nVar3.f159370i.findViewById(R.id.iqv);
        SnsMethodCalculate.markStartTimeMs("setRecycleview", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        nVar3.I0 = overScrollRecyclerView;
        SnsMethodCalculate.markEndTimeMs("setRecycleview", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        View viewFindViewById = nVar3.f159370i.findViewById(R.id.iqw);
        SnsMethodCalculate.markStartTimeMs("setEdgeMaskView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        nVar3.J0 = viewFindViewById;
        SnsMethodCalculate.markEndTimeMs("setEdgeMaskView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ViewStub viewStub2 = (ViewStub) nVar3.f159370i.findViewById(R.id.qlu);
        SnsMethodCalculate.markStartTimeMs("setPagAnimContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        nVar3.K0 = viewStub2;
        SnsMethodCalculate.markEndTimeMs("setPagAnimContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ViewStub viewStub3 = (ViewStub) nVar3.f159370i.findViewById(R.id.f43293ty2);
        SnsMethodCalculate.markStartTimeMs("setSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        nVar3.L0 = viewStub3;
        SnsMethodCalculate.markEndTimeMs("setSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ImageView imageView = (ImageView) nVar3.f159370i.findViewById(R.id.f42117rw0);
        ComponentCallbacks2 componentCallbacks2 = this.f159342f;
        y yVar = componentCallbacks2 instanceof y ? (y) componentCallbacks2 : null;
        if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        r rVar = k0.E;
        Activity mActivity = this.f159342f;
        kotlin.jvm.internal.o.f(mActivity, "mActivity");
        s sVarB = rVar.b(mActivity, this.f159340d, 0);
        PBool pBool = new PBool();
        boolean zE = rVar.e(this.f159342f);
        int iD = rVar.d(this.f159342f, this.f159340d, 0, sVarB, pBool);
        this.f153491y = iD;
        G(iD);
        if (pBool.value || zE) {
            H(true);
        } else {
            H(false);
        }
        a1 a1Var = null;
        m2.j("AdLookbookCardTimelineItem", "buildContent, inLargeWindow=" + this.f159340d + ", width=" + this.f153491y + ", hash=" + hashCode(), null);
        Activity activity = this.f159342f;
        pp ppVar = this.f159344h;
        this.f153490x = new au3.n(activity, 0, (ppVar == null || (l1Var2 = ppVar.f160244b) == null) ? null : l1Var2.f159688c, null, null);
        Activity activity2 = this.f159342f;
        pp ppVar2 = this.f159344h;
        if (ppVar2 != null && (l1Var = ppVar2.f160244b) != null) {
            a1Var = l1Var.f159688c;
        }
        a1 a1Var2 = a1Var;
        SnsMethodCalculate.markStartTimeMs("getRecycleview", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        OverScrollRecyclerView overScrollRecyclerView2 = nVar3.I0;
        SnsMethodCalculate.markEndTimeMs("getRecycleview", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ViewGroup viewGroupD = nVar3.d();
        LinearLayout linearLayout = nVar3.f159382o;
        SnsMethodCalculate.markStartTimeMs("getPagAnimContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ViewStub viewStub4 = nVar3.K0;
        SnsMethodCalculate.markEndTimeMs("getPagAnimContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        SnsMethodCalculate.markStartTimeMs("getSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ViewStub viewStub5 = nVar3.L0;
        SnsMethodCalculate.markEndTimeMs("getSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        this.f153488v.g(new t(activity2, a1Var2, overScrollRecyclerView2, viewGroupD, linearLayout, viewStub4, imageView, viewStub5), this.f153490x, this.f153492z);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @l0(m.ON_DESTROY)
    public final void onUIDestroy() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        hashCode();
        this.f153488v.k();
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        hashCode();
        k0 k0Var = this.f153488v;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0Var.f417429i = true;
        k0Var.l(true);
        s0 s0Var = k0Var.f417435o;
        if (s0Var != null) {
            s0Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        e6 e6Var = this.f153489w;
        if (e6Var != null) {
            e6Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r18, int r19, com.tencent.mm.plugin.sns.ui.vs r20, com.tencent.mm.protocal.protobuf.TimeLineObject r21, int r22, com.tencent.mm.plugin.sns.ui.pp r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        hashCode();
        k0 k0Var = this.f153488v;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onStopPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        m2.j("AdLookbookLogic", "onStopPlay", null);
        k0Var.f417430j.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("onStopPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        return "AdLookbookCardTimelineItem";
    }
}
