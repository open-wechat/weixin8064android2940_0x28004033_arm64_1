package uu3;

import android.widget.Button;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.ua;

/* loaded from: classes4.dex */
public final class k2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ua f375874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375875e;

    public k2(ua uaVar, m2 m2Var) {
        this.f375874d = uaVar;
        this.f375875e = m2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateAddFinderBtnInfo$1$1");
        m2 m2Var = this.f375875e;
        ua uaVar = this.f375874d;
        if (uaVar != null) {
            int i16 = ((b32.s1) uaVar).field_follow_Flag;
            com.tencent.mm.sdk.platformtools.m2.j(m2Var.j(), "getFinderContact, followFlg=" + i16 + ", userName=" + ((b32.s1) uaVar).O0(), null);
            m2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("updateAddFinderBtnText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            if (i16 == 0) {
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
                        str = adClickActionInfo.f152838j0;
                    }
                    buttonR2.setText(str);
                }
            }
            SnsMethodCalculate.markEndTimeMs("updateAddFinderBtnText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(m2Var.j(), "getFinderContact, iLocalFinderContact==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateAddFinderBtnInfo$1$1");
    }
}
