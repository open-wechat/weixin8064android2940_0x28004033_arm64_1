package dg5;

import gg5.m0;
import gg5.t0;
import gg5.u3;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class q {
    public static void a(eg5.t tVar, String str, String str2) {
        String str3 = str2 + ",20250904," + tVar.f221269c + "," + tVar.f221270d + "," + tVar.f221271e + "," + tVar.f221272f + "," + tVar.f221273g + "," + str;
        eg5.k kVar = XWalkEnvironment.f321767a;
        String str4 = (str3 + "," + tVar.f221267a + "," + XWalkEnvironment.f321769c.getPackageName() + "," + u3.b()) + "," + tVar.f221275i + "," + tVar.f221276j + "," + tVar.f221278l + "," + tVar.f221277k + "," + tVar.f221279m + "," + m0.l();
        w3.f("KVReportForUpdateConfig", "report:" + str4);
        t0.t(15123, str4);
    }
}
