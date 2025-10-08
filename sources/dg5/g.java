package dg5;

import com.tencent.xweb.WebView;
import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class g {
    public static void a(int i16, String str, int i17, String str2) {
        String str3 = "20250904," + XWalkEnvironment.d() + "," + i17 + "," + WebView.getModuleName() + "," + i16 + "," + str.replaceAll(",", " ") + "," + str2.replaceAll(",", " ");
        w3.f("KVReportForCrash", "report:" + str3);
        t0.t(25407, str3);
    }
}
