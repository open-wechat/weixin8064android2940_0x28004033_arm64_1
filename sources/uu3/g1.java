package uu3;

import android.widget.Button;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class g1 implements au3.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f375796a;

    public g1(m2 m2Var) {
        this.f375796a = m2Var;
    }

    @Override // au3.k
    public final void a(AdClickActionInfo adClickActionInfo) {
        Button buttonR;
        SnsMethodCalculate.markStartTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$mClickStateChangeListener$1");
        m2 m2Var = this.f375796a;
        if (adClickActionInfo == null || m2Var.R() == null) {
            com.tencent.mm.sdk.platformtools.m2.e(m2Var.j(), "adCardActionBtnInfo or mActionBtn is null, can not updateActionBtnTitle", null);
            SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$mClickStateChangeListener$1");
            return;
        }
        int i16 = adClickActionInfo.f152821b;
        if (i16 != 6) {
            if (i16 == 7) {
                String str = adClickActionInfo.Q;
                if (!x8.K0(str) && (buttonR = m2Var.R()) != null) {
                    buttonR.setText(str);
                }
            } else if (i16 == 13) {
                SnsMethodCalculate.markStartTimeMs("access$updateAddFinderBtnInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
                m2Var.Y();
                SnsMethodCalculate.markEndTimeMs("access$updateAddFinderBtnInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            } else if (i16 == 16 && m2Var.i() != null && adClickActionInfo.f152844m0 != null) {
                SnsInfo snsInfo = (SnsInfo) m2Var.i();
                String strD = nr3.d.d(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L), adClickActionInfo.f152844m0);
                kotlin.jvm.internal.o.d(strD);
                SnsMethodCalculate.markStartTimeMs("access$updateNewOrderUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
                m2Var.b0(strD);
                SnsMethodCalculate.markEndTimeMs("access$updateNewOrderUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            }
        } else if (!x8.K0(adClickActionInfo.f152849p)) {
            Button buttonR2 = m2Var.R();
            if (buttonR2 != null) {
                buttonR2.setTextColor(-7829368);
            }
            Button buttonR3 = m2Var.R();
            if (buttonR3 != null) {
                buttonR3.setText(adClickActionInfo.f152849p);
            }
            Button buttonR4 = m2Var.R();
            if (buttonR4 != null) {
                buttonR4.setEnabled(false);
            }
            Button buttonR5 = m2Var.R();
            if (buttonR5 != null) {
                p4.f375976a.t(buttonR5, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$mClickStateChangeListener$1");
    }
}
