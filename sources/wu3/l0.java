package wu3;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes4.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    public final Point a(Context context, uq3.r rVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("getSlidePagViewSize", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
        if (context == null || rVar == null) {
            Point point = new Point(0, 0);
            SnsMethodCalculate.markEndTimeMs("getSlidePagViewSize", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
            return point;
        }
        if (!c(rVar)) {
            Point point2 = new Point(0, 0);
            SnsMethodCalculate.markEndTimeMs("getSlidePagViewSize", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
            return point2;
        }
        float f16 = (i16 * 2.0f) / 3.0f;
        Point point3 = new Point((int) ((rVar.f375014b * f16) / rVar.f375015c), (int) f16);
        SnsMethodCalculate.markEndTimeMs("getSlidePagViewSize", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
        return point3;
    }

    public final boolean b(m mVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("hasPagAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
        if (mVar == null) {
            SnsMethodCalculate.markEndTimeMs("hasPagAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
            return false;
        }
        boolean zC = c(mVar.e());
        boolean z17 = c(mVar.g()) && c(mVar.h());
        if (z16) {
            if (zC) {
                SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
                m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:3", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, 3);
                SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            } else {
                SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
                m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:4", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, 4);
                SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            }
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
                m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:5", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, 5);
                SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            } else {
                SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
                m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:6", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, 6);
                SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            }
        }
        boolean z18 = zC || z17;
        SnsMethodCalculate.markEndTimeMs("hasPagAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
        return z18;
    }

    public final boolean c(uq3.r rVar) {
        SnsMethodCalculate.markStartTimeMs("isValidAnimPagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
        boolean z16 = (rVar == null || rVar.f375014b <= 0 || rVar.f375015c <= 0 || TextUtils.isEmpty(rVar.pagUrl) || TextUtils.isEmpty(rVar.f375013a)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isValidAnimPagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
        return z16;
    }
}
