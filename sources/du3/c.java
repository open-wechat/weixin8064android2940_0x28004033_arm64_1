package du3;

import android.view.View;
import bv3.u0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import fr3.i;
import pw3.x0;

/* loaded from: classes4.dex */
public class c implements cu3.b {
    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderTopicAvatarAction");
        if (view == null || snsInfo == null || snsInfo.getAdXml() == null) {
            m2.s("SnsAd.FinderTopicAvatarAction", "the input param is invalid!!!!", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderTopicAvatarAction");
            return false;
        }
        uq3.b bVar = snsInfo.getAdXml().adAvatarFinderTopicInfo;
        if (bVar == null) {
            m2.s("SnsAd.FinderTopicAvatarAction", "the avatarFinderTopicInfo is null return false!!!!", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderTopicAvatarAction");
            return false;
        }
        boolean zA = i.a(view.getContext(), bVar.f374848a, bVar.f374849b, snsInfo, 6);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderTopicAvatarAction");
        return zA;
    }

    @Override // cu3.b
    public void b(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsAdClick snsAdClick;
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderTopicAvatarAction");
        if (dVar != null && (snsAdClick = (SnsAdClick) dVar.a("ext_sns_ad_click", null)) != null) {
            u0.a(snsAdClick, 46);
            x0.x0(snsAdClick);
        }
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderTopicAvatarAction");
    }
}
