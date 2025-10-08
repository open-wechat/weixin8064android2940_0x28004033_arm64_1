package bu3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import nr3.u4;
import pw3.x0;

/* loaded from: classes4.dex */
public final class j extends au3.a {
    public j(AdClickActionInfo adClickActionInfo) {
        this.f9308a = adClickActionInfo;
    }

    @Override // au3.a
    public boolean c(View view, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            return false;
        }
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            return false;
        }
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            return false;
        }
        Context context = view.getContext();
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            return false;
        }
        String str = adClickActionInfo.finderUsername;
        boolean z16 = x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = adClickActionInfo.X;
        String str4 = str3 == null ? "" : str3;
        int iC = u4.c(adClickActionInfo.f152819a);
        String strV = x0.V(snsInfo);
        fr3.h.c(strV, str2, str4, new h(this, strV, snsInfo, i16, str2, str4, iC, dVar, context, adClickActionInfo));
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        return true;
    }
}
