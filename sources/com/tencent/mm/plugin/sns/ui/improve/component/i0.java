package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.Context;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.SnsMethodReportStruct;
import com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRepostView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import jz3.a3;
import jz3.f3;
import jz3.h3;
import jz3.i4;
import jz3.o3;
import jz3.q2;
import jz3.r3;
import jz3.z3;

/* loaded from: classes4.dex */
public final class i0 {
    public i0(kotlin.jvm.internal.i iVar) {
    }

    public final View a(Context context, int i16) {
        View f3Var;
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion");
        kotlin.jvm.internal.o.g(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i16 == 10) {
            f3Var = new f3(context);
        } else if (i16 == 100) {
            f3Var = new ImproveRepostView(context);
        } else if (i16 == 12) {
            f3Var = new jz3.c(context);
        } else if (i16 != 13) {
            switch (i16) {
                case 0:
                    f3Var = new o3(context);
                    break;
                case 1:
                    f3Var = new q2(context);
                    break;
                case 2:
                    f3Var = new r3(context);
                    break;
                case 3:
                    f3Var = new i4(context);
                    break;
                case 4:
                    f3Var = new h3(context);
                    break;
                case 5:
                    f3Var = new jz3.n0(context);
                    break;
                case 6:
                    f3Var = new jz3.a0(context);
                    break;
                case 7:
                    f3Var = new jz3.r0(context);
                    break;
                case 8:
                    f3Var = new a3(context);
                    break;
                default:
                    f3Var = new OldVersionItemView(context);
                    break;
            }
        } else {
            f3Var = new z3(context);
        }
        oz3.s sVar = oz3.s.f323521a;
        int iHashCode = f3Var.hashCode();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        SnsMethodCalculate.markStartTimeMs("createViewCost", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        sVar.a(iHashCode);
        SnsMethodReportStruct snsMethodReportStruct = (SnsMethodReportStruct) oz3.s.f323522b.get(Integer.valueOf(iHashCode));
        if (snsMethodReportStruct != null) {
            snsMethodReportStruct.f57696f = (int) jCurrentTimeMillis2;
        }
        SnsMethodCalculate.markEndTimeMs("createViewCost", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion");
        return f3Var;
    }
}
