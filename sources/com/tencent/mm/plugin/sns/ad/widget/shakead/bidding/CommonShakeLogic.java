package com.tencent.mm.plugin.sns.ad.widget.shakead.bidding;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.f;
import androidx.lifecycle.o;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.repairer.config.ad.RepairerConfigCommonShake;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import iw1.c0;
import iw1.e0;
import kotlin.Metadata;
import pw3.l0;
import v55.c1;
import wv3.l;
import wv3.m;
import xr3.d;
import xv3.a;
import xv3.b;
import xv3.c;
import xv3.e;
import xv3.g;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0011B1\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/shakead/bidding/CommonShakeLogic;", "Landroidx/lifecycle/x;", "Lcom/tencent/mm/plugin/sns/ui/x4;", "Lxr3/d;", "Lwv3/l;", "Landroid/content/Context;", "mContext", "Landroid/widget/FrameLayout;", "mShakeViewContainer", "Landroid/view/View;", "mAdRootView", "", "mSource", "Lxv3/e;", "mOnShakeListener", "<init>", "(Landroid/content/Context;Landroid/widget/FrameLayout;Landroid/view/View;ILxv3/e;)V", "xv3/b", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CommonShakeLogic implements x, x4, d, l {

    /* renamed from: d */
    public final Context f154070d;

    /* renamed from: e */
    public final FrameLayout f154071e;

    /* renamed from: f */
    public final View f154072f;

    /* renamed from: g */
    public final int f154073g;

    /* renamed from: h */
    public final e f154074h;

    /* renamed from: i */
    public CommonShakeView f154075i;

    /* renamed from: m */
    public boolean f154076m;

    /* renamed from: n */
    public boolean f154077n;

    /* renamed from: o */
    public boolean f154078o;

    /* renamed from: p */
    public boolean f154079p;

    /* renamed from: q */
    public a f154080q;

    /* renamed from: r */
    public SnsInfo f154081r;

    /* renamed from: s */
    public int f154082s;

    /* renamed from: t */
    public boolean f154083t;

    /* renamed from: u */
    public boolean f154084u;

    /* renamed from: v */
    public boolean f154085v;

    /* renamed from: w */
    public final g f154086w;

    /* renamed from: x */
    public final xv3.d f154087x;

    /* renamed from: y */
    public AdAddStateListener f154088y;

    static {
        new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonShakeLogic(Context mContext, FrameLayout mShakeViewContainer, View mAdRootView, int i16, e eVar) {
        o lifecycle;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mShakeViewContainer, "mShakeViewContainer");
        kotlin.jvm.internal.o.g(mAdRootView, "mAdRootView");
        this.f154070d = mContext;
        this.f154071e = mShakeViewContainer;
        this.f154072f = mAdRootView;
        this.f154073g = i16;
        this.f154074h = eVar;
        this.f154086w = new g(mContext, new c(this));
        this.f154087x = new xv3.d(this, Looper.getMainLooper());
        SnsMethodCalculate.markStartTimeMs("initLifeCycleListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        boolean z16 = mContext instanceof y;
        y yVar = z16 ? (y) mContext : null;
        if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
            lifecycle.a(new f() { // from class: com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1
                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onCreate(y owner) {
                    SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                    kotlin.jvm.internal.o.g(owner, "owner");
                    SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                }

                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(y owner) {
                    SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                    kotlin.jvm.internal.o.g(owner, "owner");
                    SnsMethodCalculate.markStartTimeMs("access$onActivityDestroy", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    CommonShakeLogic commonShakeLogic = this.f154089d;
                    commonShakeLogic.getClass();
                    SnsMethodCalculate.markStartTimeMs("onActivityDestroy", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    m2.j("CommonShakeLogic", "onActivityDestroy, hash=" + commonShakeLogic.hashCode(), null);
                    commonShakeLogic.f154076m = false;
                    commonShakeLogic.b();
                    SnsMethodCalculate.markStartTimeMs("deadAdAddStateListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    AdAddStateListener adAddStateListener = commonShakeLogic.f154088y;
                    if (adAddStateListener != null) {
                        adAddStateListener.dead();
                    }
                    SnsMethodCalculate.markEndTimeMs("deadAdAddStateListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    commonShakeLogic.a();
                    commonShakeLogic.f154083t = false;
                    commonShakeLogic.f154084u = false;
                    SnsMethodCalculate.markEndTimeMs("onActivityDestroy", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("access$onActivityDestroy", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                }

                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onPause(y owner) {
                    SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                    kotlin.jvm.internal.o.g(owner, "owner");
                    SnsMethodCalculate.markStartTimeMs("access$onActivityPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    CommonShakeLogic commonShakeLogic = this.f154089d;
                    commonShakeLogic.getClass();
                    SnsMethodCalculate.markStartTimeMs("onActivityPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    m2.j("CommonShakeLogic", "onActivityPause, hash=" + commonShakeLogic.hashCode(), null);
                    commonShakeLogic.f154076m = false;
                    commonShakeLogic.f154079p = true;
                    commonShakeLogic.b();
                    SnsMethodCalculate.markEndTimeMs("onActivityPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("access$onActivityPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                }

                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onResume(y owner) {
                    SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                    kotlin.jvm.internal.o.g(owner, "owner");
                    SnsMethodCalculate.markStartTimeMs("access$onActivityResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    CommonShakeLogic commonShakeLogic = this.f154089d;
                    commonShakeLogic.getClass();
                    SnsMethodCalculate.markStartTimeMs("onActivityResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    commonShakeLogic.f154076m = true;
                    m2.j("CommonShakeLogic", "onActivityResume\uff0c isPausedBefore=" + commonShakeLogic.f154079p + ", hash=" + commonShakeLogic.hashCode(), null);
                    if (commonShakeLogic.f154079p) {
                        commonShakeLogic.h(1, 50L);
                    }
                    commonShakeLogic.f154079p = false;
                    SnsMethodCalculate.markEndTimeMs("onActivityResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("access$onActivityResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$initLifeCycleListener$1$1");
                }
            });
        }
        SnsMethodCalculate.markEndTimeMs("initLifeCycleListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markStartTimeMs("aliveAdAddStateListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        y yVar2 = z16 ? (y) mContext : null;
        if (yVar2 != null) {
            if (this.f154088y == null) {
                this.f154088y = new AdAddStateListener(this, yVar2);
            }
            AdAddStateListener adAddStateListener = this.f154088y;
            if (adAddStateListener != null) {
                adAddStateListener.alive();
            }
        }
        SnsMethodCalculate.markEndTimeMs("aliveAdAddStateListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        g0.INSTANCE.y(1697, 48);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d(com.tencent.mm.plugin.sns.storage.SnsInfo r6) {
        /*
            java.lang.String r0 = "isEnableCommonShake"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r2)
            r3 = 1
            r4 = 0
            if (r6 == 0) goto L18
            boolean r5 = r6.isAd()
            if (r5 != r3) goto L18
            r5 = r3
            goto L19
        L18:
            r5 = r4
        L19:
            if (r5 == 0) goto L2a
            if (r6 == 0) goto L26
            com.tencent.mm.plugin.sns.storage.ADInfo r6 = r6.getAdInfo()
            if (r6 == 0) goto L26
            xv3.a r6 = r6.commonShakeInfo
            goto L27
        L26:
            r6 = 0
        L27:
            if (r6 == 0) goto L2a
            goto L2b
        L2a:
            r3 = r4
        L2b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic.d(com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    public static final boolean e() {
        SnsMethodCalculate.markStartTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markStartTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion");
        boolean z16 = false;
        try {
            boolean z17 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_ad_common_shake_enable, -1) != 0;
            SnsMethodCalculate.markEndTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion");
            z16 = z17;
        } catch (Exception e16) {
            m2.e("CommonShakeLogic", "isExpEnabled, exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        return z16;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("checkReportShakeFailed", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        m2.j("CommonShakeLogic", "checkReportShakeFailed, hasSuccOnece=" + this.f154083t + ", isReportedFail=" + this.f154085v + ", isShakableBefore=" + this.f154084u, null);
        if (!this.f154083t && !this.f154085v && this.f154084u) {
            k(2);
            this.f154085v = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkReportShakeFailed", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    @Override // wv3.l
    public void b() {
        SnsMethodCalculate.markStartTimeMs("stopDetectShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markStartTimeMs("postMsg$default", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        h(2, 0L);
        SnsMethodCalculate.markEndTimeMs("postMsg$default", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markEndTimeMs("stopDetectShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    public final tr3.f c() {
        SnsMethodCalculate.markStartTimeMs("getSnsAdBizUic", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        try {
            Context context = this.f154070d;
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            tr3.f fVar = (tr3.f) zVar.a((AppCompatActivity) context).a(tr3.f.class);
            SnsMethodCalculate.markEndTimeMs("getSnsAdBizUic", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
            return fVar;
        } catch (Exception e16) {
            m2.e("CommonShakeLogic", "getSnsAdBizUic, exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("getSnsAdBizUic", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        long j16;
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        a aVar = this.f154080q;
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("getActionDelay", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeInfo");
            j16 = aVar.f427892d;
            SnsMethodCalculate.markEndTimeMs("getActionDelay", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeInfo");
        } else {
            j16 = 0;
        }
        m2.j("CommonShakeLogic", "onScrollIdle, hash=" + hashCode(), null);
        h(1, j16);
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    public final void f(boolean z16) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        m2.j("CommonShakeLogic", "onRefresh, isShakeAd=" + z16 + ", hash=" + hashCode() + ", pos=" + this.f154082s, null);
        this.f154078o = z16;
        if (z16) {
            a aVar = this.f154080q;
            if (aVar != null) {
                SnsMethodCalculate.markStartTimeMs("getActionDelay", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeInfo");
                j16 = aVar.f427892d;
                SnsMethodCalculate.markEndTimeMs("getActionDelay", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeInfo");
            } else {
                j16 = 0;
            }
            if (this.f154073g != 0 && j16 < 1000) {
                j16 = 1000;
            }
            h(1, j16);
        } else {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    @Override // wv3.l
    public boolean g() {
        SnsMethodCalculate.markStartTimeMs("isHighPriorityAd", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markEndTimeMs("isHighPriorityAd", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        return false;
    }

    @Override // wv3.l
    public int getPosition() {
        SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        int i16 = this.f154082s;
        SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        return i16;
    }

    public final void h(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("postMsg", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        m2.j("CommonShakeLogic", "postMsg, what=" + i16 + ", delay=" + j16 + ", hash=" + hashCode(), null);
        xv3.d dVar = this.f154087x;
        dVar.removeCallbacksAndMessages(null);
        dVar.sendEmptyMessageDelayed(i16, j16);
        SnsMethodCalculate.markEndTimeMs("postMsg", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00aa  */
    @Override // wv3.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float i() {
        /*
            r14 = this;
            java.lang.String r0 = "getAdContentExposureRatio"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "getTimelineAdBodyVisibleRatio"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.helper.TimelineAdVisibleAreaHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            android.view.View r4 = r14.f154072f
            r5 = 0
            if (r4 != 0) goto L18
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto Lb2
        L18:
            android.content.Context r6 = r14.f154070d
            if (r6 != 0) goto L21
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto Lb2
        L21:
            int r7 = r4.getHeight()
            r8 = 2131297047(0x7f090317, float:1.8212028E38)
            android.view.View r8 = r4.findViewById(r8)
            java.lang.String r9 = "getCommentViewHeight"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r3)
            java.lang.String r10 = "TimelineAdVisibleAreaHelper"
            r11 = 0
            r12 = 0
            if (r8 != 0) goto L3d
            java.lang.String r8 = "getCommentViewHeight==null"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r8, r11)
            goto L4f
        L3d:
            int r13 = r8.getVisibility()
            if (r13 != 0) goto L4f
            r13 = 12
            int r13 = er3.b.a(r13)
            int r8 = r8.getHeight()
            int r8 = r8 + r13
            goto L50
        L4f:
            r8 = r12
        L50:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r3)
            nr3.x5 r9 = nr3.x5.f313922a
            int r6 = r9.a(r6)
            int r7 = r7 - r8
            if (r6 == 0) goto Laa
            if (r7 > 0) goto L5f
            goto Laa
        L5f:
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            int[] r9 = new int[]{r12, r12}
            r4.getLocalVisibleRect(r8)
            r4.getLocationOnScreen(r9)
            r8.toString()
            r4 = 1
            r4 = r9[r4]
            int r9 = r8.top
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r9 != 0) goto L85
            int r11 = r8.bottom
            if (r11 < r7) goto L85
            if (r4 < r6) goto L85
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            r5 = r10
            goto Lb2
        L85:
            if (r9 < 0) goto L95
            if (r4 >= r6) goto L95
            int r6 = r6 - r4
            if (r6 >= r7) goto L91
            float r4 = (float) r6
            float r5 = (float) r7
            float r4 = r4 / r5
            float r5 = r10 - r4
        L91:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto Lb2
        L95:
            if (r9 != 0) goto La6
            int r4 = r8.bottom
            if (r4 >= r7) goto La6
            int r4 = r7 - r4
            float r4 = (float) r4
            float r5 = (float) r7
            float r4 = r4 / r5
            float r5 = r10 - r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto Lb2
        La6:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto Lb2
        Laa:
            java.lang.String r4 = "getAdBodyVisibleRatio, bodyH=0, ratio=0"
            com.tencent.mm.sdk.platformtools.m2.s(r10, r4, r11)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
        Lb2:
            r2 = 100
            float r2 = (float) r2
            float r5 = r5 * r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic.i():float");
    }

    public final void j(SnsInfo snsInfo, a aVar, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        this.f154081r = snsInfo;
        this.f154082s = i16;
        this.f154080q = aVar;
        if (aVar == null) {
            CommonShakeView commonShakeView = this.f154075i;
            if (commonShakeView != null) {
                commonShakeView.setVisibility(8);
            }
            f(false);
        } else {
            CommonShakeView commonShakeView2 = this.f154075i;
            if (commonShakeView2 == null) {
                m2.j("CommonShakeLogic", "new shakeView, mediaWidth=" + i17 + ", source=" + this.f154073g + ", hash=" + hashCode(), null);
                if (i17 > 0) {
                    Context context = this.f154070d;
                    kotlin.jvm.internal.o.g(context, "context");
                    CommonShakeView commonShakeView3 = new CommonShakeView(context, null);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i17, er3.b.a(38));
                    layoutParams.gravity = 80;
                    this.f154071e.addView(commonShakeView3, layoutParams);
                    this.f154075i = commonShakeView3;
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = commonShakeView2.getLayoutParams();
                if (!(layoutParams2 != null && layoutParams2.width == i17)) {
                    CommonShakeView commonShakeView4 = this.f154075i;
                    if (commonShakeView4 != null) {
                        commonShakeView4.getLayoutParams();
                    }
                    CommonShakeView commonShakeView5 = this.f154075i;
                    ViewGroup.LayoutParams layoutParams3 = commonShakeView5 != null ? commonShakeView5.getLayoutParams() : null;
                    if (layoutParams3 != null) {
                        layoutParams3.width = i17;
                    }
                    CommonShakeView commonShakeView6 = this.f154075i;
                    if (commonShakeView6 != null) {
                        commonShakeView6.requestLayout();
                    }
                }
            }
            CommonShakeView commonShakeView7 = this.f154075i;
            if (commonShakeView7 != null) {
                SnsMethodCalculate.markStartTimeMs("getActionTip", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeInfo");
                String string = aVar.f427889a;
                SnsMethodCalculate.markEndTimeMs("getActionTip", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeInfo");
                SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeView");
                TextView textView = commonShakeView7.f154090d;
                if (textView != null) {
                    textView.setTextSize(0, er3.b.a(12));
                }
                TextView textView2 = commonShakeView7.f154090d;
                if (textView2 != null) {
                    if (string == null || string.length() == 0) {
                        string = commonShakeView7.getContext().getString(R.string.ls2);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                    }
                    textView2.setText(string);
                }
                SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeView");
            }
            g gVar = this.f154086w;
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("isShakeSupported", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.SnsAdShakeDetector");
            boolean z16 = gVar.f427902c != null;
            SnsMethodCalculate.markEndTimeMs("isShakeSupported", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.SnsAdShakeDetector");
            if (z16) {
                CommonShakeView commonShakeView8 = this.f154075i;
                if (commonShakeView8 != null) {
                    commonShakeView8.setVisibility(0);
                }
                f(true);
            } else {
                m2.e("CommonShakeLogic", "isShakeSupported=false", null);
                CommonShakeView commonShakeView9 = this.f154075i;
                if (commonShakeView9 != null) {
                    commonShakeView9.setVisibility(8);
                }
                f(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    public final void k(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportShakeResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        int i17 = this.f154073g == 0 ? 1 : 2;
        m2.j("CommonShakeLogic", "reportShakeResult, result=" + i16 + ", scene=" + i17, null);
        m.b(this.f154081r, i16, i17);
        SnsMethodCalculate.markEndTimeMs("reportShakeResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }

    public final void l(boolean z16) {
        CommonShakeView commonShakeView;
        SnsMethodCalculate.markStartTimeMs("showDebugTip", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        if (l0.W() && c1.f378898a.g(new RepairerConfigCommonShake()) == 1 && (commonShakeView = this.f154075i) != null) {
            commonShakeView.setDebugTipColor(z16);
        }
        SnsMethodCalculate.markEndTimeMs("showDebugTip", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
    }
}
