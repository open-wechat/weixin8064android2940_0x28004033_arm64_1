package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tencent/mm/plugin/appbrand/task/AppBrandProcessesManager$AppInitConfigParcelWrapper;", "it", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class g0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f83827a = new g0();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        k6 k6VarB;
        IPCString iPCString = (IPCString) obj;
        try {
            kotlin.jvm.internal.o.d(iPCString);
            k6VarB = com.tencent.mm.plugin.appbrand.l.b(iPCString.f64406d);
        } catch (Exception unused) {
            k6VarB = null;
        }
        if (k6VarB == null) {
            return null;
        }
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6VarB.a0();
        kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
        AppBrandStatObject appBrandStatObjectH1 = k6VarB.H1();
        kotlin.jvm.internal.o.f(appBrandStatObjectH1, "getStatObject(...)");
        return new AppBrandProcessesManager$AppInitConfigParcelWrapper(appBrandInitConfigWCA0, appBrandStatObjectH1);
    }
}
