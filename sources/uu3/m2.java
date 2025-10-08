package uu3;

import android.animation.Animator;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pp2.i5;

/* loaded from: classes4.dex */
public final class m2 extends o0 {
    public AdLivingStreamContainer E;
    public com.tencent.mm.plugin.sns.ad.widget.living.v F;
    public final oh5.g G;
    public final oh5.g H;
    public final au3.k I;

    /* renamed from: J */
    public final List f375906J;
    public final z2 K;
    public boolean L;
    public FinderLivingAnimWrapper M;
    public final kotlinx.coroutines.flow.k N;

    static {
        new b1(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(String str, androidx.lifecycle.y yVar, View view, int i16, mt3.a1 mSnsAdStatistic, au3.l lVar, com.tencent.mm.plugin.sns.model.k4 k4Var, n2 dependViews) {
        super(str, yVar, view, i16, mSnsAdStatistic, lVar, k4Var, dependViews);
        kotlin.jvm.internal.o.g(mSnsAdStatistic, "mSnsAdStatistic");
        kotlin.jvm.internal.o.g(dependViews, "dependViews");
        this.G = oh5.h.a(i1.f375837d);
        this.H = oh5.h.a(h1.f375807d);
        this.I = new g1(this);
        this.f375906J = new ArrayList();
        this.K = new z2();
        this.N = new g2(this);
    }

    public static /* synthetic */ void a0(m2 m2Var, boolean z16, boolean z17, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("updateButtonState$default", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        if ((i16 & 2) != 0) {
            z17 = z16;
        }
        m2Var.Z(z16, z17);
        SnsMethodCalculate.markEndTimeMs("updateButtonState$default", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    @Override // uu3.o0
    public void J(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onBindDynamicComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        nr3.o3.f313784a.a(bv3.d0.c(snsInfo), new p1(snsInfo, this));
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            SnsMethodCalculate.markStartTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            kotlinx.coroutines.q0 q0Var = this.f375949t;
            SnsMethodCalculate.markEndTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            kotlinx.coroutines.l.d(x0VarH, f3Var.plus(q0Var), null, new y1(this, snsInfo, null), 2, null);
        }
        d3 d3VarC = C();
        if (d3VarC != null) {
            SnsMethodCalculate.markStartTimeMs("getAdBulletScreenView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            AdBulletScreenView adBulletScreenView = d3VarC.U;
            SnsMethodCalculate.markEndTimeMs("getAdBulletScreenView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            if (adBulletScreenView != null) {
                if (snsInfo.getAdXml().bulletScreenInfo != null) {
                    uq3.c bulletScreenInfo = snsInfo.getAdXml().bulletScreenInfo;
                    kotlin.jvm.internal.o.f(bulletScreenInfo, "bulletScreenInfo");
                    adBulletScreenView.setBulletScreenInfo(bulletScreenInfo);
                    adBulletScreenView.setVisibility(0);
                } else {
                    adBulletScreenView.setVisibility(8);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onBindDynamicComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0412  */
    @Override // uu3.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K(uu3.d3 r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.m2.K(uu3.d3):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N(uq3.q0 r9, java.lang.String r10, boolean r11) {
        /*
            r8 = this;
            java.lang.String r0 = "checkShowLivingAnim"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper.e(r9, r11)
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext"
            java.lang.String r4 = "getHasLivingAnimComponent"
            java.lang.String r5 = "checkShowLivingAnim, isLivingNow="
            r6 = 0
            if (r2 == 0) goto L8d
            uu3.d3 r2 = r8.C()
            if (r2 == 0) goto L26
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r3)
            boolean r2 = r2.R
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r3)
            r7 = 1
            if (r2 != r7) goto L26
            goto L27
        L26:
            r7 = 0
        L27:
            if (r7 == 0) goto L8d
            com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper r2 = r8.M
            if (r2 != 0) goto L51
            uu3.n2 r2 = r8.B()
            android.view.ViewGroup r2 = r2.a()
            r3 = 2131296729(0x7f0901d9, float:1.8211383E38)
            android.view.View r2 = r2.findViewById(r3)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            if (r2 == 0) goto L51
            android.view.View r2 = bv3.y0.g(r2)
            com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper r2 = (com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper) r2
            r8.M = r2
            java.lang.String r2 = r8.k()
            java.lang.String r3 = "inflate livingAnimWrapper"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r6)
        L51:
            java.lang.String r2 = r8.k()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r5)
            r3.append(r11)
            java.lang.String r11 = ", snsId="
            r3.append(r11)
            r3.append(r10)
            java.lang.String r11 = ", isAttached="
            r3.append(r11)
            uu3.n2 r11 = r8.B()
            android.view.ViewGroup r11 = r11.a()
            boolean r11 = r11.isAttachedToWindow()
            r3.append(r11)
            java.lang.String r11 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r6)
            com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper r11 = r8.M
            if (r11 == 0) goto Lca
            uu3.c1 r11 = new uu3.c1
            r11.<init>(r8, r10, r9)
            r8.c(r11)
            goto Lca
        L8d:
            java.lang.String r9 = r8.k()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r5)
            r10.append(r11)
            java.lang.String r11 = ", hasLivingAnimComp="
            r10.append(r11)
            uu3.d3 r11 = r8.C()
            if (r11 == 0) goto Lb1
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r3)
            boolean r11 = r11.R
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r3)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            goto Lb2
        Lb1:
            r11 = r6
        Lb2:
            r10.append(r11)
            java.lang.String r11 = ", showLivingAnim=false, hide"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r9, r10, r6)
            com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper r9 = r8.M
            if (r9 == 0) goto Lca
            r10 = 8
            r9.setVisibility(r10)
        Lca:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.m2.N(uq3.q0, java.lang.String, boolean):void");
    }

    public final void O(SnsInfo snsInfo) {
        ViewGroup viewGroup;
        LivingDescBarLayout livingDescBarLayout;
        com.tencent.mm.plugin.sns.ad.widget.living.j0 j0Var;
        com.tencent.mm.plugin.sns.ad.widget.living.j0 j0Var2;
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        try {
            d3 d3VarC = C();
            if (d3VarC != null) {
                SnsMethodCalculate.markStartTimeMs("getLivingStatusLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                viewGroup = d3VarC.P;
                SnsMethodCalculate.markEndTimeMs("getLivingStatusLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            } else {
                viewGroup = null;
            }
            d3 d3VarC2 = C();
            if (d3VarC2 != null) {
                SnsMethodCalculate.markStartTimeMs("getLivingDescBar", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                livingDescBarLayout = d3VarC2.O;
                SnsMethodCalculate.markEndTimeMs("getLivingDescBar", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            } else {
                livingDescBarLayout = null;
            }
            SnsMethodCalculate.markStartTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$Companion");
            boolean z16 = ((snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adLiveInfo) != null;
            SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$Companion");
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(k(), "--fillLivingViewInfo, shouldShowLivingView=true--", null);
                TimeLineObject timeLine = snsInfo.getTimeLine();
                kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
                if (viewGroup != null && livingDescBarLayout != null) {
                    if (C() != null) {
                        d3 d3VarC3 = C();
                        if (d3VarC3 != null) {
                            SnsMethodCalculate.markStartTimeMs("getLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                            j0Var2 = d3VarC3.S;
                            SnsMethodCalculate.markEndTimeMs("getLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                        } else {
                            j0Var2 = null;
                        }
                        if (j0Var2 == null) {
                            com.tencent.mm.sdk.platformtools.m2.j(k(), "create mLivingStatusController", null);
                            d3 d3VarC4 = C();
                            if (d3VarC4 != null) {
                                com.tencent.mm.plugin.sns.ad.widget.living.j0 j0Var3 = new com.tencent.mm.plugin.sns.ad.widget.living.j0(viewGroup, livingDescBarLayout, new f1(this));
                                SnsMethodCalculate.markStartTimeMs("setLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                                d3VarC4.S = j0Var3;
                                SnsMethodCalculate.markEndTimeMs("setLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                            }
                        }
                    }
                    d3 d3VarC5 = C();
                    if (d3VarC5 != null) {
                        SnsMethodCalculate.markStartTimeMs("getLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                        j0Var = d3VarC5.S;
                        SnsMethodCalculate.markEndTimeMs("getLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                    } else {
                        j0Var = null;
                    }
                    if (j0Var != null) {
                        uq3.q0 q0Var = snsInfo.getAdXml().adLiveInfo;
                        int iC = com.tencent.mm.plugin.sns.ad.widget.living.i0.c(timeLine.Id, q0Var.f375003a);
                        com.tencent.mm.sdk.platformtools.m2.j(k(), "setLiveStatus=" + iC, null);
                        j0Var.g(timeLine.Id, q0Var);
                        j0Var.h(iC);
                        com.tencent.mm.plugin.sns.ad.widget.living.i0.a(timeLine.Id, j0Var);
                        if (!com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(snsInfo)) {
                            com.tencent.mm.sdk.platformtools.m2.j(k(), "doLivingStatusRequest", null);
                            iu3.g.e().c(0, snsInfo);
                        }
                        boolean zF = com.tencent.mm.plugin.sns.ad.widget.living.j0.f(iC);
                        String Id = timeLine.Id;
                        kotlin.jvm.internal.o.f(Id, "Id");
                        N(q0Var, Id, zF);
                    }
                    if (pw3.l0.S(D())) {
                        com.tencent.mm.sdk.platformtools.m2.j(k(), "isAdapterElder, hide livingDescBar", null);
                        livingDescBarLayout.setVisibility(8);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e(k(), "the livingStatusLayout or livingDescBar is null!!", null);
                SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(k(), "fillLivingViewInfo, shouldShowLivingView=false, hide livingViews", null);
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            if (livingDescBarLayout != null) {
                livingDescBarLayout.setVisibility(8);
            }
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.M;
            if (finderLivingAnimWrapper != null) {
                finderLivingAnimWrapper.setVisibility(8);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(k(), "fillLivingViewInfo, exp=" + Log.getStackTraceString(th6), null);
        }
        SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public final com.tencent.mm.plugin.sns.ad.widget.living.v P() {
        SnsMethodCalculate.markStartTimeMs("getAdLivingStreamHelper", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar = this.F;
        SnsMethodCalculate.markEndTimeMs("getAdLivingStreamHelper", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        return vVar;
    }

    public final FinderLivingAnimWrapper Q() {
        SnsMethodCalculate.markStartTimeMs("getLivingAnimWrapper", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        FinderLivingAnimWrapper finderLivingAnimWrapper = this.M;
        SnsMethodCalculate.markEndTimeMs("getLivingAnimWrapper", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        return finderLivingAnimWrapper;
    }

    public final Button R() {
        SnsMethodCalculate.markStartTimeMs("getMActionBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        d3 d3VarC = C();
        Button buttonF = d3VarC != null ? d3VarC.f() : null;
        SnsMethodCalculate.markEndTimeMs("getMActionBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        return buttonF;
    }

    public final ADXml.AdCardActionBtnInfo S() {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("getMActionBtnInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsInfo snsInfo = (SnsInfo) i();
        ADXml.AdCardActionBtnInfo adCardActionBtnInfo = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adCardActionBtnInfo;
        SnsMethodCalculate.markEndTimeMs("getMActionBtnInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        return adCardActionBtnInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean T(com.tencent.mm.plugin.sns.storage.SnsInfo r10) {
        /*
            r9 = this;
            java.lang.String r0 = "isAdLoadBigImage"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "getMIsLoadBigImage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            oh5.g r3 = r9.G
            r4 = r3
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent"
            java.lang.String r6 = "getMIsVideoStyle"
            if (r4 == 0) goto L36
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r5)
            boolean r4 = r9.f375951v
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r5)
            if (r4 != 0) goto L36
            boolean r10 = r10.isDynamicAD()
            if (r10 == 0) goto L36
            r10 = 1
            goto L37
        L36:
            r10 = 0
        L37:
            java.lang.String r4 = r9.j()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "dynamicAd, isVideoStyle="
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r5)
            boolean r8 = r9.f375951v
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r5)
            r7.append(r8)
            java.lang.String r5 = ", isAdLoadBigImage="
            r7.append(r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            r7.append(r3)
            java.lang.String r2 = ", ret="
            r7.append(r2)
            r7.append(r10)
            java.lang.String r2 = r7.toString()
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.m2.T(com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    public final void U(av3.b event, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onVideoEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        kotlin.jvm.internal.o.g(event, "event");
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            SnsMethodCalculate.markStartTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            kotlinx.coroutines.q0 q0Var = this.f375949t;
            SnsMethodCalculate.markEndTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            kotlinx.coroutines.l.d(x0VarH, q0Var, null, new a2(this, event, i16, i17, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public void V() {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        com.tencent.mm.sdk.platformtools.m2.j(j(), "onVideoPlay", null);
        d3 d3VarC = C();
        if (d3VarC != null) {
            SnsMethodCalculate.markStartTimeMs("getAdBulletScreenView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            AdBulletScreenView adBulletScreenView = d3VarC.U;
            SnsMethodCalculate.markEndTimeMs("getAdBulletScreenView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            if (adBulletScreenView != null && adBulletScreenView.getVisibility() == 0) {
                SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
                uq3.c cVar = adBulletScreenView.f153758d;
                if (cVar == null) {
                    SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("AdBulletScreenView", "startAnim", null);
                    adBulletScreenView.f153760f = false;
                    if (!adBulletScreenView.f153761g) {
                        adBulletScreenView.f153761g = true;
                        ov3.f fVar = adBulletScreenView.f153765n;
                        fVar.removeCallbacksAndMessages(null);
                        SnsMethodCalculate.markStartTimeMs("getBulletShootingDelay", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
                        long j16 = cVar.f374859f;
                        SnsMethodCalculate.markEndTimeMs("getBulletShootingDelay", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
                        fVar.sendEmptyMessageDelayed(1, j16);
                    }
                    SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public final void W() {
        SnsMethodCalculate.markStartTimeMs("resetProcessedAnimationList", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        this.L = false;
        for (a1 a1Var : this.f375906J) {
            Iterator it = a1Var.b().iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
            a1Var.e();
        }
        SnsMethodCalculate.markEndTimeMs("resetProcessedAnimationList", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public final void X() {
        SnsMethodCalculate.markStartTimeMs("resetProcessedAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicComponent", "resetProcessedAnimations is called, hasProcessOnVideoEnd " + this.L, null);
        if (this.L) {
            W();
        }
        SnsMethodCalculate.markEndTimeMs("resetProcessedAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public final void Y() {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("updateAddFinderBtnInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        i5 i5Var = (i5) bv4.n0.c(i5.class);
        ADXml.AdCardActionBtnInfo adCardActionBtnInfoS = S();
        String str = (adCardActionBtnInfoS == null || (adClickActionInfo = adCardActionBtnInfoS.clickActionInfo) == null) ? null : adClickActionInfo.finderUsername;
        if (str == null) {
            str = "";
        }
        ((com.tencent.mm.plugin.finder.service.t1) i5Var).ya(str, new l2(this), 4);
        SnsMethodCalculate.markEndTimeMs("updateAddFinderBtnInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public final void Z(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        try {
            if (R() != null) {
                Button buttonR = R();
                if (buttonR != null) {
                    buttonR.setEnabled(z16);
                }
                Button buttonR2 = R();
                if (buttonR2 != null) {
                    p4.f375976a.t(buttonR2, z17);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    public final void b0(String str) {
        Button buttonR;
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("updateNewOrderUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        if (S() != null) {
            ADXml.AdCardActionBtnInfo adCardActionBtnInfoS = S();
            if ((adCardActionBtnInfoS != null ? adCardActionBtnInfoS.clickActionInfo : null) != null) {
                ADXml.AdCardActionBtnInfo adCardActionBtnInfoS2 = S();
                if (((adCardActionBtnInfoS2 == null || (adClickActionInfo = adCardActionBtnInfoS2.clickActionInfo) == null) ? null : adClickActionInfo.f152844m0) != null) {
                    if (kotlin.jvm.internal.o.b("0", str)) {
                        Button buttonR2 = R();
                        if (buttonR2 != null) {
                            ADXml.AdCardActionBtnInfo adCardActionBtnInfoS3 = S();
                            kotlin.jvm.internal.o.d(adCardActionBtnInfoS3);
                            buttonR2.setText(adCardActionBtnInfoS3.btnTitle);
                        }
                        a0(this, true, false, 2, null);
                    } else if (kotlin.jvm.internal.o.b("1", str)) {
                        Button buttonR3 = R();
                        if (buttonR3 != null) {
                            ADXml.AdCardActionBtnInfo adCardActionBtnInfoS4 = S();
                            kotlin.jvm.internal.o.d(adCardActionBtnInfoS4);
                            buttonR3.setText(adCardActionBtnInfoS4.clickActionInfo.f152844m0.f374835i);
                        }
                        a0(this, true, false, 2, null);
                        Button buttonR4 = R();
                        if (buttonR4 != null) {
                            p4.f375976a.t(buttonR4, false);
                        }
                    } else if (kotlin.jvm.internal.o.b("1000", str)) {
                        ADXml.AdCardActionBtnInfo adCardActionBtnInfoS5 = S();
                        if (adCardActionBtnInfoS5 != null && (buttonR = R()) != null) {
                            buttonR.setText(adCardActionBtnInfoS5.clickActionInfo.f152844m0.f374841o);
                        }
                        a0(this, false, false, 2, null);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateNewOrderUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void p(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        kotlin.jvm.internal.o.g(model, "model");
        W();
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        com.tencent.mm.sdk.platformtools.m2.j(j(), "onDetach", null);
        List<a1> list = this.A;
        if (list != null) {
            for (a1 a1Var : list) {
                Iterator it = ((ArrayList) a1Var.b()).iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).cancel();
                }
                a1Var.e();
            }
        }
        n2 n2Var = this.f375948s;
        n2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getDynamicViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getDynamicViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        FrameLayout frameLayout = n2Var.f375936k;
        kotlin.jvm.internal.o.f(frameLayout, "<get-dynamicViewContainer>(...)");
        L(frameLayout);
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:401|(2:403|(2:582|583)(3:407|(1:409)(1:410)|(5:412|(1:414)|415|(10:417|784|418|(1:420)(1:421)|422|(1:424)|428|(1:435)(1:434)|(3:437|(1:444)(1:443)|(4:446|783|447|(3:449|450|(6:452|(3:455|(1:461)|462)(1:454)|463|(1:465)(1:466)|467|(1:469))(2:470|(3:473|(1:477)|478)(1:472))))(3:482|(1:489)(1:488)|(1:491)(3:492|(1:499)(1:498)|(1:501)(3:502|(1:509)(1:508)|(7:511|(1:513)(1:514)|515|(1:520)(1:519)|521|(1:526)(1:525)|(7:530|(1:532)(1:533)|534|(1:536)(1:537)|538|(1:545)(1:544)|546))(3:547|(1:549)(1:550)|(2:572|(3:575|(1:577)(1:578)|579))(5:555|(1:557)(1:558)|(1:560)(1:561)|562|(3:567|(1:569)(1:570)|571)))))))(1:580)|581)(0)|583)(0)))(1:584)|585|(1:596)(51:587|(1:592)(1:591)|593|(1:595)|(4:599|(1:601)(1:602)|603|(1:606))|607|776|608|609|(2:611|(3:613|(1:615)(1:616)|617))|618|(1:620)(1:621)|(1:623)(1:624)|625|626|(2:628|(3:630|(1:632)(1:633)|634))|635|(1:637)(1:638)|(1:640)(1:641)|645|(1:647)(1:648)|649|(1:651)(1:652)|653|(1:656)|657|(6:659|(3:661|(1:663)(1:664)|(1:666))|667|(1:669)|670|(1:672)(1:673))(2:674|(1:676))|677|(1:679)|680|775|681|(1:683)(1:684)|685|(1:687)(1:688)|(1:690)(1:691)|692|(15:694|(7:698|699|(3:701|(1:703)(1:704)|(1:709))|710|(2:712|(1:714))|715|(1:717))|718|726|781|727|(1:729)(1:730)|731|(1:733)(3:734|(1:741)(1:740)|742)|779|(2:744|(3:746|747|748)(4:749|759|(6:761|(1:763)(1:764)|(1:766)(1:767)|768|(1:770)|771)|772))(2:750|(1:752))|778|759|(0)|772)(2:719|(1:721))|725|726|781|727|(0)(0)|731|(0)(0)|779|(0)(0)|778|759|(0)|772)|597|(0)|607|776|608|609|(0)|618|(0)(0)|(0)(0)|625|626|(0)|635|(0)(0)|(0)(0)|645|(0)(0)|649|(0)(0)|653|(0)|657|(0)(0)|677|(0)|680|775|681|(0)(0)|685|(0)(0)|(0)(0)|692|(0)(0)|725|726|781|727|(0)(0)|731|(0)(0)|779|(0)(0)|778|759|(0)|772) */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x03e4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x03e5, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(j(), "fillSelectButtons, exp=" + android.util.Log.getStackTraceString(r0), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:723:0x05e1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:724:0x05e2, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n(k(), r0, "fillRollViewInfo Error", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:754:0x0697, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:756:0x0699, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:757:0x069a, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:758:0x069b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n(j(), r0, "fillPromotionalBar Error", new java.lang.Object[0]);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:582:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0369 A[Catch: all -> 0x03e4, TRY_ENTER, TryCatch #1 {all -> 0x03e4, blocks: (B:608:0x0361, B:611:0x0369, B:613:0x0373, B:615:0x037d, B:617:0x0381, B:618:0x0384, B:620:0x038a, B:625:0x03a2, B:628:0x03aa, B:630:0x03b4, B:632:0x03be, B:634:0x03c2, B:635:0x03c5, B:637:0x03cb, B:641:0x03d8, B:624:0x0397), top: B:776:0x0361 }] */
    /* JADX WARN: Removed duplicated region for block: B:620:0x038a A[Catch: all -> 0x03e4, TryCatch #1 {all -> 0x03e4, blocks: (B:608:0x0361, B:611:0x0369, B:613:0x0373, B:615:0x037d, B:617:0x0381, B:618:0x0384, B:620:0x038a, B:625:0x03a2, B:628:0x03aa, B:630:0x03b4, B:632:0x03be, B:634:0x03c2, B:635:0x03c5, B:637:0x03cb, B:641:0x03d8, B:624:0x0397), top: B:776:0x0361 }] */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0397 A[Catch: all -> 0x03e4, TryCatch #1 {all -> 0x03e4, blocks: (B:608:0x0361, B:611:0x0369, B:613:0x0373, B:615:0x037d, B:617:0x0381, B:618:0x0384, B:620:0x038a, B:625:0x03a2, B:628:0x03aa, B:630:0x03b4, B:632:0x03be, B:634:0x03c2, B:635:0x03c5, B:637:0x03cb, B:641:0x03d8, B:624:0x0397), top: B:776:0x0361 }] */
    /* JADX WARN: Removed duplicated region for block: B:628:0x03aa A[Catch: all -> 0x03e4, TRY_ENTER, TryCatch #1 {all -> 0x03e4, blocks: (B:608:0x0361, B:611:0x0369, B:613:0x0373, B:615:0x037d, B:617:0x0381, B:618:0x0384, B:620:0x038a, B:625:0x03a2, B:628:0x03aa, B:630:0x03b4, B:632:0x03be, B:634:0x03c2, B:635:0x03c5, B:637:0x03cb, B:641:0x03d8, B:624:0x0397), top: B:776:0x0361 }] */
    /* JADX WARN: Removed duplicated region for block: B:637:0x03cb A[Catch: all -> 0x03e4, TryCatch #1 {all -> 0x03e4, blocks: (B:608:0x0361, B:611:0x0369, B:613:0x0373, B:615:0x037d, B:617:0x0381, B:618:0x0384, B:620:0x038a, B:625:0x03a2, B:628:0x03aa, B:630:0x03b4, B:632:0x03be, B:634:0x03c2, B:635:0x03c5, B:637:0x03cb, B:641:0x03d8, B:624:0x0397), top: B:776:0x0361 }] */
    /* JADX WARN: Removed duplicated region for block: B:638:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x03d8 A[Catch: all -> 0x03e4, TRY_LEAVE, TryCatch #1 {all -> 0x03e4, blocks: (B:608:0x0361, B:611:0x0369, B:613:0x0373, B:615:0x037d, B:617:0x0381, B:618:0x0384, B:620:0x038a, B:625:0x03a2, B:628:0x03aa, B:630:0x03b4, B:632:0x03be, B:634:0x03c2, B:635:0x03c5, B:637:0x03cb, B:641:0x03d8, B:624:0x0397), top: B:776:0x0361 }] */
    /* JADX WARN: Removed duplicated region for block: B:647:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x051b A[Catch: all -> 0x05e1, TryCatch #0 {all -> 0x05e1, blocks: (B:681:0x0515, B:683:0x051b, B:685:0x0528, B:687:0x0534, B:692:0x053e, B:694:0x0543, B:698:0x054f, B:701:0x055f, B:703:0x0565, B:706:0x0571, B:709:0x0578, B:710:0x0588, B:712:0x058e, B:714:0x0598, B:715:0x05ae, B:717:0x05b8, B:718:0x05c8, B:719:0x05d6, B:721:0x05db), top: B:775:0x0515 }] */
    /* JADX WARN: Removed duplicated region for block: B:684:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x0534 A[Catch: all -> 0x05e1, TryCatch #0 {all -> 0x05e1, blocks: (B:681:0x0515, B:683:0x051b, B:685:0x0528, B:687:0x0534, B:692:0x053e, B:694:0x0543, B:698:0x054f, B:701:0x055f, B:703:0x0565, B:706:0x0571, B:709:0x0578, B:710:0x0588, B:712:0x058e, B:714:0x0598, B:715:0x05ae, B:717:0x05b8, B:718:0x05c8, B:719:0x05d6, B:721:0x05db), top: B:775:0x0515 }] */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0543 A[Catch: all -> 0x05e1, TryCatch #0 {all -> 0x05e1, blocks: (B:681:0x0515, B:683:0x051b, B:685:0x0528, B:687:0x0534, B:692:0x053e, B:694:0x0543, B:698:0x054f, B:701:0x055f, B:703:0x0565, B:706:0x0571, B:709:0x0578, B:710:0x0588, B:712:0x058e, B:714:0x0598, B:715:0x05ae, B:717:0x05b8, B:718:0x05c8, B:719:0x05d6, B:721:0x05db), top: B:775:0x0515 }] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x05d6 A[Catch: all -> 0x05e1, TryCatch #0 {all -> 0x05e1, blocks: (B:681:0x0515, B:683:0x051b, B:685:0x0528, B:687:0x0534, B:692:0x053e, B:694:0x0543, B:698:0x054f, B:701:0x055f, B:703:0x0565, B:706:0x0571, B:709:0x0578, B:710:0x0588, B:712:0x058e, B:714:0x0598, B:715:0x05ae, B:717:0x05b8, B:718:0x05c8, B:719:0x05d6, B:721:0x05db), top: B:775:0x0515 }] */
    /* JADX WARN: Removed duplicated region for block: B:729:0x060c A[Catch: all -> 0x0699, TryCatch #3 {all -> 0x0699, blocks: (B:727:0x0606, B:729:0x060c, B:731:0x0618, B:733:0x062d, B:744:0x0653, B:746:0x065b, B:734:0x0632, B:736:0x063a, B:738:0x0644, B:742:0x064e), top: B:781:0x0606 }] */
    /* JADX WARN: Removed duplicated region for block: B:730:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x062d A[Catch: all -> 0x0699, TryCatch #3 {all -> 0x0699, blocks: (B:727:0x0606, B:729:0x060c, B:731:0x0618, B:733:0x062d, B:744:0x0653, B:746:0x065b, B:734:0x0632, B:736:0x063a, B:738:0x0644, B:742:0x064e), top: B:781:0x0606 }] */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0632 A[Catch: all -> 0x0699, TryCatch #3 {all -> 0x0699, blocks: (B:727:0x0606, B:729:0x060c, B:731:0x0618, B:733:0x062d, B:744:0x0653, B:746:0x065b, B:734:0x0632, B:736:0x063a, B:738:0x0644, B:742:0x064e), top: B:781:0x0606 }] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0653 A[Catch: all -> 0x0699, TryCatch #3 {all -> 0x0699, blocks: (B:727:0x0606, B:729:0x060c, B:731:0x0618, B:733:0x062d, B:744:0x0653, B:746:0x065b, B:734:0x0632, B:736:0x063a, B:738:0x0644, B:742:0x064e), top: B:781:0x0606 }] */
    /* JADX WARN: Removed duplicated region for block: B:750:0x068b A[Catch: all -> 0x0697, TryCatch #2 {all -> 0x0697, blocks: (B:748:0x0660, B:750:0x068b, B:752:0x0691), top: B:779:0x0651 }] */
    /* JADX WARN: Removed duplicated region for block: B:761:0x06b8  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.m2.q(java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        super.u((SnsInfo) obj);
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
    }
}
