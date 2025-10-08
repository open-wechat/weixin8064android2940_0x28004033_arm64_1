package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class na {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f160019a = new HashMap();

    public static int a(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("getAnimChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnimInfo");
        Integer num = (Integer) f160019a.get(i16 + "_" + j16);
        if (num == null) {
            SnsMethodCalculate.markEndTimeMs("getAnimChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnimInfo");
            return 0;
        }
        int iIntValue = num.intValue();
        SnsMethodCalculate.markEndTimeMs("getAnimChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnimInfo");
        return iIntValue;
    }

    public static void b(int i16, long j16, int i17) {
        SnsMethodCalculate.markStartTimeMs("putAnimChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnimInfo");
        f160019a.put(i16 + "_" + j16, Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("putAnimChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnimInfo");
    }
}
