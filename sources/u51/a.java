package u51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ia1.n1;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class a extends m5 {
    private static final int CTRL_INDEX = 530;
    private static final String NAME = "onLocalServiceEvent";

    public static synchronized void u(com.tencent.mm.plugin.appbrand.jsapi.l lVar, n1 n1Var, String str, int i16) {
        HashMap map = new HashMap();
        map.put("event", str);
        if (TextUtils.equals(str, "found") || TextUtils.equals(str, "lost") || TextUtils.equals(str, "resolveFail")) {
            map.put("serviceType", n1Var.f268798c);
            map.put("serviceName", n1Var.f268797b);
            if (TextUtils.equals(str, "resolveFail")) {
                map.put("errno", 606101);
                map.put("errnMsg", String.format("fail:mdns resolve system error:%d", Integer.valueOf(i16)));
            } else {
                map.put(TPReportKeys.PlayerStep.PLAYER_CGI_PROXY_IP, n1Var.f268799d);
                map.put("port", Integer.valueOf(n1Var.f268800e));
                map.put("attributes", n1Var.f268796a);
            }
        }
        a aVar = new a();
        aVar.t(map);
        aVar.p(lVar);
        aVar.m();
    }
}
