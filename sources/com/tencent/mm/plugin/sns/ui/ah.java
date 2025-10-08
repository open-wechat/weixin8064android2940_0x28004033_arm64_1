package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ah implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsHeader f158012d;

    public ah(SnsHeader snsHeader) {
        this.f158012d = snsHeader;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeader$6");
        Integer num = (Integer) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeader$6");
        int iIntValue = num.intValue();
        SnsHeader snsHeader = this.f158012d;
        com.tencent.mm.plugin.sns.ui.widget.z2 z2VarC = SnsHeader.c(snsHeader);
        z2VarC.getClass();
        SnsMethodCalculate.markStartTimeMs("getOpenTarget", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        int i16 = z2VarC.f161456c;
        SnsMethodCalculate.markEndTimeMs("getOpenTarget", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        if (iIntValue != i16) {
            com.tencent.mm.plugin.sns.ui.widget.z2 z2VarC2 = SnsHeader.c(snsHeader);
            int iIntValue2 = num.intValue();
            z2VarC2.getClass();
            SnsMethodCalculate.markStartTimeMs("setOpenTarget", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            z2VarC2.f161456c = iIntValue2;
            com.tencent.mm.plugin.sns.ui.widget.o oVar = z2VarC2.f161462i;
            oVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setOpenTarget", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
            oVar.f161368b = iIntValue2;
            SnsMethodCalculate.markEndTimeMs("setOpenTarget", "com.tencent.mm.plugin.sns.ui.widget.OpenScroller");
            SnsMethodCalculate.markEndTimeMs("setOpenTarget", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            SnsHeader.c(snsHeader).i(false);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeader$6");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeader$6");
        return null;
    }
}
