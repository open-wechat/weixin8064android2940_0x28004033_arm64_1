package xb0;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;

@cv4.b
/* loaded from: classes6.dex */
public class f4 extends bv4.w implements yb0.l3 {
    public String aa(String str) {
        m6 m6Var = z8.f181549a;
        if (str != null && str.startsWith("Refused to frame")) {
            String[] strArrSplit = str.split("'");
            if (strArrSplit.length > 2) {
                return strArrSplit[1];
            }
        }
        return "";
    }
}
