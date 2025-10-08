package au3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class a implements zt3.c {

    /* renamed from: a */
    public AdClickActionInfo f9308a;

    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AbsAdActionButtonClick");
        if (snsInfo == null || snsInfo.getAdXml() == null) {
            m2.s("SnsAd.AdActionButtonClick", "the sns info or adxml is null!!!", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AbsAdActionButtonClick");
            return false;
        }
        AdClickActionInfo adClickActionInfo = this.f9308a;
        if (adClickActionInfo != null) {
            try {
                boolean zC = c(view, i16, snsInfo, adClickActionInfo, dVar);
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AbsAdActionButtonClick");
                return zC;
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AbsAdActionButtonClick");
        return false;
    }

    public abstract boolean c(View view, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, zt3.d dVar);
}
