package bu3;

import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import bv3.u0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import mt3.x;
import nr3.u4;
import pw3.x0;
import tw4.u7;

/* loaded from: classes4.dex */
public class l extends au3.a {
    public l(AdClickActionInfo adClickActionInfo) {
        this.f9308a = adClickActionInfo;
    }

    @Override // au3.a
    public boolean c(View view, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
        m2.j("SnsAd.AdFinderLiveRoomClick.AdFinderLiveClick", "AdFinderLiveRoomClick doClick, source=" + i16, null);
        g0.INSTANCE.y(1837, 21);
        if (view == null || adClickActionInfo == null || snsInfo == null) {
            m2.e("SnsAd.AdFinderLiveRoomClick.AdFinderLiveClick", "info null", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            return false;
        }
        Context context = view.getContext();
        if (context == null) {
            m2.e("SnsAd.AdFinderLiveRoomClick.AdFinderLiveClick", "context null", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            return false;
        }
        String strV = x0.V(snsInfo);
        long jG = x.g(adClickActionInfo, strV);
        SnsMethodCalculate.markStartTimeMs("isFinderRoomInfoValid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = !x8.N0(adClickActionInfo.finderUsername, adClickActionInfo.finderLiveId, adClickActionInfo.f152824c0, adClickActionInfo.f152826d0);
        SnsMethodCalculate.markEndTimeMs("isFinderRoomInfoValid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (!z16) {
            m2.j("SnsAd.AdFinderLiveRoomClick.AdFinderLiveClick", "doClick, but clickActionInfo finderInfo invalid", null);
            e((SnsAdClick) dVar.a("snsAdClick", null), adClickActionInfo, jG);
            SnsMethodCalculate.markStartTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            try {
                u7.g(context, "\u8fdb\u5165\u76f4\u64ad\u95f4\u5931\u8d25");
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            return true;
        }
        e((SnsAdClick) dVar.a("snsAdClick", null), adClickActionInfo, jG);
        SnsMethodCalculate.markStartTimeMs("requestLiveStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
        try {
            iu3.g.e().b(i16, snsInfo);
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("requestLiveStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
        String strL = u4.l(snsInfo.getUxinfo(), strV, u4.c(adClickActionInfo.f152819a));
        ux1.o.f376758a.f(strL, adClickActionInfo.finderUsername);
        m2.j("SnsAd.AdFinderLiveRoomClick.AdFinderLiveClick", "doClick, setSnsAdData, snsAdInfo=" + strL + ", finderUsername=" + adClickActionInfo.finderUsername + ", clickActionType=" + adClickActionInfo.f152821b + ", adFinderLivingProductId=" + jG, null);
        ArrayMap arrayMap = new ArrayMap();
        Boolean bool = Boolean.TRUE;
        arrayMap.put("is_from_ad", bool);
        arrayMap.put("key_extra_info", strL);
        if (adClickActionInfo.f152821b == 24) {
            arrayMap.put("key_auto_open_shopping_list", bool);
            g0.INSTANCE.y(1837, 8);
        } else if (x.i(jG)) {
            arrayMap.put("key_product_id", Long.valueOf(jG));
            g0.INSTANCE.y(1837, 9);
        }
        fr3.h.e(context, adClickActionInfo.finderUsername, adClickActionInfo.finderLiveId, adClickActionInfo.f152824c0, adClickActionInfo.f152826d0, arrayMap, strV, new k(this, jG, context));
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
        return true;
    }

    public void d(View view, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doJumpFinderLiveProductList", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
        c(view, i16, snsInfo, adClickActionInfo, dVar);
        SnsMethodCalculate.markEndTimeMs("doJumpFinderLiveProductList", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
    }

    public final void e(SnsAdClick snsAdClick, AdClickActionInfo adClickActionInfo, long j16) {
        SnsMethodCalculate.markStartTimeMs("setClickAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
        if (snsAdClick == null || adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("setClickAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            return;
        }
        if (adClickActionInfo.f152821b == 24) {
            u0.a(snsAdClick, 57);
        } else if (x.i(j16)) {
            u0.a(snsAdClick, 68);
        } else {
            u0.a(snsAdClick, 44);
        }
        SnsMethodCalculate.markEndTimeMs("setClickAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
    }
}
