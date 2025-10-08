package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z2 f161449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(z2 z2Var) {
        super(1);
        this.f161449d = z2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$onOpenChanged$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$onOpenChanged$1");
        z2 z2Var = this.f161449d;
        if (zBooleanValue && z2Var.j() != 1 && z2Var.j() != 2) {
            SnsMethodCalculate.markStartTimeMs("setOpenState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            z2Var.f161458e = 2;
            SnsMethodCalculate.markEndTimeMs("setOpenState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            SnsMethodCalculate.markStartTimeMs("getOnScrollCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            v2 v2Var = z2Var.f161459f;
            SnsMethodCalculate.markEndTimeMs("getOnScrollCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            if (v2Var != null) {
                v2Var.c(z2Var.j(), true);
            }
        } else if (!zBooleanValue && z2Var.j() != 0 && z2Var.j() != 3) {
            SnsMethodCalculate.markStartTimeMs("setOpenState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            z2Var.f161458e = 3;
            SnsMethodCalculate.markEndTimeMs("setOpenState", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            SnsMethodCalculate.markStartTimeMs("getOnScrollCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            v2 v2Var2 = z2Var.f161459f;
            SnsMethodCalculate.markEndTimeMs("getOnScrollCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            if (v2Var2 != null) {
                v2Var2.c(z2Var.j(), true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$onOpenChanged$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$onOpenChanged$1");
        return f0Var;
    }
}
