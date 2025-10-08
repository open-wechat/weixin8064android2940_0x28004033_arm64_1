package tr3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv3.q0;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.rtmp.TXLiveConstants;
import d05.z;
import iw1.c0;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Set;
import nr3.f3;
import nr3.i;
import pw3.l0;
import pw3.m0;
import pw3.p;
import qu3.v0;
import rd5.t0;
import vr3.o;
import wv3.l;

/* loaded from: classes4.dex */
public final class f extends UIComponent implements x4 {

    /* renamed from: i */
    public static WeakReference f366745i = null;

    /* renamed from: m */
    public static boolean f366746m = true;

    /* renamed from: n */
    public static boolean f366747n = true;

    /* renamed from: o */
    public static boolean f366748o;

    /* renamed from: d */
    public final String f366749d;

    /* renamed from: e */
    public boolean f366750e;

    /* renamed from: f */
    public boolean f366751f;

    /* renamed from: g */
    public final o f366752g;

    /* renamed from: h */
    public l f366753h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f366749d = "SnsAdBizUIC";
        o oVar = new o(activity);
        ur3.f fVar = new ur3.f();
        SnsMethodCalculate.markStartTimeMs("attachLayoutBuilder", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
        oVar.f385689c = fVar;
        SnsMethodCalculate.markEndTimeMs("attachLayoutBuilder", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
        this.f366752g = oVar;
    }

    public static final /* synthetic */ boolean B3() {
        SnsMethodCalculate.markStartTimeMs("access$getSIsEnablePullSession$cp", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z16 = f366746m;
        SnsMethodCalculate.markEndTimeMs("access$getSIsEnablePullSession$cp", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        return z16;
    }

    public static final /* synthetic */ String C3(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        String str = fVar.f366749d;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        return str;
    }

    public final boolean D3(l reqController, float f16) {
        SnsMethodCalculate.markStartTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        kotlin.jvm.internal.o.g(reqController, "reqController");
        l lVar = this.f366753h;
        String str = this.f366749d;
        if (lVar == null) {
            m2.j(str, "no other shakable ad", null);
            this.f366753h = reqController;
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return true;
        }
        if (kotlin.jvm.internal.o.b(lVar, reqController)) {
            m2.j(str, "same shakable ad", null);
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return true;
        }
        l lVar2 = this.f366753h;
        boolean zG = lVar2 != null ? lVar2.g() : false;
        if (zG && !reqController.g()) {
            m2.j(str, "other is highPriorityAd", null);
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return false;
        }
        if (!zG && reqController.g()) {
            m2.j(str, "other is lowPriorityAd", null);
            l lVar3 = this.f366753h;
            if (lVar3 != null) {
                lVar3.b();
            }
            this.f366753h = reqController;
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return true;
        }
        l lVar4 = this.f366753h;
        float fI = lVar4 != null ? lVar4.i() : -1.0f;
        l lVar5 = this.f366753h;
        int position = lVar5 != null ? lVar5.getPosition() : Integer.MAX_VALUE;
        reqController.getPosition();
        Float.compare(fI, f16);
        if (fI > f16) {
            m2.j(str, "smaller ratio than other", null);
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return false;
        }
        if (Float.compare(fI, f16) != 0) {
            l lVar6 = this.f366753h;
            if (lVar6 != null) {
                lVar6.b();
            }
            this.f366753h = reqController;
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return true;
        }
        if (reqController.getPosition() >= position) {
            SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return false;
        }
        l lVar7 = this.f366753h;
        if (lVar7 != null) {
            lVar7.b();
        }
        this.f366753h = reqController;
        SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        return true;
    }

    public final void E3() {
        SnsMethodCalculate.markStartTimeMs("observeUIRefresh", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z16 = f366746m;
        String str = this.f366749d;
        if (!z16) {
            m2.s(str, "observeUIRefresh, isEnableSession=false", null);
            SnsMethodCalculate.markEndTimeMs("observeUIRefresh", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            return;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(ImproveDataUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        m2.j(str, "observeUIRefresh", null);
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new d(this, (ImproveDataUIC) c1VarA, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("observeUIRefresh", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m2.j(this.f366749d, "onConfigurationChanged, hash=" + hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        m2.j(this.f366749d, "onCreate", null);
        try {
            E3();
        } catch (Throwable th6) {
            p.c("SnsAdSession_observeUIRefresh", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onCreateBefore", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        super.onCreateBefore(bundle);
        this.f366751f = getContext() instanceof ImproveSnsTimelineUI;
        SnsMethodCalculate.markStartTimeMs("isEnableAdPullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z17 = this.f366751f;
        String str = this.f366749d;
        boolean z18 = true;
        if (z17) {
            int iL0 = l0.l0(c0.clicfg_ad_enable_pull_session_record, 1);
            m2.j(str, "isEnableAdPullSession=" + iL0, null);
            z16 = iL0 > 0;
            if (!z16) {
                ql3.f.INSTANCE.s(2097, 8);
            }
            SnsMethodCalculate.markEndTimeMs("isEnableAdPullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        } else {
            m2.s(str, "isEnableAdPullSession=false, old timeline", null);
            SnsMethodCalculate.markEndTimeMs("isEnableAdPullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            z16 = false;
        }
        f366746m = z16;
        SnsMethodCalculate.markStartTimeMs("isEnableDeleteConsecutiveAdAfterLoadPage", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        int iL02 = l0.l0(c0.clicfg_ad_enable_delete_ad_after_load_page, 1);
        m2.j(this.f366749d, "isEnableDeleteConsecutiveAdAfterLoadPage=" + iL02, null);
        if (!(iL02 > 0)) {
            ql3.f.INSTANCE.s(2097, 37);
        }
        boolean z19 = iL02 > 0;
        SnsMethodCalculate.markEndTimeMs("isEnableDeleteConsecutiveAdAfterLoadPage", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        f366747n = z19;
        this.f366750e = false;
        m2.j(this.f366749d, "onCreateBefore, isNewTimeLineUI=" + this.f366751f + ", isEnableSession=" + f366746m + ", hash=" + hashCode() + ", context=" + getContext().hashCode(), null);
        try {
            WeakReference weakReference = f366745i;
            Context context = weakReference != null ? (Context) weakReference.get() : null;
            if (context != null) {
                m0.b(2097, 11);
                String str2 = this.f366749d;
                StringBuilder sb6 = new StringBuilder("onCreateBefore, context maybe leaked, new=");
                Activity context2 = getContext();
                sb6.append(context2 != null ? Integer.valueOf(context2.hashCode()) : null);
                sb6.append(", old=");
                sb6.append(Integer.valueOf(context.hashCode()));
                m2.e(str2, sb6.toString(), null);
            }
            if (f366746m) {
                f366745i = getContext() != null ? new WeakReference(getContext()) : null;
                tq3.e.f366563a.c();
            } else {
                f366745i = null;
            }
            if (this.f366751f) {
                g0.INSTANCE.y(1697, 60);
            } else {
                SnsMethodCalculate.markStartTimeMs("doPreloadWhenIdle", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
                Looper.myQueue().addIdleHandler(new b(this));
                SnsMethodCalculate.markEndTimeMs("doPreloadWhenIdle", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
                g0.INSTANCE.y(1697, 61);
            }
            if (this.f366751f) {
                z18 = false;
            }
            synchronized (f3.class) {
                SnsMethodCalculate.markStartTimeMs("setOldSnsTimeLine", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                f3.f313630a = z18;
                SnsMethodCalculate.markEndTimeMs("setOldSnsTimeLine", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            }
            Activity context3 = getContext();
            if (context3 != null) {
                i.b(context3);
            }
            cw3.c0 c0Var = (cw3.c0) n0.c(cw3.c0.class);
            if (c0Var != null) {
                m2.j(this.f366749d, "init snsAdService, hash=" + c0Var.hashCode(), null);
            }
        } catch (Throwable th6) {
            p.c("SnsAdBizUIC_onCreateBefore", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateBefore", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        m2.j(this.f366749d, "onDestroy, hash=" + hashCode(), null);
        f366745i = null;
        this.f366750e = true;
        this.f366753h = null;
        if (!this.f366751f) {
            o oVar = this.f366752g;
            oVar.getClass();
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
            m2.j("BaseAdLayoutCachePool", "clear", null);
            LinkedList linkedList = (LinkedList) oVar.f385688b;
            if (linkedList.size() != 0) {
                g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 6);
            }
            linkedList.clear();
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
        }
        SnsMethodCalculate.markStartTimeMs("reportAdCount", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        if (f366748o) {
            SnsMethodCalculate.markEndTimeMs("reportAdCount", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        } else {
            f366748o = true;
            if (System.currentTimeMillis() % 10 != 0) {
                SnsMethodCalculate.markEndTimeMs("reportAdCount", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            } else {
                ((t0) t0.f344539d).p(new e(this));
                SnsMethodCalculate.markEndTimeMs("reportAdCount", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            }
        }
        i iVar = i.f313677a;
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        m2.j("AdClickCoordinateHelper", "clear", null);
        i.f313680d.clear();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        v0 v0Var = v0.f340388a;
        SnsMethodCalculate.markStartTimeMs("clearPreRenderCache", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        try {
            synchronized (v0.f340390c) {
                try {
                    StringBuilder sb6 = new StringBuilder("clearPreRenderCache, mPreRenderCache is ");
                    qu3.t0 t0Var = v0.f340389b;
                    sb6.append(t0Var != null ? t0Var.toString() : null);
                    m2.j("AdWeappPreRenderHelper", sb6.toString(), null);
                    v0.f340389b = null;
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("clearPreRenderCache", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            p.c("AdWeappPreRenderHelper", th7);
        }
        SnsMethodCalculate.markEndTimeMs("clearPreRenderCache", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        Set set = q0.f18331a;
        SnsMethodCalculate.markStartTimeMs("clearAdChainExposure", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
        q0.f18331a.clear();
        SnsMethodCalculate.markEndTimeMs("clearAdChainExposure", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        super.onStop();
        m2.j(this.f366749d, "onStop, hash=" + hashCode(), null);
        if (f366746m) {
            tq3.e.f366563a.e();
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
    }
}
