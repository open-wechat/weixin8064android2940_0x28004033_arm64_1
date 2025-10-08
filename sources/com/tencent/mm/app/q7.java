package com.tencent.mm.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.VASPerformanceStruct;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.Objects;
import java.util.Set;
import wq4.tj6;

/* loaded from: classes11.dex */
public final class q7 implements s45.f {
    @Override // s45.f
    public void a(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("MicroMsg.VAS.reportId")) == null) {
            stringExtra = "";
        }
        if (wk5.n0.K(stringExtra)) {
            return;
        }
        Objects.toString(intent);
        tj6 tj6VarE = e(stringExtra);
        if (tj6VarE != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - tj6VarE.f410822n;
            if (jCurrentTimeMillis > 0) {
                tj6VarE.f410821m = jCurrentTimeMillis;
            }
            VASPerformanceStruct vASPerformanceStruct = new VASPerformanceStruct();
            vASPerformanceStruct.f58621d = vASPerformanceStruct.b("SrcPageName", tj6VarE.f410815d, true);
            vASPerformanceStruct.f58622e = vASPerformanceStruct.b("DestPageName", tj6VarE.f410816e, true);
            vASPerformanceStruct.f58623f = tj6VarE.f410817f;
            vASPerformanceStruct.f58624g = tj6VarE.f410818g;
            vASPerformanceStruct.f58625h = tj6VarE.f410819h;
            vASPerformanceStruct.f58626i = tj6VarE.f410820i;
            vASPerformanceStruct.f58627j = tj6VarE.f410821m;
            vASPerformanceStruct.k();
            r7 r7Var = r7.f51158b;
            if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
                Integer numValueOf = Integer.valueOf(vASPerformanceStruct.g());
                String strN = vASPerformanceStruct.n();
                kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VAS.WxVAS", "report%s %s", numValueOf, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
            }
            try {
                qr.c1 c1Var = (qr.c1) bv4.n0.c(qr.c1.class);
                String strConcat = "vasReport".concat(stringExtra);
                ((so3.r) c1Var).getClass();
                if (strConcat != null) {
                }
            } catch (Throwable unused) {
            }
            if (intent != null) {
                intent.removeExtra("MicroMsg.VAS.reportId");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s45.f
    public void b(Intent intent, Context context, boolean z16) {
        String className;
        String className2;
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            return;
        }
        String name = context.getClass().getName();
        ComponentName component = intent.getComponent();
        String str = "";
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        Set set = r7.f51161e;
        int i16 = 0;
        if ((ph5.n0.M(set, name) || ph5.n0.M(set, className)) == true) {
            intent.toString();
            context.toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = String.valueOf(jCurrentTimeMillis);
            intent.putExtra("MicroMsg.VAS.reportId", strValueOf);
            tj6 tj6Var = new tj6();
            tj6Var.f410822n = jCurrentTimeMillis;
            tj6Var.f410815d = context.getClass().getName();
            ComponentName component2 = intent.getComponent();
            if (component2 != null && (className2 = component2.getClassName()) != null) {
                str = className2;
            }
            tj6Var.f410816e = str;
            VASActivity vASActivity = context instanceof VASActivity ? (VASActivity) context : null;
            if (vASActivity != null && vASActivity.isVASValid()) {
                i16 = 1;
            }
            tj6Var.f410817f = i16;
            tj6Var.f410818g = MMFragmentActivity.isVASActivity(intent) ? 1 : 0;
            f(tj6Var, strValueOf);
        }
    }

    @Override // s45.f
    public void c(Intent intent, long j16) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("MicroMsg.VAS.reportId")) == null) {
            stringExtra = "";
        }
        if (wk5.n0.K(stringExtra)) {
            return;
        }
        Objects.toString(intent);
        tj6 tj6VarE = e(stringExtra);
        if (tj6VarE != null) {
            long j17 = j16 - tj6VarE.f410822n;
            if (j17 > 0) {
                tj6VarE.f410820i = j17;
            }
            f(tj6VarE, stringExtra);
        }
    }

    @Override // s45.f
    public void d(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("MicroMsg.VAS.reportId")) == null) {
            stringExtra = "";
        }
        if (wk5.n0.K(stringExtra)) {
            return;
        }
        Objects.toString(intent);
        tj6 tj6VarE = e(stringExtra);
        if (tj6VarE != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - tj6VarE.f410822n;
            if (jCurrentTimeMillis > 0) {
                tj6VarE.f410819h = jCurrentTimeMillis;
            }
            f(tj6VarE, stringExtra);
        }
    }

    public final tj6 e(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        try {
            return (tj6) ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).aa(15, "vasReport".concat(id6));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void f(tj6 reportData, String id6) {
        kotlin.jvm.internal.o.g(reportData, "reportData");
        kotlin.jvm.internal.o.g(id6, "id");
        try {
            ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).ma(15, "vasReport".concat(id6), reportData);
        } catch (Throwable unused) {
        }
    }
}
