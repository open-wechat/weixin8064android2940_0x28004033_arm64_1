package vh4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.Map;
import yt4.e1;
import yt4.n0;

/* loaded from: classes8.dex */
public final class b0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f381817d = new b0();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String str;
        yt4.g0 g0Var;
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "handleMsg params: " + msg.f247333a, null);
        Map map = msg.f247333a;
        int iD = o1.d(map, "capability", -1);
        int iD2 = o1.d(map, "authScene", -1);
        if (iD == 1) {
            str = "android.permission.ACCESS_FINE_LOCATION";
        } else if (iD == 6) {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        } else {
            if (iD != 11) {
                m2.e("MicorMsg.RequestSystemCapabilityAuthorizationJsApi", "capability error: " + iD, null);
                return true;
            }
            str = "android.permission.CAMERA";
        }
        String str2 = str;
        if (iD2 == 10) {
            g0Var = yt4.g0.f439607r;
        } else {
            if (iD2 != 11) {
                m2.e("MicorMsg.RequestSystemCapabilityAuthorizationJsApi", "authScene error: " + iD2, null);
                return true;
            }
            g0Var = yt4.g0.f439608s;
        }
        Context context = env.f247396a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ((e1) ((n0) bv4.n0.c(n0.class))).vb(activity, g0Var.f439616d, str2, g0Var.f439617e, new a0(activity, str2, env, msg));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicorMsg.RequestSystemCapabilityAuthorizationJsApi", "env.context as? Activity = null", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "requestSystemCapabilityAuthorization";
    }
}
