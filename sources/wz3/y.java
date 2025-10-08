package wz3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes4.dex */
public final class y extends vz3.c {

    /* renamed from: q, reason: collision with root package name */
    public final int f418558q;

    /* renamed from: r, reason: collision with root package name */
    public final r f418559r;

    /* renamed from: s, reason: collision with root package name */
    public au3.n f418560s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f418561t;

    public y(int i16) {
        this.f418558q = i16;
        this.f418559r = new r(i16);
    }

    @Override // vz3.c, vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        super.a(i16, snsInfo, nVar, layoutParams);
        vu3.d dVar = this.f387543f;
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
            return;
        }
        Activity activity = this.f387541d;
        mt3.a1 a1Var = this.f387542e;
        r rVar = this.f418559r;
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        rVar.f418502b = dVar;
        if (snsInfo != null) {
            rVar.f418503c = snsInfo;
        }
        if (activity != null) {
            rVar.f418504d = activity;
        }
        if (a1Var != null) {
            rVar.f418505e = a1Var;
        }
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        m2.j("BreakFrameAdBusiness", "onRefresh called", null);
        vu3.d dVar2 = this.f387543f;
        View view = dVar2 != null ? dVar2.P : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view2 = view;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BreakFrameAdBusiness", "onRefresh", "(ILcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/storage/ADXml$AdFullCardInfo;Landroid/view/ViewGroup$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BreakFrameAdBusiness", "onRefresh", "(ILcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/storage/ADXml$AdFullCardInfo;Landroid/view/ViewGroup$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f418558q == 1) {
            vu3.d dVar3 = this.f387543f;
            View view3 = dVar3 != null ? dVar3.P : null;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view4 = view3;
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BreakFrameAdBusiness", "onRefresh", "(ILcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/storage/ADXml$AdFullCardInfo;Landroid/view/ViewGroup$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BreakFrameAdBusiness", "onRefresh", "(ILcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/storage/ADXml$AdFullCardInfo;Landroid/view/ViewGroup$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = this.f387543f.f386226q;
        if (snsAdBreakFrameVideoView != null) {
            snsAdBreakFrameVideoView.setDetachedListener(new u(this));
        }
        if (((g3) rVar.d()).getValue() != null) {
            ((g3) rVar.d()).i(null);
        }
        SnsMethodCalculate.markStartTimeMs("triggerReadyToMeasureViews", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        if (!this.f418561t) {
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            SnsAdBreakFrameVideoView snsAdBreakFrameVideoView2 = this.f387543f.f386226q;
            ViewTreeObserver viewTreeObserver = snsAdBreakFrameVideoView2 != null ? snsAdBreakFrameVideoView2.getViewTreeObserver() : null;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnPreDrawListener(new x(this, f0Var));
            }
            this.f418561t = true;
        }
        SnsMethodCalculate.markEndTimeMs("triggerReadyToMeasureViews", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        super.c();
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        if (this.f387541d == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
            return;
        }
        r rVar = this.f418559r;
        if (fVar != null) {
            SnsMethodCalculate.markStartTimeMs("setBreakFrameWrapperDelegate", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            fVar.f386242g = rVar;
            SnsMethodCalculate.markEndTimeMs("setBreakFrameWrapperDelegate", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        }
        vu3.d dVar2 = this.f387543f;
        SnsInfo snsInfo = this.f387546i;
        Activity activity2 = this.f387541d;
        mt3.a1 a1Var2 = this.f387542e;
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        if (dVar2 != null) {
            rVar.f418502b = dVar2;
        }
        if (snsInfo != null) {
            rVar.f418503c = snsInfo;
        }
        if (activity2 != null) {
            rVar.f418504d = activity2;
        }
        if (a1Var2 != null) {
            rVar.f418505e = a1Var2;
        }
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        if (dVar.f386226q == null) {
            View viewInflate = ((ViewStub) dVar.f386233x.findViewById(R.id.n1v)).inflate();
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            dVar.f386226q = (SnsAdBreakFrameVideoView) viewInflate;
        } else {
            m2.e("BreakFrameAdBusiness", "buildContent many times", null);
        }
        if (dVar.P == null) {
            dVar.P = ((ViewStub) dVar.f386233x.findViewById(R.id.n49)).inflate();
        } else {
            m2.e("BreakFrameAdBusiness", "buildContent many times", null);
        }
        this.f418560s = new au3.n(this.f387541d, u(), this.f387542e, null, new s(this));
        t tVar = new t(this);
        SnsMethodCalculate.markStartTimeMs("setAdClickActionHandler", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        rVar.f418507g = tVar;
        SnsMethodCalculate.markEndTimeMs("setAdClickActionHandler", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        com.tencent.mm.plugin.sns.ui.listener.i iVar2 = this.f387545h;
        SnsMethodCalculate.markStartTimeMs("setTimelineClickListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        rVar.f418508h = iVar2;
        SnsMethodCalculate.markEndTimeMs("setTimelineClickListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = dVar.f386226q;
        if (snsAdBreakFrameVideoView != null) {
            snsAdBreakFrameVideoView.setOnProgressListener(rVar);
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void j() {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        super.j();
        r rVar = this.f418559r;
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        b bVar = rVar.f418517q;
        if (bVar != null) {
            bVar.k(rVar.f418503c);
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
    }

    public final r s() {
        SnsMethodCalculate.markStartTimeMs("getController", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        SnsMethodCalculate.markEndTimeMs("getController", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        return this.f418559r;
    }

    public final View t() {
        View view;
        SnsMethodCalculate.markStartTimeMs("getShowComment", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        if (this.f418558q == 1) {
            vu3.d dVar = this.f387543f;
            viewFindViewById = dVar != null ? dVar.H : null;
            SnsMethodCalculate.markEndTimeMs("getShowComment", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
            return viewFindViewById;
        }
        vu3.d dVar2 = this.f387543f;
        if (dVar2 != null && (view = dVar2.f386233x) != null) {
            viewFindViewById = view.findViewById(R.id.f39634r2);
        }
        SnsMethodCalculate.markEndTimeMs("getShowComment", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        return viewFindViewById;
    }

    public final int u() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        mt3.a1 a1Var = this.f387542e;
        int i16 = a1Var != null ? a1Var != null ? a1Var.f306594j : 0 : 1;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        return i16;
    }
}
