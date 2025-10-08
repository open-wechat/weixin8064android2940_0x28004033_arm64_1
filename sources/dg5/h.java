package dg5;

import com.tencent.xweb.c2;
import gg5.t0;
import gg5.u3;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class h {
    public static void a(c2 c2Var, eg5.f fVar) {
        String strB;
        int i16 = fVar.f221237a != null ? !eg5.p.T().p().equalsIgnoreCase(fVar.f221237a.p()) ? 1 : 0 : 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(fVar.f221240d ? 2 : 1);
        sb6.append(",");
        sb6.append(XWalkEnvironment.d());
        sb6.append(",");
        sb6.append(fVar.f221244h);
        sb6.append(",20250904,");
        sb6.append(c2Var.f204212b);
        sb6.append(",");
        sb6.append(c2Var.f204217g);
        sb6.append(",");
        sb6.append(c2Var.f204222l);
        sb6.append(",");
        sb6.append(System.currentTimeMillis() - c2Var.f204216f);
        sb6.append(",");
        sb6.append(c2Var.f204219i);
        sb6.append(",");
        sb6.append(c2Var.f204213c);
        sb6.append(",");
        sb6.append(c2Var.f204218h ? 1 : 0);
        sb6.append(",");
        sb6.append(c2Var.f204214d);
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        sb6.append(XWalkEnvironment.dumpAppInfo());
        sb6.append(",");
        sb6.append(XWalkEnvironment.f321769c.getPackageName());
        sb6.append(",");
        sb6.append(u3.b());
        sb6.append(",");
        sb6.append(fVar.f221248l == 1 ? "1" : "2");
        sb6.append(",");
        com.tencent.xweb.b.m().getClass();
        sb6.append(com.tencent.xweb.b.f204200b);
        sb6.append(",");
        try {
            strB = fVar.b();
        } catch (Exception unused) {
            strB = "";
        }
        sb6.append(strB);
        String string = sb6.toString();
        w3.f("KVReportForDownloadRuntime", "report:" + string);
        eg5.k kVar = XWalkEnvironment.f321767a;
        t0.t(15124, string);
    }
}
