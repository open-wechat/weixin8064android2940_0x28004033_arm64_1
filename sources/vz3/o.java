package vz3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.nd;
import com.tencent.mm.plugin.sns.ui.sd;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView;
import com.tencent.mm.plugin.sns.ui.widget.b1;
import com.tencent.mm.sdk.platformtools.m2;
import mt3.a1;
import org.json.JSONException;
import rd5.t0;

/* loaded from: classes4.dex */
public class o extends c {

    /* renamed from: q, reason: collision with root package name */
    public SnsAdTouchProgressView f387573q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f387574r;

    /* renamed from: s, reason: collision with root package name */
    public sd f387575s;

    /* renamed from: t, reason: collision with root package name */
    public final b1 f387576t = new n(this);

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r12.f156427b <= r6) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    @Override // vz3.c, vz3.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r10, com.tencent.mm.plugin.sns.storage.SnsInfo r11, com.tencent.mm.plugin.sns.storage.n r12, android.view.ViewGroup.LayoutParams r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz3.o.a(int, com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.plugin.sns.storage.n, android.view.ViewGroup$LayoutParams):void");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        if (this.f387573q == null) {
            this.f387573q = (SnsAdTouchProgressView) ((ViewStub) dVar.f386235z.findViewById(R.id.n5s)).inflate();
        } else {
            m2.e("LongPressAdBusiness", "buildContent many times", null);
        }
        if (this.f387574r == null) {
            View viewInflate = ((ViewStub) dVar.f386235z.findViewById(R.id.f39396kf)).inflate();
            this.f387574r = (ViewGroup) viewInflate;
        } else {
            m2.e("LongPressAdBusiness", "buildContent many times2", null);
        }
        this.f387573q.setVisibility(8);
        sd sdVar = new sd(this.f387541d, this.f387573q, dVar.f386224o, this.f387548n == 0 ? 1 : 2, this.f387574r);
        this.f387575s = sdVar;
        b1 b1Var = this.f387576t;
        SnsMethodCalculate.markStartTimeMs("setOnActionListener", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        sdVar.f160562o = b1Var;
        SnsMethodCalculate.markEndTimeMs("setOnActionListener", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
        sd sdVar = this.f387575s;
        sdVar.getClass();
        SnsMethodCalculate.markStartTimeMs("checkLongPressGesture", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        if (sdVar.f160556i) {
            ((t0) t0.f344539d).B(new nd(sdVar, j16));
            SnsMethodCalculate.markEndTimeMs("checkLongPressGesture", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        } else {
            SnsMethodCalculate.markEndTimeMs("checkLongPressGesture", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void j() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
        super.j();
        SnsAdInteractionTagView.b(2, 3, this.f387546i);
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void onVideoPause() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
        super.onVideoPause();
        this.f387575s.d();
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
    }
}
