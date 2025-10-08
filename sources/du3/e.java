package du3;

import android.view.View;
import bv3.u0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.y;
import com.tencent.mm.plugin.sns.ui.listener.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.x0;

/* loaded from: classes4.dex */
public class e implements cu3.b {
    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdWeAppAvatarAction");
        if (view == null || snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdWeAppAvatarAction");
            return false;
        }
        y yVar = snsInfo.getAdXml().weAppInfo;
        if (yVar == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdWeAppAvatarAction");
            return false;
        }
        boolean z16 = i.z(yVar.f156439a, yVar.f156440b, yVar.f156441c, snsInfo, i16);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdWeAppAvatarAction");
        return z16;
    }

    @Override // cu3.b
    public void b(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsAdClick snsAdClick;
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdWeAppAvatarAction");
        if (dVar != null && (snsAdClick = (SnsAdClick) dVar.a("ext_sns_ad_click", null)) != null) {
            u0.a(snsAdClick, 31);
            x0.x0(snsAdClick);
        }
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdWeAppAvatarAction");
    }
}
