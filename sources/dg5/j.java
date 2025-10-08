package dg5;

import android.text.TextUtils;
import com.tencent.xweb.f1;
import gg5.t0;
import gg5.u3;
import gg5.w3;
import gg5.z;
import java.net.URLEncoder;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class j {
    public static void a(int i16, String str, int i17, int i18, int i19, int i26, String str2, f1 f1Var) {
        StringBuilder sb6 = new StringBuilder("20250904,");
        sb6.append(XWalkEnvironment.d());
        sb6.append(",");
        sb6.append(f1Var.ordinal());
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        sb6.append(str);
        sb6.append(",");
        sb6.append(z.a(XWalkEnvironment.f321769c));
        sb6.append(",100,-1,");
        sb6.append(i17);
        sb6.append(",");
        sb6.append(i18);
        sb6.append(",");
        sb6.append(i19);
        sb6.append(",");
        sb6.append(i26);
        sb6.append(",");
        sb6.append(XWalkEnvironment.f321769c.getPackageName());
        sb6.append(",");
        String strEncode = URLEncoder.encode(str2);
        if (TextUtils.isEmpty(strEncode)) {
            strEncode = "";
        } else if (strEncode.length() > 200) {
            strEncode = strEncode.substring(0, 200);
        }
        sb6.append(strEncode);
        sb6.append(",");
        sb6.append(XWalkEnvironment.k());
        sb6.append(",");
        sb6.append(XWalkEnvironment.e() ? 1 : 2);
        sb6.append(",");
        sb6.append(XWalkEnvironment.getProcessName());
        sb6.append(",");
        sb6.append(u3.b());
        sb6.append(",");
        com.tencent.xweb.b.m().getClass();
        sb6.append(com.tencent.xweb.b.f204200b);
        String string = sb6.toString();
        w3.f("KVReportForLoadUrl", "report:" + string);
        t0.t(15003, string);
    }
}
