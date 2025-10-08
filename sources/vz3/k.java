package vz3;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdGestureShowSamplePoints;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.List;
import mt3.a1;
import nr3.p5;
import org.json.JSONException;
import uq3.j0;
import uq3.k0;
import v55.c1;

/* loaded from: classes4.dex */
public class k extends c {

    /* renamed from: q, reason: collision with root package name */
    public SnsDrawGestureView f387570q;

    public static /* synthetic */ SnsDrawGestureView s(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        SnsDrawGestureView snsDrawGestureView = kVar.f387570q;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        return snsDrawGestureView;
    }

    @Override // vz3.c, vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        super.a(i16, snsInfo, nVar, layoutParams);
        t(this.f387543f, true);
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        if (this.f387570q == null) {
            ViewStub viewStub = (ViewStub) dVar.f386235z.findViewById(R.id.ncb);
            if (viewStub != null) {
                this.f387570q = (SnsDrawGestureView) viewStub.inflate();
            } else {
                m2.e("GestureAdBusiness", "coverStub==null", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        com.tencent.mm.plugin.sns.storage.n nVar;
        k0 k0Var;
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        vu3.d dVar = this.f387543f;
        com.tencent.mm.plugin.sns.storage.n nVar2 = this.f387547m;
        SnsInfo snsInfo = this.f387546i;
        int i17 = (int) j16;
        SnsMethodCalculate.markStartTimeMs("checkGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        k0 k0Var2 = nVar2 == null ? null : nVar2.f156333g;
        if (k0Var2 != null) {
            long j17 = k0Var2.f374965a;
            if (j17 >= 0) {
                long j18 = k0Var2.f374966b;
                if (j18 > j17) {
                    long j19 = i17;
                    if (j17 > j19 || j18 < j19) {
                        t(dVar, false);
                    } else {
                        SnsDrawGestureView snsDrawGestureView = this.f387570q;
                        if (snsDrawGestureView != null && snsDrawGestureView.getOnGestureListener() == null) {
                            SnsMethodCalculate.markStartTimeMs("enableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
                            x3.h(new i(this, snsInfo, k0Var2, dVar));
                            SnsMethodCalculate.markEndTimeMs("enableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        if (this.f387547m.f156333g != null && c1.f378898a.g(new RepairerConfigAdGestureShowSamplePoints()) == 1) {
            SnsMethodCalculate.markStartTimeMs("setDebugView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
            SnsDrawGestureView snsDrawGestureView2 = this.f387570q;
            if (snsDrawGestureView2 == null || (nVar = this.f387547m) == null || (k0Var = nVar.f156333g) == null) {
                SnsMethodCalculate.markEndTimeMs("setDebugView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
            } else {
                List listG = p5.g(k0Var, snsDrawGestureView2.getWidth(), this.f387570q.getHeight());
                float fH = p5.h(this.f387547m.f156333g, this.f387570q.getHeight());
                SnsDrawGestureView snsDrawGestureView3 = this.f387570q;
                snsDrawGestureView3.getClass();
                SnsMethodCalculate.markStartTimeMs("setDebugDrawPointsInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
                j0 j0Var = snsDrawGestureView3.f161041i;
                j0Var.f374950a = listG;
                j0Var.f374951b = fH;
                SnsMethodCalculate.markEndTimeMs("setDebugDrawPointsInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
                this.f387570q.setWillNotDraw(false);
                this.f387570q.invalidate();
                SnsMethodCalculate.markEndTimeMs("setDebugView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void j() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        super.j();
        SnsAdInteractionTagView.b(1, 3, this.f387546i);
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void onVideoPause() {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        super.onVideoPause();
        t(this.f387543f, false);
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
    }

    public void t(vu3.d dVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("disableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
        x3.h(new j(this, z16));
        SnsMethodCalculate.markEndTimeMs("disableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness");
    }
}
