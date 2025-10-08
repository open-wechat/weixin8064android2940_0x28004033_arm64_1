package dg5;

import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class k {
    public static void a(int i16, int i17, int i18, int i19, String str) {
        StringBuilder sb6 = new StringBuilder("20250904,");
        sb6.append(XWalkEnvironment.d());
        sb6.append(",");
        sb6.append(i17);
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        sb6.append(i18);
        sb6.append(",");
        sb6.append(i19);
        sb6.append(",");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(",");
        com.tencent.xweb.b bVarM = com.tencent.xweb.b.m();
        sb6.append(bVarM.i("mm_webview_mode", "mm", bVarM.i("mm_webview_downgrade_mode", "mm", 1)));
        sb6.append(",");
        sb6.append(com.tencent.xweb.b.m().h("disable_child_process_start_crash_count", "mm", false) ? "2" : "1");
        sb6.append(",");
        sb6.append(com.tencent.xweb.b.m().h("disable_child_process_start_timeout", "mm", false) ? "2" : "1");
        sb6.append(",");
        sb6.append(com.tencent.xweb.b.m().i("child_process_start_timeout_count", "mm", 2));
        sb6.append(",");
        sb6.append(com.tencent.xweb.b.m().i("child_process_start_timeout_threshold", "mm", 50));
        String string = sb6.toString();
        w3.f("KVReportForMultiProcessDowngrade", "report:" + string);
        t0.t(26528, string);
    }
}
