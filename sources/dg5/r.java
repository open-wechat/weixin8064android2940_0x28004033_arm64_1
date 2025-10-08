package dg5;

import gg5.t0;
import gg5.w3;
import java.net.URLEncoder;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class r {
    public static void a(String str, int i16) {
        String str2 = "20250904," + XWalkEnvironment.d() + "," + XWalkEnvironment.f321769c.getPackageName() + "," + i16 + "," + URLEncoder.encode(str);
        w3.f("KVReportForUrlDispatch", "report:" + str2);
        t0.t(26621, str2);
    }
}
