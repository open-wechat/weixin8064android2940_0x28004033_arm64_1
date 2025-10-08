package ib1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import wd1.g2;

/* loaded from: classes8.dex */
public interface i0 {
    void l(com.tencent.mm.plugin.appbrand.y yVar);

    void o(com.tencent.mm.plugin.appbrand.y yVar);

    default g2 u(com.tencent.mm.plugin.appbrand.y yVar) {
        kotlin.jvm.internal.o.g(yVar, "<this>");
        AppBrandRuntime runtime = yVar.getRuntime();
        kotlin.jvm.internal.o.d(runtime);
        g2 g2VarS = runtime.S();
        kotlin.jvm.internal.o.d(g2VarS);
        return g2VarS;
    }
}
