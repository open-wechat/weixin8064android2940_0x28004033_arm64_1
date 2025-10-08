package fu3;

import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.qh;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.a8;
import fr3.h;
import iu3.g;
import nr3.u4;
import pp2.i9;
import pp2.qa;
import pw3.x0;
import tw4.u7;
import uq3.b0;
import ux1.o;
import yc2.u1;
import zt3.d;

/* loaded from: classes4.dex */
public class c extends eu3.a {
    @Override // eu3.a
    public boolean c(View view, int i16, SnsInfo snsInfo, ADXml aDXml, d dVar) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
        m2.j("SnsAd.FinderLiveClick.AdFinderLiveClick", "AdFinderLiveRoomClick doClick, source=" + i16, null);
        g0.INSTANCE.y(1837, 20);
        b0 b0Var = aDXml.adFinderLiveInfo;
        boolean z16 = false;
        if (view == null || snsInfo == null) {
            m2.e("SnsAd.FinderLiveClick.AdFinderLiveClick", "info null", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            return false;
        }
        Context context = view.getContext();
        if (context == null) {
            m2.e("SnsAd.FinderLiveClick.AdFinderLiveClick", "context null", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isFinderRoomInfoValid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (b0Var != null && !x8.N0(b0Var.f374850a, b0Var.f374851b, b0Var.f374852c, b0Var.f374853d)) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isFinderRoomInfoValid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (!z16) {
            m2.j("SnsAd.FinderLiveClick.AdFinderLiveClick", "doClick, but finderLiveInfo invalid", null);
            SnsMethodCalculate.markStartTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            try {
                u7.g(context, "\u8fdb\u5165\u76f4\u64ad\u95f4\u5931\u8d25");
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            return true;
        }
        String strV = x0.V(snsInfo);
        SnsMethodCalculate.markStartTimeMs("requestLiveStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
        try {
            g.e().b(i16, snsInfo);
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("requestLiveStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
        String strL = u4.l(snsInfo.getUxinfo(), strV, 3);
        o.f376758a.f(strL, b0Var.f374850a);
        m2.j("SnsAd.FinderLiveClick.AdFinderLiveClick", "doClick, setSnsAdData, snsAdInfo=" + strL + ", finderUsername=" + b0Var.f374850a, null);
        Object tag = view.getTag();
        int i17 = snsInfo.localid;
        if (tag instanceof qh) {
            i17 = ((qh) tag).f160375c;
        }
        ((a8) ((i9) n0.c(i9.class))).getClass();
        m mVarC = n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.Le((qa) mVarC, snsInfo.field_snsId, x8.E1(b0Var.f374851b), b0Var.f374850a, i17, 0L, u1.f434591n, "37", null, 0, null, 384, null);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("is_from_ad", Boolean.TRUE);
        arrayMap.put("key_extra_info", strL);
        h.e(context, b0Var.f374850a, b0Var.f374851b, b0Var.f374852c, b0Var.f374853d, arrayMap, strV, new b(this, context));
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
        return true;
    }

    @Override // eu3.a
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getActionType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
        SnsMethodCalculate.markEndTimeMs("getActionType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
        return 44;
    }
}
