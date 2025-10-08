package m41;

import android.os.Build;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import ue.u;

/* loaded from: classes8.dex */
public abstract class a {
    public static void a(f fVar, int i16, l env, int i17, String errMsg, HashMap map, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            map = null;
        }
        o.g(fVar, "<this>");
        o.g(env, "env");
        o.g(errMsg, "errMsg");
        if (map == null) {
            map = new HashMap();
        }
        map.put("errCode", Integer.valueOf(i17));
        env.a(i16, fVar.r(errMsg, map));
    }

    public static final void b(f fVar, int i16, l env, HashMap map) {
        o.g(fVar, "<this>");
        o.g(env, "env");
        if (map == null) {
            map = new HashMap();
        }
        map.put("errCode", 0);
        String str = z.f182616a;
        map.put("errno", 0);
        env.a(i16, fVar.t("ok", map));
    }

    public static final int c() {
        return hi5.f.a(System.currentTimeMillis()).e(1, Integer.MAX_VALUE);
    }

    public static final boolean d(String permission) {
        o.g(permission, "permission");
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        return u.b(a3.f181960a, null, permission);
    }
}
