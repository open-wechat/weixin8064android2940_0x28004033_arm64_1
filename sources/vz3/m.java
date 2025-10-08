package vz3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.living.v;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import mt3.a1;
import nr3.z2;
import pw3.x0;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class m extends c {

    /* renamed from: q */
    public v f387571q;

    @Override // vz3.c, vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        TimeLineObject timeLine;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        super.a(i16, snsInfo, nVar, layoutParams);
        q84 q84Var = null;
        Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.width) : null;
        Integer numValueOf2 = layoutParams != null ? Integer.valueOf(layoutParams.height) : null;
        if (numValueOf == null || numValueOf2 == null || numValueOf.intValue() <= 0 || numValueOf2.intValue() <= 0) {
            m2.e("LiveStreamAdTimelineItem", "width is " + numValueOf + ", height is " + numValueOf2, null);
        } else {
            y0.n(this.f387543f.Q, numValueOf.intValue(), numValueOf2.intValue());
        }
        if (((snsInfo == null || (timeLine = snsInfo.getTimeLine()) == null || (r50Var = timeLine.ContentObj) == null) ? null : r50Var.f408750h) != null) {
            LinkedList linkedList = snsInfo.getTimeLine().ContentObj.f408750h;
            kotlin.jvm.internal.o.d(linkedList);
            if (linkedList.size() >= 1) {
                LinkedList linkedList2 = snsInfo.getTimeLine().ContentObj.f408750h;
                kotlin.jvm.internal.o.d(linkedList2);
                q84Var = (q84) linkedList2.get(0);
            }
        }
        q84 q84Var2 = q84Var;
        this.f387544g.d(snsInfo);
        v vVar = this.f387571q;
        if (vVar != null) {
            vVar.d(snsInfo, this.f387543f.T.f386201a, q84Var2, numValueOf, numValueOf2);
        }
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        super.c();
        m2.j("LiveStreamAdTimelineItem", "onUIDestroy: snsId is " + x0.V(this.f387546i), null);
        v vVar = this.f387571q;
        if (vVar != null) {
            vVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onVideoStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        super.d();
        SnsInfo snsInfo = this.f387546i;
        if (snsInfo != null && !snsInfo.isAdForbidAutoPlay()) {
            int i16 = this.f387543f.T.f386201a;
            if (i16 == 1 || i16 == 2) {
                z2.f313937a.h(this.f387546i);
            }
            v vVar = this.f387571q;
            if (vVar != null) {
                vVar.i();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onVideoStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        if (this.f387541d == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
            return;
        }
        if (dVar.Q == null) {
            View viewInflate = ((ViewStub) dVar.f386233x.findViewById(R.id.n4i)).inflate();
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            dVar.Q = (AdLivingStreamContainer) viewInflate;
        } else {
            m2.e("LiveStreamAdTimelineItem", "buildContent many times", null);
        }
        this.f387571q = new v(this.f387543f.Q);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void j() {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        super.j();
        m2.j("LiveStreamAdTimelineItem", "onAdRemoved: snsId is " + x0.V(this.f387546i), null);
        v vVar = this.f387571q;
        if (vVar != null) {
            vVar.b();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void onVideoPause() {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
        super.onVideoPause();
        v vVar = this.f387571q;
        if (vVar != null) {
            vVar.g();
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LiveStreamAdBusiness");
    }
}
