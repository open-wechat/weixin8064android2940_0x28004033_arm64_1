package h81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class h {
    public static AppBrandRuntime a(ze.f fVar) {
        if (!(fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b)) {
            return null;
        }
        l lVarL = fVar.l();
        if (lVarL instanceof p5) {
            return ((p5) lVarL).getRuntime();
        }
        if (lVarL instanceof t8) {
            return ((t8) lVarL).getRuntime();
        }
        return null;
    }

    public static int b(String str) {
        Map map;
        w0 w0VarD = x0.d(str);
        synchronized (g.class) {
            map = g.f259800f;
            if (map == null) {
                g.h();
                map = g.f259800f;
            }
        }
        return ((Integer) map.get(w0VarD)).intValue();
    }

    public static w0 c(int i16) {
        Map map;
        synchronized (g.class) {
            map = g.f259801g;
            if (map == null) {
                g.h();
                map = g.f259801g;
            }
        }
        w0 w0Var = (w0) map.get(Integer.valueOf(i16));
        return w0Var == null ? w0.HIDE : w0Var;
    }
}
