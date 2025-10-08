package le1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class g implements g0 {

    /* renamed from: d */
    public final LinkedList f297956d = new LinkedList();

    public static g a(AppBrandRuntime appBrandRuntime, boolean z16) {
        g gVar = (g) appBrandRuntime.Y(g.class);
        if (gVar != null || !z16) {
            return gVar;
        }
        g gVar2 = new g();
        appBrandRuntime.l(gVar2);
        return gVar2;
    }
}
