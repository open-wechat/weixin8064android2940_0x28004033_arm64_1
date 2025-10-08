package eu3;

import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import mt3.a1;
import pw3.l0;
import pw3.x0;
import zt3.c;
import zt3.d;

/* loaded from: classes4.dex */
public abstract class a implements c {
    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
            return false;
        }
        ADXml adXml = snsInfo.getAdXml();
        if (adXml == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
            return false;
        }
        try {
            boolean zC = c(view, i16, snsInfo, adXml, dVar);
            if (zC) {
                e(i16, snsInfo, dVar);
            }
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
            return zC;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
            return false;
        }
    }

    public abstract boolean c(View view, int i16, SnsInfo snsInfo, ADXml aDXml, d dVar);

    public abstract int d();

    public void e(int i16, SnsInfo snsInfo, d dVar) {
        a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("reportSnsAdClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
        SnsMethodCalculate.markStartTimeMs("getSnsAdClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
        SnsAdClick snsAdClick = null;
        if (dVar == null || (a1Var = (a1) dVar.a("snsAdStatistic", null)) == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
        } else {
            if (dVar.containsKey("flipStatus")) {
                snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 22, d(), ((Integer) dVar.a("flipStatus", 0)).intValue());
            } else {
                snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 22, d());
            }
            l0.e(snsAdClick, a1Var, snsInfo, 22);
            SnsMethodCalculate.markEndTimeMs("getSnsAdClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
        }
        if (snsAdClick != null) {
            x0.x0(snsAdClick);
        }
        SnsMethodCalculate.markEndTimeMs("reportSnsAdClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AbsMaterialClickAction");
    }
}
