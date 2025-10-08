package dg5;

import android.content.Context;
import com.tencent.xweb.c2;
import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class o {
    public static void a(m mVar) {
        String str;
        try {
            if (mVar == null) {
                w3.c("KVReportForPluginUpdate", "reportPluginConfigUpdate error, data is null");
                return;
            }
            if ("5".equals(mVar.f211245b)) {
                w3.f("KVReportForPluginUpdate", "reportPluginConfigUpdate, checkType is config only, skip report");
                return;
            }
            if (mVar.f211249f == null) {
                eg5.t tVar = new eg5.t();
                mVar.f211249f = tVar;
                tVar.f221267a = "";
                tVar.f221268b = "";
                tVar.f221269c = 0;
                tVar.f221270d = -1;
                eg5.t tVar2 = mVar.f211249f;
                tVar2.f221271e = -1;
                tVar2.f221272f = -1L;
                tVar2.f221273g = -1L;
                tVar2.f221274h = -1;
            }
            Context context = XWalkEnvironment.f321769c;
            String packageName = context != null ? context.getPackageName() : "";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(mVar.f211244a);
            sb6.append(",");
            if (packageName == null) {
                packageName = "";
            }
            sb6.append(packageName);
            sb6.append(",20250904,");
            String str2 = mVar.f211245b;
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            sb6.append(",");
            String str3 = mVar.f211246c;
            if (str3 == null) {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append(",");
            String str4 = mVar.f211247d;
            if (str4 == null) {
                str4 = "";
            }
            sb6.append(str4);
            sb6.append(",");
            String str5 = mVar.f211248e;
            if (str5 == null) {
                str5 = "";
            }
            sb6.append(str5);
            sb6.append(",");
            sb6.append(mVar.f211249f.f221269c);
            sb6.append(",");
            sb6.append(mVar.f211249f.f221270d);
            sb6.append(",");
            sb6.append(mVar.f211249f.f221271e);
            sb6.append(",");
            sb6.append(mVar.f211249f.f221272f);
            sb6.append(",");
            sb6.append(mVar.f211249f.f221273g);
            sb6.append(",");
            sb6.append(mVar.f211249f.f221274h);
            sb6.append(",");
            StringBuilder sb7 = mVar.f211250g;
            sb6.append(sb7 != null ? sb7.toString() : "");
            String string = sb6.toString();
            w3.f("KVReportForPluginUpdate", "reportPluginConfigUpdate, key = 26264, value = " + string);
            t0.t(26264, string);
            if (mVar.f211244a == 0 || (str = mVar.f211246c) == null || str.isEmpty()) {
                return;
            }
            w3.f("KVReportForPluginUpdate", "reportPluginConfigUpdate, config error, single plugin is not empty, try reportPluginUpdate");
            n nVar = new n();
            nVar.f211257g = mVar;
            String str6 = mVar.f211246c;
            nVar.f211252b = str6;
            hg5.h hVarD = hg5.m.d(str6);
            if (hVarD != null) {
                nVar.f211253c = hVarD.f261519a;
            }
            nVar.f211251a = -1;
            b(nVar);
        } catch (Exception e16) {
            w3.c("KVReportForPluginUpdate", "reportPluginConfigUpdate error: " + e16.getMessage());
        }
    }

    public static void b(n nVar) {
        int i16;
        try {
            if (nVar == null) {
                w3.c("KVReportForPluginUpdate", "reportPluginUpdate error, data is null");
                return;
            }
            m mVar = nVar.f211257g;
            if (mVar == null) {
                w3.c("KVReportForPluginUpdate", "reportPluginUpdate error, configReportData is null");
                return;
            }
            if ("5".equals(mVar.f211245b)) {
                w3.f("KVReportForPluginUpdate", "reportPluginUpdate, checkType is config only, skip report");
                return;
            }
            c2 c2Var = nVar.f211258h;
            long j16 = -1;
            if (c2Var == null) {
                c2 c2Var2 = new c2();
                nVar.f211258h = c2Var2;
                i16 = -1;
                c2Var2.f204213c = -1;
                c2Var2.f204214d = "";
                c2Var2.f204215e = "";
                c2Var2.f204216f = -1L;
                c2Var2.f204217g = -1;
                c2Var2.f204218h = false;
                c2Var2.f204219i = -1L;
                c2Var2.f204220j = false;
                c2Var2.f204221k = -1;
                c2Var2.f204222l = -1;
            } else {
                i16 = c2Var.f204218h ? 1 : 0;
            }
            long j17 = nVar.f211262l;
            long j18 = nVar.f211261k;
            if (j17 > j18 && j18 > 0) {
                j16 = j17 - j18;
            }
            Context context = XWalkEnvironment.f321769c;
            String packageName = context != null ? context.getPackageName() : "";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(nVar.f211251a);
            sb6.append(",");
            if (packageName == null) {
                packageName = "";
            }
            sb6.append(packageName);
            sb6.append(",20250904,");
            String str = nVar.f211252b;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append(",");
            sb6.append(nVar.f211253c);
            sb6.append(",");
            sb6.append(nVar.f211254d);
            sb6.append(",");
            sb6.append(nVar.f211255e);
            sb6.append(",");
            String str2 = nVar.f211256f;
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            sb6.append(",");
            String str3 = nVar.f211257g.f211245b;
            if (str3 == null) {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append(",");
            String str4 = nVar.f211257g.f211246c;
            if (str4 == null) {
                str4 = "";
            }
            sb6.append(str4);
            sb6.append(",");
            String str5 = nVar.f211257g.f211247d;
            if (str5 == null) {
                str5 = "";
            }
            sb6.append(str5);
            sb6.append(",");
            String str6 = nVar.f211257g.f211248e;
            sb6.append(str6 != null ? str6 : "");
            sb6.append(",");
            sb6.append(nVar.f211257g.f211244a);
            sb6.append(",");
            sb6.append(nVar.f211258h.f204212b);
            sb6.append(",");
            sb6.append(nVar.f211258h.f204213c);
            sb6.append(",");
            sb6.append(nVar.f211258h.f204217g);
            sb6.append(",");
            sb6.append(nVar.f211258h.f204222l);
            sb6.append(",");
            sb6.append(nVar.f211259i);
            sb6.append(",");
            sb6.append(nVar.f211258h.f204219i);
            sb6.append(",");
            sb6.append(i16);
            sb6.append(",");
            sb6.append(nVar.f211260j);
            sb6.append(",");
            sb6.append(j16);
            String string = sb6.toString();
            w3.f("KVReportForPluginUpdate", "reportPluginUpdate, key = 26265, value = " + string);
            t0.t(26265, string);
        } catch (Exception e16) {
            w3.c("KVReportForPluginUpdate", "reportPluginUpdate error: " + e16.getMessage());
        }
    }
}
