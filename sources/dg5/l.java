package dg5;

import com.tencent.xweb.WebView;
import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class l {
    public static void a(int i16, int i17, boolean z16) {
        String str = "20250904," + XWalkEnvironment.d() + "," + WebView.getModuleName() + "," + i16 + "," + "".replaceAll(",", " ") + "," + i17 + "," + z16;
        w3.f("KVReportForMultiProfile", "report:" + str);
        if (i16 != 0 || z16) {
            t0.t(32527, str);
        }
    }
}
