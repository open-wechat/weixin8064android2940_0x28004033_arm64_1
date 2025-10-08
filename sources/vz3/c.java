package vz3;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mt3.a1;
import pw3.l0;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class c implements l {

    /* renamed from: d */
    public Activity f387541d;

    /* renamed from: e */
    public a1 f387542e;

    /* renamed from: f */
    public vu3.d f387543f;

    /* renamed from: g */
    public vu3.f f387544g;

    /* renamed from: h */
    public com.tencent.mm.plugin.sns.ui.listener.i f387545h;

    /* renamed from: i */
    public SnsInfo f387546i;

    /* renamed from: m */
    public com.tencent.mm.plugin.sns.storage.n f387547m;

    /* renamed from: n */
    public int f387548n;

    /* renamed from: o */
    public FrameLayout f387549o;

    /* renamed from: p */
    public final au3.l f387550p = new a(this);

    @Override // vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        this.f387546i = snsInfo;
        if (snsInfo != null) {
            x0.t0(snsInfo.field_snsId);
        }
        this.f387547m = nVar;
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    @Override // vz3.l
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    @Override // vz3.l
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onVideoStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onVideoStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    @Override // vz3.l
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onCardClickAnimEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onCardClickAnimEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    @Override // vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        this.f387541d = activity;
        this.f387545h = iVar;
        this.f387542e = a1Var;
        this.f387543f = dVar;
        this.f387548n = dVar.T.f386201a;
        this.f387544g = fVar;
        if (n()) {
            vu3.d dVar2 = this.f387543f;
            SnsMethodCalculate.markStartTimeMs("initBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
            m2.j("BaseFullCardAdBusiness", "initBreakFrameContainer, hash=" + hashCode(), null);
            if (m()) {
                ViewStub viewStub = (ViewStub) dVar2.f386233x.findViewById(R.id.n3o);
                if (viewStub == null || this.f387549o != null) {
                    m2.e("BaseFullCardAdBusiness", "onCreate, no fullFrameContainerStub in timeline", null);
                } else {
                    FrameLayout frameLayout = (FrameLayout) viewStub.inflate();
                    this.f387549o = frameLayout;
                    frameLayout.setVisibility(0);
                }
            } else {
                View view = dVar2.f386233x;
                if (view instanceof AdLinearLayout) {
                    FrameLayout frameLayout2 = new FrameLayout(this.f387541d);
                    this.f387549o = frameLayout2;
                    ((AdLinearLayout) view).setAdFullFrameContainer(frameLayout2);
                } else {
                    m2.e("BaseFullCardAdBusiness", "onCreate, no AdLinearLayout in detail", null);
                }
            }
            FrameLayout frameLayout3 = this.f387549o;
            if (frameLayout3 != null) {
                o(frameLayout3);
            }
            dVar2.f386235z.getViewTreeObserver().addOnPreDrawListener(new b(this, dVar2));
            SnsMethodCalculate.markEndTimeMs("initBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    @Override // vz3.l
    public void j() {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    public void k(int i16) {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("doEggClickReport", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        m2.j("BaseFullCardAdBusiness", "doEggClickReport, clickPos=" + i16 + ", source=" + this.f387548n, null);
        if (this.f387542e == null || (snsInfo = this.f387546i) == null) {
            m2.e("BaseFullCardAdBusiness", "doEggClickReport err, param==null", null);
            SnsMethodCalculate.markEndTimeMs("doEggClickReport", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
            return;
        }
        try {
            int i17 = this.f387548n;
            SnsAdClick snsAdClick = new SnsAdClick(i17, i17 == 0 ? 1 : 2, snsInfo.field_snsId, i16, 21);
            l0.e(snsAdClick, this.f387542e, this.f387546i, i16);
            x0.x0(snsAdClick);
        } catch (Throwable th6) {
            m2.j("BaseFullCardAdBusiness", "doEggClickReport, clickPos=" + i16 + ", source=" + this.f387548n + ", exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doEggClickReport", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    public void l() {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("doOpenNativeEggLandingPage", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        m2.j("BaseFullCardAdBusiness", "doOpenNativeEggLandingPage, source=" + this.f387548n, null);
        Activity activity = this.f387541d;
        if (activity == null || (snsInfo = this.f387546i) == null) {
            m2.e("BaseFullCardAdBusiness", "doOpenNativeEggLandingPage err, param==null", null);
            SnsMethodCalculate.markEndTimeMs("doOpenNativeEggLandingPage", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
            return;
        }
        try {
            int i16 = this.f387548n;
            int i17 = 2;
            if (i16 == 2) {
                i17 = 16;
            } else if (i16 != 1) {
                i17 = 1;
            }
            View view = this.f387543f.f386235z;
            SnsMethodCalculate.markStartTimeMs("openEggLandingPage", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            l0.g0(activity, view, snsInfo, i17, null);
            SnsMethodCalculate.markEndTimeMs("openEggLandingPage", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        } catch (Throwable th6) {
            m2.e("BaseFullCardAdBusiness", "doOpenNativeEggLandingPage exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doOpenNativeEggLandingPage", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    public boolean m() {
        SnsMethodCalculate.markStartTimeMs("isFromTimeline", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        boolean z16 = this.f387543f.T.f386201a == 0;
        SnsMethodCalculate.markEndTimeMs("isFromTimeline", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        return z16;
    }

    public boolean n() {
        SnsMethodCalculate.markStartTimeMs("isNeedBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("isNeedBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        return false;
    }

    public void o(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("onBreakFrameContainerInflated", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerInflated", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    @Override // vz3.l
    public void onVideoPause() {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    public void p(FrameLayout frameLayout, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    public void q(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }

    public void r(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f387545h;
        if (iVar != null) {
            iVar.N(this.f387543f, bundle);
        }
        SnsMethodCalculate.markEndTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness");
    }
}
