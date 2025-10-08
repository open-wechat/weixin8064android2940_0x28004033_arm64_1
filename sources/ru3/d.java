package ru3;

import android.content.Context;
import android.util.Pair;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import mx3.z0;
import oh5.l;
import tv0.y;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a */
    public static final d f349684a = new d();

    public final l a(boolean z16, SnsInfo snsInfo, ADXml aDXml, int i16, TimeLineObject timeLineObject, Context context) {
        l lVar;
        l lVar2;
        l lVar3;
        SnsMethodCalculate.markStartTimeMs("getAdNormalVideoElementWHPair", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalItemHelper");
        SnsMethodCalculate.markStartTimeMs("getVideoWHPair1", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalItemHelper");
        if (z16) {
            if ((snsInfo != null ? snsInfo.getAdXml().verticalVideoDisplayType : 0) == 1) {
                Pair pairM = y.m(context);
                o.f(pairM, "getTimelineVerticalSightAdSize(...)");
                lVar = new l(pairM.first, pairM.second);
            } else {
                Pair pairK = y.k(timeLineObject, context, false);
                o.f(pairK, "getTimelineSightSize(...)");
                lVar = new l(pairK.first, pairK.second);
            }
            StringBuilder sb6 = new StringBuilder("fillItem: isVerticalAdVideo is true, snsId is ");
            sb6.append(snsInfo != null ? Long.valueOf(snsInfo.field_snsId) : "");
            sb6.append(", showW is ");
            sb6.append(((Number) lVar.f319907d).intValue());
            sb6.append(", showH is ");
            sb6.append(((Number) lVar.f319908e).intValue());
            m2.j("AdNormalItemHelper", sb6.toString(), null);
        } else {
            Pair pairK2 = y.k(timeLineObject, context, true);
            o.f(pairK2, "getTimelineSightSize(...)");
            lVar = new l(pairK2.first, pairK2.second);
        }
        SnsMethodCalculate.markEndTimeMs("getVideoWHPair1", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalItemHelper");
        StringBuilder sb7 = new StringBuilder("fillItem: set value to pair first time, isVerticalAdVideo is ");
        sb7.append(z16);
        sb7.append(", snsId is ");
        sb7.append(snsInfo == null ? "" : snsInfo);
        sb7.append(", pair first is ");
        sb7.append(((Number) lVar.f319907d).intValue());
        sb7.append(", pair second is ");
        sb7.append(((Number) lVar.f319908e).intValue());
        m2.j("AdNormalItemHelper", sb7.toString(), null);
        SnsMethodCalculate.markStartTimeMs("getVideoWHPair2", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalItemHelper");
        if (aDXml == null || aDXml.adMediaDisplayWidth <= 0.0f || aDXml.adMediaDisplayHeight <= 0.0f) {
            lVar2 = lVar;
        } else {
            g0.INSTANCE.y(2021, 1);
            float fO = z0.o(aDXml.adMediaDisplayWidth, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
            l lVar4 = lVar;
            float fO2 = z0.o(aDXml.adMediaDisplayHeight, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
            StringBuilder sb8 = new StringBuilder("fillItem: set value to pair second time previously, isVerticalAdVideo is ");
            sb8.append(z16);
            sb8.append(", snsId is ");
            sb8.append(snsInfo != null ? Long.valueOf(snsInfo.field_snsId) : "");
            sb8.append(", adMediaWidth is ");
            sb8.append(fO);
            sb8.append(", adMediaHeight is ");
            sb8.append(fO2);
            m2.j("AdNormalItemHelper", sb8.toString(), null);
            int i17 = aDXml.adMediaDisplayMode;
            if (i17 == 0) {
                if (fO >= ((i16 - is4.a.b(context, 50)) - is4.a.b(context, 12)) - is4.a.b(context, 12)) {
                    fO = ((i16 - is4.a.b(context, 50)) - is4.a.b(context, 12)) - is4.a.b(context, 12);
                    fO2 = (int) ((aDXml.adMediaDisplayHeight * fO) / aDXml.adMediaDisplayWidth);
                }
                lVar2 = new l(Integer.valueOf((int) fO), Integer.valueOf((int) fO2));
            } else {
                if (i17 == 1) {
                    int iB = (((i16 - is4.a.b(context, 50)) - is4.a.b(context, 50)) - is4.a.b(context, 12)) - is4.a.b(context, 12);
                    lVar3 = new l(Integer.valueOf(iB), Integer.valueOf((int) ((iB * aDXml.adMediaDisplayHeight) / aDXml.adMediaDisplayWidth)));
                } else if (i17 == 2) {
                    int iB2 = ((i16 - is4.a.b(context, 50)) - is4.a.b(context, 12)) - is4.a.b(context, 12);
                    lVar3 = new l(Integer.valueOf(iB2), Integer.valueOf((int) ((iB2 * aDXml.adMediaDisplayHeight) / aDXml.adMediaDisplayWidth)));
                } else {
                    lVar2 = lVar4;
                }
                lVar2 = lVar3;
            }
            StringBuilder sb9 = new StringBuilder("fillItem: set value to pair second time, isVerticalAdVideo is ");
            sb9.append(z16);
            sb9.append(", snsId is ");
            sb9.append(snsInfo != null ? Long.valueOf(snsInfo.field_snsId) : "");
            sb9.append(", pair first is ");
            sb9.append(((Number) lVar2.f319907d).intValue());
            sb9.append(", pair second is ");
            sb9.append(((Number) lVar2.f319908e).intValue());
            m2.j("AdNormalItemHelper", sb9.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getVideoWHPair2", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalItemHelper");
        SnsMethodCalculate.markEndTimeMs("getAdNormalVideoElementWHPair", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalItemHelper");
        return lVar2;
    }
}
