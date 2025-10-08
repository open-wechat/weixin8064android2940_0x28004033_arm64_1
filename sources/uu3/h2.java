package uu3;

import android.widget.Button;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f375808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375809e;

    public h2(com.tencent.mm.storage.d3 d3Var, m2 m2Var) {
        this.f375808d = d3Var;
        this.f375809e = m2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateActionBtnText$1$1");
        m2 m2Var = this.f375809e;
        com.tencent.mm.storage.d3 d3Var = this.f375808d;
        if (d3Var == null || !d3Var.u2()) {
            Button buttonR = m2Var.R();
            if (buttonR != null) {
                ADXml.AdCardActionBtnInfo adCardActionBtnInfoS = m2Var.S();
                buttonR.setText(adCardActionBtnInfoS != null ? adCardActionBtnInfoS.btnTitle : null);
            }
        } else {
            Button buttonR2 = m2Var.R();
            if (buttonR2 != null) {
                ADXml.AdCardActionBtnInfo adCardActionBtnInfoS2 = m2Var.S();
                if (adCardActionBtnInfoS2 != null && (adClickActionInfo = adCardActionBtnInfoS2.clickActionInfo) != null) {
                    str = adClickActionInfo.Q;
                }
                buttonR2.setText(str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateActionBtnText$1$1");
    }
}
