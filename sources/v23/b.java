package v23;

import com.tencent.mm.plugin.appbrand.jsapi.xd;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import q23.b1;
import wk5.i0;
import wk5.p0;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return xd.NAME;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString(oa.b.LEVEL);
        String log = "[" + e().f302069a + ']' + data.optString("content");
        boolean zOptBoolean = data.optBoolean("enableVConsole", false);
        if (!x8.K0(strOptString) && !x8.K0(log) && !i0.n("verbose", strOptString, true) && !i0.n("debug", strOptString, true)) {
            if (i0.n("info", strOptString, true)) {
                if (log.length() > 500) {
                    String strSubstring = log.substring(0, 500);
                    o.f(strSubstring, "substring(...)");
                    m2.j("MBJsApiSystemLog", strSubstring, null);
                } else {
                    m2.j("MBJsApiSystemLog", log, null);
                }
            } else if (i0.n("warn", strOptString, true)) {
                m2.s("MBJsApiSystemLog", log, null);
            } else {
                m2.e("MBJsApiSystemLog", log, null);
            }
        }
        if (zOptBoolean) {
            e eVar = this.f295323a;
            b1 b1Var = eVar instanceof b1 ? (b1) eVar : null;
            if (b1Var != null) {
                o.g(log, "log");
                b1Var.f332559g.i(p0.y0(log, 131072));
            }
        }
        r().invoke(k());
    }
}
