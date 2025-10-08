package d33;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class t extends b0 {
    @Override // l23.c0
    public String f() {
        return "preloadMiniProgramEnv";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data.optString("type", "app").equals("app")) {
            ((h4) n0.c(h4.class)).ze(r5.f83594r);
        } else {
            ((h4) n0.c(h4.class)).p7(r5.f83594r);
        }
        r().invoke(k());
    }
}
