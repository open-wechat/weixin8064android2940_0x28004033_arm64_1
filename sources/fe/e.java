package fe;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.mm.sdk.platformtools.z;
import ge.n;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class e {
    public static final RuntimeInfo a(n runtime) {
        o.g(runtime, "runtime");
        int i16 = runtime.a0().X;
        String str = runtime.f70470m;
        o.f(str, "getAppId(...)");
        int i17 = runtime.f70472o.f72851g;
        boolean zK = runtime.a0().k();
        int i18 = runtime.a0().f28816z + 1000;
        String str2 = runtime.a0().f28808w;
        o.f(str2, "getWxaLaunchInstanceId(...)");
        String username = runtime.a0().f28810x;
        o.f(username, "username");
        AppBrandInitConfigLU appBrandInitConfigLUA0 = runtime.a0();
        o.f(appBrandInitConfigLUA0, "getInitConfig(...)");
        boolean z16 = runtime.a0().Y;
        String str3 = z.f182616a;
        return new RuntimeInfo(i16, str, i17, zK, i18, str2, username, appBrandInitConfigLUA0, z16, "debug use only");
    }
}
