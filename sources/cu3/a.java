package cu3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import du3.e;
import zt3.c;
import zt3.d;

/* loaded from: classes4.dex */
public class a extends zt3.b {
    @Override // zt3.b
    public void c(c cVar, View view, int i16, SnsInfo snsInfo, d dVar) {
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        b bVar = (b) cVar;
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        if (bVar != null) {
            bVar.b(view, i16, snsInfo, dVar);
        }
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
    }

    @Override // zt3.b
    public c d(SnsInfo snsInfo, d dVar) {
        SnsMethodCalculate.markStartTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        SnsMethodCalculate.markStartTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        c dVar2 = null;
        if (snsInfo == null || snsInfo.getAdXml() == null) {
            m2.s("SnsAd.AdAvatarClicker", "the sns info or adxml is null!!!", null);
            SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        } else {
            int i16 = snsInfo.getAdXml().headClickType;
            if (i16 == 2) {
                dVar2 = new du3.a();
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
            } else if (i16 == 3) {
                dVar2 = new e();
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
            } else if (i16 == 4) {
                dVar2 = new du3.b();
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
            } else if (i16 == 5) {
                dVar2 = new du3.c();
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
            } else if (i16 == 6) {
                dVar2 = new du3.d();
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
            } else {
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.AdAvatarActionWrapper");
        return dVar2;
    }
}
