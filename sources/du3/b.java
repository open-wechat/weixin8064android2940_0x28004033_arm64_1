package du3;

import android.content.Context;
import android.view.View;
import bv3.u0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nr3.u4;
import pw3.x0;
import uq3.l0;
import ux1.o;

/* loaded from: classes4.dex */
public class b implements cu3.b {
    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
        if (view == null || snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
            return false;
        }
        l0 l0Var = snsInfo.getAdXml().adHeadFinderProfile;
        if (l0Var == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
            return false;
        }
        try {
            Context context = view.getContext();
            if (context != null && snsInfo.getAdInfo(i16) != null) {
                ADXml adXml = snsInfo.getAdXml();
                SnsMethodCalculate.markStartTimeMs("isAvatarToFinderProfile", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
                boolean z16 = (adXml == null || adXml.headClickType != 4 || adXml.adHeadFinderProfile == null) ? false : true;
                SnsMethodCalculate.markEndTimeMs("isAvatarToFinderProfile", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
                if (z16) {
                    boolean zG = u4.g(context, l0Var.f374977a, snsInfo.getAdInfo(i16).uxInfo, x0.t0(snsInfo.field_snsId), 1);
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
                    return zG;
                }
            }
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
            return false;
        } catch (Throwable th6) {
            m2.e("HABBYGE-MALI.AdFinderProfileAvatarAction", "doAction exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
            return false;
        }
    }

    @Override // cu3.b
    public void b(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        ADXml adXml;
        l0 l0Var;
        SnsAdClick snsAdClick;
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
        SnsMethodCalculate.markStartTimeMs("reportAd", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("reportAd", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
        } else {
            try {
                adXml = snsInfo.getAdXml();
                l0Var = adXml.adHeadFinderProfile;
            } catch (Exception e16) {
                Object[] objArr = {e16.getMessage()};
                int i17 = uk.b.f373543a;
                m2.n("HABBYGE-MALI.AdFinderProfileAvatarAction", e16, "reportAd crash: %s", objArr);
            }
            if (l0Var == null) {
                SnsMethodCalculate.markEndTimeMs("reportAd", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
            } else {
                String str = l0Var.f374977a;
                String strT0 = x0.t0(snsInfo.field_snsId);
                if (adXml.adFinderInfo == null) {
                    String str2 = adXml.adHeadFinderProfile.f374978b;
                }
                o.f376758a.f(u4.l(snsInfo.getUxinfo(), strT0, 1), str);
                SnsMethodCalculate.markEndTimeMs("reportAd", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
            }
        }
        if (dVar != null && (snsAdClick = (SnsAdClick) dVar.a("ext_sns_ad_click", null)) != null) {
            u0.a(snsAdClick, 41);
            x0.x0(snsAdClick);
        }
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdFinderProfileAvatarAction");
    }
}
