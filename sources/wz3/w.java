package wz3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes4.dex */
public final /* synthetic */ class w extends kotlin.jvm.internal.m implements di5.s {
    public w(Object obj) {
        super(5, obj, y.class, "getClickAreaLayoutParams", "getClickAreaLayoutParams(DILcom/tencent/mm/plugin/sns/storage/AdBreakFrameClickInfo;II)Landroid/widget/FrameLayout$LayoutParams;", 0);
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String str;
        String str2;
        FrameLayout.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness$triggerReadyToMeasureViews$1$onPreDraw$2");
        double dDoubleValue = ((Number) obj).doubleValue();
        int iIntValue = ((Number) obj2).intValue();
        com.tencent.mm.plugin.sns.storage.z zVar = (com.tencent.mm.plugin.sns.storage.z) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        int iIntValue3 = ((Number) obj5).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness$triggerReadyToMeasureViews$1$onPreDraw$2");
        y yVar = (y) this.receiver;
        yVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getClickAreaLayoutParams", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((g3) yVar.f418559r.d()).getValue();
        if (zVar == null || layoutParams2 == null) {
            str = "invoke";
            str2 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness$triggerReadyToMeasureViews$1$onPreDraw$2";
            layoutParams = new FrameLayout.LayoutParams(0, 0);
            SnsMethodCalculate.markEndTimeMs("getClickAreaLayoutParams", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        } else {
            SnsMethodCalculate.markStartTimeMs("getAreaWidth", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            SnsMethodCalculate.markEndTimeMs("getAreaWidth", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            int i16 = (int) (zVar.f156447c * dDoubleValue);
            SnsMethodCalculate.markStartTimeMs("getAreaHeight", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            SnsMethodCalculate.markEndTimeMs("getAreaHeight", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            int i17 = (int) (zVar.f156448d * dDoubleValue);
            SnsMethodCalculate.markStartTimeMs("getAreaLeft", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            SnsMethodCalculate.markEndTimeMs("getAreaLeft", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            str = "invoke";
            str2 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness$triggerReadyToMeasureViews$1$onPreDraw$2";
            int i18 = (int) (zVar.f156445a * dDoubleValue);
            SnsMethodCalculate.markStartTimeMs("getAreaTop", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            SnsMethodCalculate.markEndTimeMs("getAreaTop", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            int i19 = ((int) (zVar.f156446b * dDoubleValue)) + iIntValue3;
            int i26 = (iIntValue - i17) - i19;
            if (i26 < iIntValue2) {
                i17 -= iIntValue2 - i26;
            }
            layoutParams = new FrameLayout.LayoutParams(i16, i17);
            layoutParams.leftMargin = i18 + layoutParams2.leftMargin;
            layoutParams.topMargin = i19 + layoutParams2.rightMargin;
            SnsMethodCalculate.markEndTimeMs("getClickAreaLayoutParams", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BreakFrameAdBusiness");
        }
        String str3 = str;
        String str4 = str2;
        SnsMethodCalculate.markEndTimeMs(str3, str4);
        SnsMethodCalculate.markEndTimeMs(str3, str4);
        return layoutParams;
    }
}
