package su3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import org.libpag.PAGFile;
import uq3.g1;
import uq3.i1;

/* loaded from: classes4.dex */
public final class s0 {
    public int A;
    public AnimatorSet B;
    public final l0 C;
    public final m0 D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f359132a;

    /* renamed from: b, reason: collision with root package name */
    public final int f359133b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f359134c;

    /* renamed from: d, reason: collision with root package name */
    public final View f359135d;

    /* renamed from: e, reason: collision with root package name */
    public final au3.n f359136e;

    /* renamed from: f, reason: collision with root package name */
    public final AdSlideRecyclerView f359137f;

    /* renamed from: g, reason: collision with root package name */
    public final vv3.h f359138g;

    /* renamed from: h, reason: collision with root package name */
    public View f359139h;

    /* renamed from: i, reason: collision with root package name */
    public FrameLayout f359140i;

    /* renamed from: j, reason: collision with root package name */
    public FrameLayout f359141j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f359142k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f359143l;

    /* renamed from: m, reason: collision with root package name */
    public SnsInfo f359144m;

    /* renamed from: n, reason: collision with root package name */
    public uq3.w0 f359145n;

    /* renamed from: o, reason: collision with root package name */
    public MMPAGView f359146o;

    /* renamed from: p, reason: collision with root package name */
    public int f359147p;

    /* renamed from: q, reason: collision with root package name */
    public int f359148q;

    /* renamed from: r, reason: collision with root package name */
    public float f359149r;

    /* renamed from: s, reason: collision with root package name */
    public float f359150s;

    /* renamed from: t, reason: collision with root package name */
    public kotlinx.coroutines.x0 f359151t;

    /* renamed from: u, reason: collision with root package name */
    public final i2 f359152u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f359153v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f359154w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f359155x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f359156y;

    /* renamed from: z, reason: collision with root package name */
    public t f359157z;

    public s0(Context mContext, int i16, ViewGroup mRecycleViewContainer, View mItemRootView, au3.n nVar, AdSlideRecyclerView adSlideRecyclerView, vv3.h hVar) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mRecycleViewContainer, "mRecycleViewContainer");
        kotlin.jvm.internal.o.g(mItemRootView, "mItemRootView");
        this.f359132a = mContext;
        this.f359133b = i16;
        this.f359134c = mRecycleViewContainer;
        this.f359135d = mItemRootView;
        this.f359136e = nVar;
        this.f359137f = adSlideRecyclerView;
        this.f359138g = hVar;
        this.f359152u = h3.a(0);
        this.A = -1;
        this.C = new l0(this);
        this.D = new m0(this);
    }

    public static final void a(s0 s0Var, int i16) {
        ADXml adXml;
        uq3.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("access$bindCurrentProductViewDataAndDoAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("bindCurrentProductViewDataAndDoAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        try {
        } catch (Throwable th6) {
            pw3.p.c("SlideFullCardBreakFrameUICtrlbindCurrentProductViewDataAndDoAnimation", th6);
        }
        if (s0Var.A == i16) {
            SnsMethodCalculate.markEndTimeMs("bindCurrentProductViewDataAndDoAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        } else {
            s0Var.A = i16;
            SnsInfo snsInfo = s0Var.f359144m;
            uq3.w0 w0Var = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (x0Var = adXml.adSliderFullCardInfo) == null) ? null : x0Var.f375057e;
            if (w0Var == null) {
                SnsMethodCalculate.markEndTimeMs("bindCurrentProductViewDataAndDoAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            } else {
                t tVar = s0Var.f359157z;
                if (tVar != null) {
                    tVar.m();
                }
                t tVar2 = s0Var.f359157z;
                if (tVar2 != null) {
                    tVar2.l(i16);
                }
                if (i16 == 0) {
                    if (w0Var.a()) {
                        if (s0Var.f359154w) {
                            m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is 0, has pag and finish, doEnterOrExitAnim", null);
                            FrameLayout frameLayout = s0Var.f359140i;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            t tVar3 = s0Var.f359157z;
                            if (tVar3 != null) {
                                tVar3.y(1.0f);
                            }
                            t tVar4 = s0Var.f359157z;
                            if (tVar4 != null) {
                                tVar4.o(true);
                            }
                        } else {
                            m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is 0, has pag but pag is not finish, hide product comp", null);
                            t tVar5 = s0Var.f359157z;
                            if (tVar5 != null) {
                                tVar5.y(0.0f);
                            }
                        }
                    } else if (s0Var.f359155x) {
                        m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is 0, no pag, doEnterOrExitAnim", null);
                        t tVar6 = s0Var.f359157z;
                        if (tVar6 != null) {
                            tVar6.y(1.0f);
                        }
                        t tVar7 = s0Var.f359157z;
                        if (tVar7 != null) {
                            tVar7.o(true);
                        }
                    } else {
                        m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is 0, no pag, initNoPAGStatus", null);
                        s0Var.f359155x = true;
                        t tVar8 = s0Var.f359157z;
                        if (tVar8 != null) {
                            tVar8.y(1.0f);
                        }
                        t tVar9 = s0Var.f359157z;
                        if (tVar9 != null) {
                            tVar9.x(0);
                        }
                    }
                } else if (!w0Var.a()) {
                    m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is " + i16 + ", no pag, doEnterOrExitAnim", null);
                    t tVar10 = s0Var.f359157z;
                    if (tVar10 != null) {
                        tVar10.y(1.0f);
                    }
                    t tVar11 = s0Var.f359157z;
                    if (tVar11 != null) {
                        tVar11.o(true);
                    }
                } else if (s0Var.f359154w) {
                    m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is " + i16 + ", has pag and finish, doEnterOrExitAnim", null);
                    FrameLayout frameLayout2 = s0Var.f359140i;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                    t tVar12 = s0Var.f359157z;
                    if (tVar12 != null) {
                        tVar12.y(1.0f);
                    }
                    t tVar13 = s0Var.f359157z;
                    if (tVar13 != null) {
                        tVar13.o(true);
                    }
                } else {
                    m2.j("SlideFullCardBreakFrameUICtrl", "bindCurrentProductViewDataAndDoAnimation, index is " + i16 + ", has pag but pag is not finish, doPAGInterruptAnim", null);
                    s0Var.f359154w = true;
                    s0Var.i();
                    MMPAGView mMPAGView = s0Var.f359146o;
                    if (mMPAGView != null) {
                        mMPAGView.post(new e0(mMPAGView));
                    }
                }
                SnsMethodCalculate.markEndTimeMs("bindCurrentProductViewDataAndDoAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$bindCurrentProductViewDataAndDoAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
    }

    public static final void b(s0 s0Var, int i16) {
        Long lC;
        ADXml adXml;
        uq3.x0 x0Var;
        uq3.w0 w0Var;
        List listC;
        SnsMethodCalculate.markStartTimeMs("access$doStatusTwoAnimNoPAGExt", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doStatusTwoAnimNoPAGExt", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        m2.j("SlideFullCardBreakFrameUICtrl", "doStatusTwoAnimNoPAGExt, index is " + i16 + ", mNoPAGStatusTwoAnimReset is " + s0Var.f359156y, null);
        if (!s0Var.f359156y) {
            s0Var.f359156y = true;
            t tVar = s0Var.f359157z;
            if (tVar != null) {
                SnsMethodCalculate.markStartTimeMs("doStatusTwoAnimNoPAG", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                SnsInfo snsInfo = tVar.f359174p;
                i1 i1Var = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (x0Var = adXml.adSliderFullCardInfo) == null || (w0Var = x0Var.f375057e) == null || (listC = w0Var.c()) == null) ? null : (i1) listC.get(i16);
                q3 q3Var = tVar.C;
                q3Var.removeCallbacksAndMessages(null);
                q3Var.postDelayed(new n(tVar), (i1Var == null || (lC = i1Var.c()) == null) ? 1500L : lC.longValue());
                SnsMethodCalculate.markEndTimeMs("doStatusTwoAnimNoPAG", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("doStatusTwoAnimNoPAGExt", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        SnsMethodCalculate.markEndTimeMs("access$doStatusTwoAnimNoPAGExt", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
    }

    public static final /* synthetic */ t c(s0 s0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdSlideProductItemViewLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        t tVar = s0Var.f359157z;
        SnsMethodCalculate.markEndTimeMs("access$getMAdSlideProductItemViewLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return tVar;
    }

    public static final /* synthetic */ ImageView d(s0 s0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMPagThumb$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        ImageView imageView = s0Var.f359142k;
        SnsMethodCalculate.markEndTimeMs("access$getMPagThumb$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return imageView;
    }

    public static final /* synthetic */ FrameLayout e(s0 s0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMPagWholeContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        FrameLayout frameLayout = s0Var.f359140i;
        SnsMethodCalculate.markEndTimeMs("access$getMPagWholeContainer$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return frameLayout;
    }

    public static final /* synthetic */ i2 f(s0 s0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMPreDrawFinishFlow$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        i2 i2Var = s0Var.f359152u;
        SnsMethodCalculate.markEndTimeMs("access$getMPreDrawFinishFlow$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return i2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #0 {all -> 0x00b6, blocks: (B:3:0x0011, B:10:0x002b, B:12:0x0031, B:18:0x004b, B:20:0x004f, B:23:0x0054, B:25:0x0058, B:27:0x005c, B:32:0x0067, B:34:0x007d, B:36:0x0084, B:38:0x008d, B:39:0x0099, B:35:0x0081, B:40:0x00ad, B:41:0x00b2, B:14:0x003c, B:16:0x0042), top: B:47:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean g(su3.s0 r11) {
        /*
            java.lang.String r0 = "access$pagPlaying"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r11.getClass()
            java.lang.String r2 = "pagPlaying"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            r3 = 0
            qy1.d r4 = qy1.d.g()     // Catch: java.lang.Throwable -> Lb6
            com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch r5 = new com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch     // Catch: java.lang.Throwable -> Lb6
            r5.<init>()     // Catch: java.lang.Throwable -> Lb6
            int r4 = r4.c(r5)     // Catch: java.lang.Throwable -> Lb6
            r5 = 1
            if (r4 != r5) goto L23
            r4 = r5
            goto L24
        L23:
            r4 = r3
        L24:
            java.lang.String r6 = "PAGFile Load failed"
            java.lang.String r7 = "SlideFullCardBreakFrameUICtrl"
            r8 = 0
            if (r4 == 0) goto L3c
            com.tencent.mm.rfx.RfxPagFile r9 = r11.m()     // Catch: java.lang.Throwable -> Lb6
            if (r9 != 0) goto L39
            com.tencent.mm.sdk.platformtools.m2.e(r7, r6, r8)     // Catch: java.lang.Throwable -> Lb6
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> Lb6
            goto Lbf
        L39:
            r6 = r9
            r9 = r8
            goto L4b
        L3c:
            org.libpag.PAGFile r9 = r11.l()     // Catch: java.lang.Throwable -> Lb6
            if (r9 != 0) goto L4a
            com.tencent.mm.sdk.platformtools.m2.e(r7, r6, r8)     // Catch: java.lang.Throwable -> Lb6
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> Lb6
            goto Lbf
        L4a:
            r6 = r8
        L4b:
            int r10 = r11.f359147p     // Catch: java.lang.Throwable -> Lb6
            if (r10 <= 0) goto Lb2
            int r10 = r11.f359148q     // Catch: java.lang.Throwable -> Lb6
            if (r10 > 0) goto L54
            goto Lb2
        L54:
            com.tencent.mm.view.MMPAGView r10 = r11.f359146o     // Catch: java.lang.Throwable -> Lb6
            if (r10 != 0) goto Lad
            android.widget.FrameLayout r10 = r11.f359141j     // Catch: java.lang.Throwable -> Lb6
            if (r10 == 0) goto L64
            int r10 = r10.getChildCount()     // Catch: java.lang.Throwable -> Lb6
            if (r10 != 0) goto L64
            r10 = r5
            goto L65
        L64:
            r10 = r3
        L65:
            if (r10 == 0) goto Lad
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r8)     // Catch: java.lang.Throwable -> Lb6
            com.tencent.mm.view.MMPAGView r7 = new com.tencent.mm.view.MMPAGView     // Catch: java.lang.Throwable -> Lb6
            android.content.Context r8 = r11.f359132a     // Catch: java.lang.Throwable -> Lb6
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lb6
            r7.o(r4)     // Catch: java.lang.Throwable -> Lb6
            r7.setRepeatCount(r5)     // Catch: java.lang.Throwable -> Lb6
            r8 = 3
            r7.setScaleMode(r8)     // Catch: java.lang.Throwable -> Lb6
            if (r4 == 0) goto L81
            r7.setComposition(r6)     // Catch: java.lang.Throwable -> Lb6
            goto L84
        L81:
            r7.setComposition(r9)     // Catch: java.lang.Throwable -> Lb6
        L84:
            su3.m0 r4 = r11.D     // Catch: java.lang.Throwable -> Lb6
            r7.a(r4)     // Catch: java.lang.Throwable -> Lb6
            android.widget.FrameLayout r4 = r11.f359141j     // Catch: java.lang.Throwable -> Lb6
            if (r4 == 0) goto L99
            android.view.ViewGroup$LayoutParams r6 = new android.view.ViewGroup$LayoutParams     // Catch: java.lang.Throwable -> Lb6
            int r8 = r11.f359147p     // Catch: java.lang.Throwable -> Lb6
            int r9 = r11.f359148q     // Catch: java.lang.Throwable -> Lb6
            r6.<init>(r8, r9)     // Catch: java.lang.Throwable -> Lb6
            r4.addView(r7, r6)     // Catch: java.lang.Throwable -> Lb6
        L99:
            float r4 = r11.f359149r     // Catch: java.lang.Throwable -> Lb6
            r7.setTranslationX(r4)     // Catch: java.lang.Throwable -> Lb6
            float r4 = r11.f359150s     // Catch: java.lang.Throwable -> Lb6
            r7.setTranslationY(r4)     // Catch: java.lang.Throwable -> Lb6
            r11.f359146o = r7     // Catch: java.lang.Throwable -> Lb6
            su3.p0 r11 = new su3.p0     // Catch: java.lang.Throwable -> Lb6
            r11.<init>(r7)     // Catch: java.lang.Throwable -> Lb6
            r7.post(r11)     // Catch: java.lang.Throwable -> Lb6
        Lad:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> Lb6
            r3 = r5
            goto Lbf
        Lb2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> Lb6
            goto Lbf
        Lb6:
            r11 = move-exception
            java.lang.String r4 = "SlideFullCardBreakFrameUICtrl_pagPlaying"
            pw3.p.c(r4, r11)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        Lbf:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.s0.g(su3.s0):boolean");
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("calcProductCompBreakFrameLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        if (!this.f359143l) {
            this.f359143l = true;
            ViewTreeObserver viewTreeObserver = this.f359134c.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnPreDrawListener(new f0(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("calcProductCompBreakFrameLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("doPAGInterruptAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        FrameLayout frameLayout = this.f359140i;
        if (frameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("doPAGInterruptAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            return;
        }
        kotlin.jvm.internal.o.d(frameLayout);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.52f, 0.0f, 0.74f, 0.04f));
        objectAnimatorOfFloat.setDuration(150L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.B = animatorSet;
        animatorSet.addListener(new g0(this));
        AnimatorSet animatorSet2 = this.B;
        if (animatorSet2 != null) {
            animatorSet2.play(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet3 = this.B;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        SnsMethodCalculate.markEndTimeMs("doPAGInterruptAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
    }

    public final Context j() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return this.f359132a;
    }

    public final ViewGroup k() {
        SnsMethodCalculate.markStartTimeMs("getMRecycleViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        SnsMethodCalculate.markEndTimeMs("getMRecycleViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return this.f359134c;
    }

    public final PAGFile l() {
        g1 g1VarB;
        String strB;
        g1 g1VarB2;
        SnsMethodCalculate.markStartTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        uq3.w0 w0Var = this.f359145n;
        if (w0Var == null || (g1VarB = w0Var.b()) == null || (strB = g1VarB.b()) == null) {
            SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            return null;
        }
        uq3.w0 w0Var2 = this.f359145n;
        if (w0Var2 != null && (g1VarB2 = w0Var2.b()) != null) {
            SnsMethodCalculate.markStartTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
            String str = g1VarB2.f374917b;
            SnsMethodCalculate.markEndTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
            if (str != null) {
                String strB2 = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.b(strB, str);
                if (!(strB2 == null || strB2.length() == 0)) {
                    PAGFile pAGFileLoad = PAGFile.Load(com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.e(strB2));
                    SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
                    return pAGFileLoad;
                }
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.a(strB);
                this.f359154w = true;
                i();
                m2.e("SlideFullCardBreakFrameUICtrl", "getValidPAGFile, pagFilePath is isNullOrEmpty", null);
                SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
                return null;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return null;
    }

    public final RfxPagFile m() {
        g1 g1VarB;
        String strB;
        g1 g1VarB2;
        SnsMethodCalculate.markStartTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        uq3.w0 w0Var = this.f359145n;
        if (w0Var == null || (g1VarB = w0Var.b()) == null || (strB = g1VarB.b()) == null) {
            SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            return null;
        }
        uq3.w0 w0Var2 = this.f359145n;
        if (w0Var2 != null && (g1VarB2 = w0Var2.b()) != null) {
            SnsMethodCalculate.markStartTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
            String str = g1VarB2.f374917b;
            SnsMethodCalculate.markEndTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
            if (str != null) {
                String strB2 = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.b(strB, str);
                if (!(strB2 == null || strB2.length() == 0)) {
                    RfxPagFile rfxPagFileLoad = RfxPagFile.Load(com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.e(strB2));
                    SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
                    return rfxPagFileLoad;
                }
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.a(strB);
                this.f359154w = true;
                i();
                m2.e("SlideFullCardBreakFrameUICtrl", "getValidPAGFile, pagFilePath is isNullOrEmpty", null);
                SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
                return null;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        return null;
    }

    public final void n() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        kotlinx.coroutines.x0 x0Var = this.f359151t;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.A = -1;
        this.f359153v = false;
        this.f359154w = false;
        this.f359155x = false;
        this.f359156y = false;
        this.f359143l = false;
        FrameLayout frameLayout = this.f359141j;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        t tVar = this.f359157z;
        if (tVar != null) {
            SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            tVar.m();
            tVar.C.removeCallbacksAndMessages(null);
            AdSlideRecyclerView adSlideRecyclerView = tVar.f359161c;
            c2 adapter = adSlideRecyclerView != null ? adSlideRecyclerView.getAdapter() : null;
            x0 x0Var2 = adapter instanceof x0 ? (x0) adapter : null;
            if (x0Var2 != null) {
                SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                x0Var2.f359209q = false;
                SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            }
            tVar.B = false;
            tVar.f359158J = false;
            View view = tVar.f359173o;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroup = tVar.f359170l;
            if (viewGroup != null) {
                viewGroup.setAlpha(0.0f);
            }
            AdAppCompatTextView adAppCompatTextView = tVar.f359169k;
            if (adAppCompatTextView != null) {
                adAppCompatTextView.setTranslationX(0.0f);
            }
            if (adAppCompatTextView != null) {
                adAppCompatTextView.setAlpha(1.0f);
            }
            ImageView imageView = tVar.f359167i;
            if (imageView != null) {
                imageView.setTranslationX(0.0f);
            }
            ImageView imageView2 = tVar.f359168j;
            if (imageView2 != null) {
                imageView2.setTranslationX(0.0f);
            }
            ImageView imageView3 = tVar.f359167i;
            if (imageView3 != null) {
                imageView3.setAlpha(1.0f);
            }
            ImageView imageView4 = tVar.f359168j;
            if (imageView4 != null) {
                imageView4.setAlpha(1.0f);
            }
            ImageView imageView5 = tVar.f359167i;
            if (imageView5 != null) {
                imageView5.setImageDrawable(null);
            }
            ImageView imageView6 = tVar.f359168j;
            if (imageView6 != null) {
                imageView6.setImageDrawable(null);
            }
            ImageView imageView7 = tVar.f359167i;
            if (imageView7 != null) {
                imageView7.setTag(R.id.n1z, "");
            }
            ImageView imageView8 = tVar.f359168j;
            if (imageView8 != null) {
                imageView8.setTag(R.id.n1z, "");
            }
            SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        }
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        MMPAGView mMPAGView = this.f359146o;
        this.f359146o = null;
        if (mMPAGView != null) {
            mMPAGView.j(this.C);
        }
        if (mMPAGView != null) {
            mMPAGView.i(this.D);
        }
        if (mMPAGView != null) {
            mMPAGView.post(new r0(mMPAGView));
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
    }
}
