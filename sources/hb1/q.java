package hb1;

import com.tencent.mm.vfs.w6;
import rg0.j1;
import wk5.n0;

/* loaded from: classes6.dex */
public abstract class q {
    public static final String a(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        String str = c() + '/' + appId;
        String str2 = b() + '/' + appId;
        if (!w6.k(str) || w6.w(str, str2)) {
            w6.v(str2);
            return str2;
        }
        w6.v(str);
        return str;
    }

    public static final String b() {
        String strE = vj0.b.e();
        kotlin.jvm.internal.o.d(strE);
        if (!n0.B(strE, '/', false, 2, null)) {
            strE = strE.concat("/");
        }
        String str = strE + "appbrand/web_renderingcache";
        w6.v(str);
        kotlin.jvm.internal.o.d(str);
        return str;
    }

    public static final String c() {
        String strH = j1.u().h();
        kotlin.jvm.internal.o.d(strH);
        if (!n0.B(strH, '/', false, 2, null)) {
            strH = strH.concat("/");
        }
        String str = strH + "appbrand/web_renderingcache";
        kotlin.jvm.internal.o.d(str);
        return str;
    }
}
