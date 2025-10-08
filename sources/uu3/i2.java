package uu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f375838d;

    public i2(m2 m2Var) {
        this.f375838d = m2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdClickActionInfo adClickActionInfo;
        AdClickActionInfo adClickActionInfo2;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateActionBtnText$1");
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        if (o3VarFa != null) {
            m2 m2Var = this.f375838d;
            ADXml.AdCardActionBtnInfo adCardActionBtnInfoS = m2Var.S();
            String str = null;
            if (!x8.K0((adCardActionBtnInfoS == null || (adClickActionInfo2 = adCardActionBtnInfoS.clickActionInfo) == null) ? null : adClickActionInfo2.M)) {
                ADXml.AdCardActionBtnInfo adCardActionBtnInfoS2 = m2Var.S();
                if (adCardActionBtnInfoS2 != null && (adClickActionInfo = adCardActionBtnInfoS2.clickActionInfo) != null) {
                    str = adClickActionInfo.M;
                }
                if (str == null) {
                    str = "";
                }
                com.tencent.mm.sdk.platformtools.x3.h(new h2(o3VarFa.n(str, true), m2Var));
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateActionBtnText$1");
    }
}
