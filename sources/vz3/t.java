package vz3;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.ViewStub;
import aw3.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mt3.a1;
import pw3.x0;

/* loaded from: classes4.dex */
public class t extends c {

    /* renamed from: q, reason: collision with root package name */
    public TwistCoverView f387590q;

    /* renamed from: r, reason: collision with root package name */
    public final v f387591r = new s(this);

    @Override // vz3.c, vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        TwistCoverView twistCoverView;
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
        super.a(i16, snsInfo, nVar, layoutParams);
        SnsInfo snsInfo2 = this.f387546i;
        if (snsInfo2 != null && (twistCoverView = this.f387590q) != null) {
            int i17 = this.f387543f.T.f386201a == 0 ? 1 : 2;
            com.tencent.mm.plugin.sns.storage.r rVar = snsInfo2.getAdXml().adTwistInfo;
            twistCoverView.getClass();
            SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            twistCoverView.f154133i = rVar;
            twistCoverView.f154132h = snsInfo2;
            twistCoverView.f154140s = i17;
            if (twistCoverView.f154133i != null && snsInfo2 != null) {
                m2.j("TwistCoverView", "initData, id=" + x0.t0(snsInfo2.field_snsId) + ", twistInfo=" + twistCoverView.f154133i + ", scene=" + i17, null);
                twistCoverView.getContext();
                SnsMethodCalculate.markStartTimeMs("initSensor", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                if (twistCoverView.f154134m == null) {
                    sr3.g gVar = new sr3.g();
                    twistCoverView.f154134m = gVar;
                    SnsMethodCalculate.markStartTimeMs("setOnTwistDegreeChangeListener", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
                    sr3.b bVar = gVar.f358395a;
                    if (bVar != null) {
                        bVar.a(twistCoverView.A);
                    }
                    SnsMethodCalculate.markEndTimeMs("setOnTwistDegreeChangeListener", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
                    sr3.g gVar2 = twistCoverView.f154134m;
                    gVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("isSensorSupported", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
                    boolean z16 = gVar2.f358395a != null;
                    SnsMethodCalculate.markEndTimeMs("isSensorSupported", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
                    twistCoverView.f154145x = z16;
                    m2.j("TwistCoverView", "initSensor, isSensorOk=" + twistCoverView.f154145x, null);
                }
                SnsMethodCalculate.markEndTimeMs("initSensor", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            }
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            this.f387543f.f386224o.f158536g.setTimerInterval(300);
        }
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
        super.c();
        TwistCoverView twistCoverView = this.f387590q;
        if (twistCoverView != null) {
            twistCoverView.setSensorEnabled(false);
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        if (this.f387590q == null) {
            ViewStub viewStub = (ViewStub) dVar.f386235z.findViewById(R.id.nca);
            if (viewStub != null) {
                this.f387590q = (TwistCoverView) viewStub.inflate();
            } else {
                m2.e("TwistAdBusiness", "coverStub==null", null);
            }
        }
        TwistCoverView twistCoverView = this.f387590q;
        if (twistCoverView != null) {
            twistCoverView.setTwistActionListener(this.f387591r);
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
        if (this.f387542e == null || this.f387546i == null) {
            SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
            return;
        }
        TwistCoverView twistCoverView = this.f387590q;
        if (twistCoverView != null) {
            twistCoverView.getClass();
            SnsMethodCalculate.markStartTimeMs("checkShow", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.arg1 = (int) j16;
            Handler handler = twistCoverView.f154146y;
            handler.removeMessages(1);
            handler.sendMessageDelayed(messageObtain, 50L);
            SnsMethodCalculate.markEndTimeMs("checkShow", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void onVideoPause() {
        TwistCoverView twistCoverView;
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
        super.onVideoPause();
        if (this.f387546i != null && (twistCoverView = this.f387590q) != null) {
            twistCoverView.getClass();
            SnsMethodCalculate.markStartTimeMs("onPlayerPaused", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            if (twistCoverView.f154133i == null) {
                SnsMethodCalculate.markEndTimeMs("onPlayerPaused", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            } else {
                m2.j("TwistCoverView", "onPlayerPaused", null);
                twistCoverView.f154138q = true;
                twistCoverView.setSensorEnabled(false);
                twistCoverView.f();
                twistCoverView.f154146y.removeMessages(1);
                SnsMethodCalculate.markEndTimeMs("onPlayerPaused", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
    }
}
