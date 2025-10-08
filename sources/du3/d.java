package du3;

import android.util.Log;
import android.view.View;
import bv3.u0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.x0;

/* loaded from: classes4.dex */
public class d implements cu3.b {

    /* renamed from: a */
    public AdClickActionInfo f216174a;

    /* JADX WARN: Removed duplicated region for block: B:126:0x00f1 A[Catch: all -> 0x0134, TryCatch #0 {all -> 0x0134, blocks: (B:95:0x006a, B:99:0x0078, B:102:0x007f, B:105:0x008e, B:127:0x00f6, B:130:0x00fc, B:132:0x0102, B:134:0x0108, B:136:0x010e, B:139:0x0125, B:140:0x012b, B:109:0x0098, B:111:0x009c, B:113:0x00ae, B:116:0x00ba, B:118:0x00d0, B:120:0x00d4, B:122:0x00d8, B:125:0x00eb, B:126:0x00f1), top: B:149:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00fc A[Catch: all -> 0x0134, TRY_ENTER, TryCatch #0 {all -> 0x0134, blocks: (B:95:0x006a, B:99:0x0078, B:102:0x007f, B:105:0x008e, B:127:0x00f6, B:130:0x00fc, B:132:0x0102, B:134:0x0108, B:136:0x010e, B:139:0x0125, B:140:0x012b, B:109:0x0098, B:111:0x009c, B:113:0x00ae, B:116:0x00ba, B:118:0x00d0, B:120:0x00d4, B:122:0x00d8, B:125:0x00eb, B:126:0x00f1), top: B:149:0x006a }] */
    @Override // zt3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.view.View r18, int r19, com.tencent.mm.plugin.sns.storage.SnsInfo r20, zt3.d r21) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: du3.d.a(android.view.View, int, com.tencent.mm.plugin.sns.storage.SnsInfo, zt3.d):boolean");
    }

    @Override // cu3.b
    public void b(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdGeneralAvatarAction");
        if (view == null || snsInfo == null || snsInfo.getAdXml() == null) {
            m2.e("SnsAd.AdGeneralAvatarAction", "afterAction, view or snsInfo or adXml is null", null);
            SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdGeneralAvatarAction");
            return;
        }
        if (snsInfo.getAdInfo(i16) == null) {
            m2.e("SnsAd.AdGeneralAvatarAction", "afterAction, adInfo is null and source is " + i16, null);
            SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdGeneralAvatarAction");
            return;
        }
        AdClickActionInfo adClickActionInfo = snsInfo.getAdXml().headAdClickActionInfo;
        this.f216174a = adClickActionInfo;
        if (adClickActionInfo == null) {
            m2.e("SnsAd.AdGeneralAvatarAction", "afterAction, mHeadAdClickActionInfo is null and source is " + i16, null);
            SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdGeneralAvatarAction");
            return;
        }
        if (dVar != null) {
            try {
                SnsAdClick snsAdClick = (SnsAdClick) dVar.a("ext_sns_ad_click", null);
                if (snsAdClick != null) {
                    int i17 = this.f216174a.f152821b;
                    if (i17 == 22) {
                        u0.a(snsAdClick, 54);
                        x0.x0(snsAdClick);
                    } else if (i17 != 27) {
                        switch (i17) {
                            case 17:
                                u0.a(snsAdClick, 51);
                                x0.x0(snsAdClick);
                                break;
                            case 18:
                                u0.a(snsAdClick, 64);
                                x0.x0(snsAdClick);
                                break;
                            case 19:
                                u0.a(snsAdClick, 39);
                                x0.x0(snsAdClick);
                                break;
                        }
                    } else {
                        u0.a(snsAdClick, 65);
                        x0.x0(snsAdClick);
                    }
                }
            } catch (Throwable th6) {
                m2.e("SnsAd.AdGeneralAvatarAction", "afterAction exp=" + Log.getStackTraceString(th6), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdGeneralAvatarAction");
    }
}
