package dg5;

import android.text.TextUtils;
import com.tencent.xweb.f1;
import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class s {
    public static void a(f1 f1Var, int i16, int i17, boolean z16, String str) {
        int i18 = f1Var == f1.WV_KIND_SYS ? 1 : f1Var == f1.WV_KIND_CW ? 3 : f1Var == f1.WV_KIND_PINUS ? 4 : 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(XWalkEnvironment.d());
        sb6.append(",20250904,");
        sb6.append(i18);
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        sb6.append(i17);
        sb6.append(",");
        sb6.append(z16 ? 1 : 0);
        sb6.append(",");
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        sb6.append(str);
        String string = sb6.toString();
        w3.f("KVReportForVideoFullscreen", "report:" + string);
        t0.t(24151, string);
    }
}
