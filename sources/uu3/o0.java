package uu3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class o0 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public static final a D = new a(null);
    public List A;
    public boolean B;
    public final oh5.g C;

    /* renamed from: o */
    public final int f375944o;

    /* renamed from: p */
    public final mt3.a1 f375945p;

    /* renamed from: q */
    public final au3.l f375946q;

    /* renamed from: r */
    public final com.tencent.mm.plugin.sns.model.k4 f375947r;

    /* renamed from: s */
    public final n2 f375948s;

    /* renamed from: t */
    public final kotlinx.coroutines.q0 f375949t;

    /* renamed from: u */
    public final oh5.g f375950u;

    /* renamed from: v */
    public boolean f375951v;

    /* renamed from: w */
    public List f375952w;

    /* renamed from: x */
    public View f375953x;

    /* renamed from: y */
    public d3 f375954y;

    /* renamed from: z */
    public int f375955z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(String str, androidx.lifecycle.y yVar, View view, int i16, mt3.a1 mSnsAdStatistic, au3.l lVar, com.tencent.mm.plugin.sns.model.k4 k4Var, n2 dependViews) {
        super(str, yVar, view);
        kotlin.jvm.internal.o.g(mSnsAdStatistic, "mSnsAdStatistic");
        kotlin.jvm.internal.o.g(dependViews, "dependViews");
        this.f375944o = i16;
        this.f375945p = mSnsAdStatistic;
        this.f375946q = lVar;
        this.f375947r = k4Var;
        this.f375948s = dependViews;
        int i17 = kotlinx.coroutines.q0.J0;
        this.f375949t = new n0(kotlinx.coroutines.p0.f293213d, this);
        this.f375950u = oh5.h.a(new p(this));
        this.C = oh5.h.a(o.f375943d);
    }

    public static final void x(o0 o0Var, h3 h3Var) {
        SnsMethodCalculate.markStartTimeMs("access$setOuterAreaClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setOuterAreaClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        com.tencent.mm.sdk.platformtools.m2.j(o0Var.j(), "setOuterAreaClick " + o0Var.M(), null);
        Object objE = o0Var.f375948s.e();
        p0 p0Var = objE instanceof p0 ? (p0) objE : null;
        LinearLayout linearLayout = p0Var != null ? p0Var.f159382o : null;
        if (o0Var.M()) {
            SnsMethodCalculate.markStartTimeMs("setImageKeeperLayoutClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            m0 m0Var = new m0(o0Var);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(m0Var);
            }
            SnsMethodCalculate.markEndTimeMs("setImageKeeperLayoutClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            View viewC = h3Var != null ? h3Var.c() : null;
            if (viewC != null) {
                viewC.setDuplicateParentStateEnabled(true);
            }
            viewC = h3Var != null ? h3Var.c() : null;
            if (viewC != null) {
                viewC.setClickable(false);
            }
        } else {
            if (linearLayout != null) {
                linearLayout.setOnClickListener(null);
            }
            if (linearLayout != null) {
                linearLayout.setClickable(false);
            }
            if (p0Var != null) {
                SnsMethodCalculate.markStartTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                viewC = p0Var.H0;
                SnsMethodCalculate.markEndTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
            }
            if (viewC != null) {
                viewC.setDuplicateParentStateEnabled(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setOuterAreaClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("access$setOuterAreaClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
    }

    public final int A() {
        SnsMethodCalculate.markStartTimeMs("getContainerViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        int i16 = this.f375955z;
        SnsMethodCalculate.markEndTimeMs("getContainerViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return i16;
    }

    public final n2 B() {
        SnsMethodCalculate.markStartTimeMs("getDependViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("getDependViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return this.f375948s;
    }

    public final d3 C() {
        SnsMethodCalculate.markStartTimeMs("getDynamicViewCtx", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        d3 d3Var = this.f375954y;
        SnsMethodCalculate.markEndTimeMs("getDynamicViewCtx", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return d3Var;
    }

    public final Context D() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        n2 n2Var = this.f375948s;
        n2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getCtx", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getCtx", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return n2Var.f375928c;
    }

    public final MaskImageView E() {
        SnsMethodCalculate.markStartTimeMs("getMMaskImage", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        MaskImageView maskImageView = (MaskImageView) ((oh5.n) this.f375950u).getValue();
        SnsMethodCalculate.markEndTimeMs("getMMaskImage", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return maskImageView;
    }

    public final mt3.a1 F() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("getMSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return this.f375945p;
    }

    public final int G() {
        SnsMethodCalculate.markStartTimeMs("getMSource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("getMSource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return this.f375944o;
    }

    public final View H() {
        SnsMethodCalculate.markStartTimeMs("getMainElementContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        View view = this.f375953x;
        SnsMethodCalculate.markEndTimeMs("getMainElementContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return view;
    }

    public final List I() {
        SnsMethodCalculate.markStartTimeMs("getOtherAlphaAnimViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        List list = this.f375952w;
        SnsMethodCalculate.markEndTimeMs("getOtherAlphaAnimViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return list;
    }

    public abstract void J(SnsInfo snsInfo);

    public abstract void K(d3 d3Var);

    public final void L(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("resetDynamicView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        String strJ = j();
        StringBuilder sb6 = new StringBuilder("resetComponentState ");
        SnsInfo snsInfo = (SnsInfo) i();
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        viewGroup.removeAllViews();
        SnsMethodCalculate.markEndTimeMs("resetDynamicView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean M() {
        /*
            r7 = this;
            java.lang.String r0 = "shouldOuterClick"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r7.f375944o
            r3 = 0
            if (r2 != 0) goto L35
            uu3.d3 r2 = r7.f375954y
            r4 = 1
            if (r2 == 0) goto L23
            java.lang.String r5 = "isEnableOuterAreaClick"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            boolean r2 = r2.f375740l
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            if (r2 != r4) goto L23
            r2 = r4
            goto L24
        L23:
            r2 = r3
        L24:
            if (r2 != 0) goto L34
            uu3.d3 r2 = r7.f375954y
            if (r2 == 0) goto L2f
            int r2 = r2.h()
            goto L30
        L2f:
            r2 = r3
        L30:
            r5 = 101(0x65, float:1.42E-43)
            if (r2 >= r5) goto L35
        L34:
            r3 = r4
        L35:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.o0.M():boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public /* bridge */ /* synthetic */ void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        z((SnsInfo) obj, z16);
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        SnsMethodCalculate.markStartTimeMs("getDisableCompareDynamicXml", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        oh5.g gVar = this.C;
        boolean zBooleanValue = ((Boolean) ((oh5.n) gVar).getValue()).booleanValue();
        SnsMethodCalculate.markEndTimeMs("getDisableCompareDynamicXml", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        boolean z16 = false;
        boolean z17 = zBooleanValue || (x8.D0(lastModel.getAdXml().adDynamicInfo, currentModel.getAdXml().adDynamicInfo) && x8.D0(lastModel.getAdXml().adDynamicAttr, currentModel.getAdXml().adDynamicAttr));
        String strJ = j();
        StringBuilder sb6 = new StringBuilder("disableCompareDynamicXml is ");
        SnsMethodCalculate.markStartTimeMs("getDisableCompareDynamicXml", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        boolean zBooleanValue2 = ((Boolean) ((oh5.n) gVar).getValue()).booleanValue();
        SnsMethodCalculate.markEndTimeMs("getDisableCompareDynamicXml", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        sb6.append(zBooleanValue2);
        sb6.append(", compareDynamicXmlResult is ");
        sb6.append(z17);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(lastModel.getSnsId(), currentModel.getSnsId()) && z17) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void r(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        super.r(snsInfo);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            kotlinx.coroutines.l.d(x0VarH, kotlinx.coroutines.p1.f293216c.plus(this.f375949t), null, new x(snsInfo, this, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
    }

    public final void y() {
        Float f16;
        Float f17;
        SnsMethodCalculate.markStartTimeMs("adjustRootMargin", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        d3 d3Var = this.f375954y;
        if (d3Var != null) {
            SnsMethodCalculate.markStartTimeMs("getRootViewMarginTop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            f16 = d3Var.f375741m;
            SnsMethodCalculate.markEndTimeMs("getRootViewMarginTop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        } else {
            f16 = null;
        }
        n2 n2Var = this.f375948s;
        ViewGroup viewGroupA = n2Var.a();
        RelativeLayout relativeLayout = viewGroupA instanceof RelativeLayout ? (RelativeLayout) viewGroupA : null;
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        View view = n2Var.f375926a;
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = f16 != null ? (int) f16.floatValue() : bv3.d0.a(10);
            SnsMethodCalculate.markStartTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
            SnsMethodCalculate.markEndTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
            view.requestLayout();
        }
        d3 d3Var2 = this.f375954y;
        if (d3Var2 != null) {
            SnsMethodCalculate.markStartTimeMs("getRootViewMarginBottom", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            f17 = d3Var2.f375742n;
            SnsMethodCalculate.markEndTimeMs("getRootViewMarginBottom", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        } else {
            f17 = null;
        }
        ViewGroup viewGroupA2 = n2Var.a();
        RelativeLayout relativeLayout2 = viewGroupA2 instanceof RelativeLayout ? (RelativeLayout) viewGroupA2 : null;
        ViewGroup.LayoutParams layoutParams2 = relativeLayout2 != null ? relativeLayout2.getLayoutParams() : null;
        if (layoutParams2 != null && (layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = f17 != null ? (int) f17.floatValue() : bv3.d0.a(2);
            SnsMethodCalculate.markStartTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
            SnsMethodCalculate.markEndTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
            view.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("adjustRootMargin", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:314:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x00a3 A[Catch: all -> 0x071f, TRY_LEAVE, TryCatch #12 {all -> 0x071f, blocks: (B:299:0x003f, B:301:0x0051, B:303:0x0055, B:305:0x007a, B:307:0x0082, B:309:0x0086, B:313:0x008f, B:316:0x00a3), top: B:572:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(com.tencent.mm.plugin.sns.storage.SnsInfo r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 1937
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.o0.z(com.tencent.mm.plugin.sns.storage.SnsInfo, boolean):void");
    }
}
