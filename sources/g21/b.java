package g21;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaChatToolInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import da1.h0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ue.a0;
import ym5.l;

/* loaded from: classes8.dex */
public abstract class b {
    public static final boolean a(boolean z16, List list, String str) {
        if (z16) {
            return true;
        }
        if (list == null) {
            m2.s("MicroMsg.ChatToolUtil", "chatToolInfos is null, path:" + str + " return false", null);
            return false;
        }
        if (x8.K0(str)) {
            m2.s("MicroMsg.ChatToolUtil", "targetPath:" + str + " is null, return false", null);
            return false;
        }
        String strN = l.n(a0.a(str), ".html");
        h0 h0Var = h0.f209386a;
        String[] strArrE = h0Var.e(strN);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String root = ((WxaAttributes$WxaChatToolInfo) it.next()).f72982d;
            o.f(root, "root");
            if (h0Var.f(strArrE, h0Var.e(root))) {
                return true;
            }
        }
        return false;
    }
}
