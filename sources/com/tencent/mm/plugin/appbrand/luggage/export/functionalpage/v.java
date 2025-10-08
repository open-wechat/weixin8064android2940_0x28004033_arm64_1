package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;
import h21.q3;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/luggage/export/functionalpage/v;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/appbrand/config/AppBrandSysConfigWC;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class v implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.AppBrand.FunctionalConfigAssembler", "invoke GetSycConfigTask with " + iPCString, null);
        try {
            kotlin.jvm.internal.o.d(iPCString);
            if (!j1.b().m()) {
                return null;
            }
            b5 b5VarV1 = h9.Pa().v1(iPCString.f64406d, new String[0]);
            AppBrandSysConfigWC appBrandSysConfigWCC = b5VarV1 != null ? q3.c(b5VarV1) : null;
            if (appBrandSysConfigWCC == null) {
                return null;
            }
            appBrandSysConfigWCC.Y = AppBrandGlobalSystemConfig.b();
            return appBrandSysConfigWCC;
        } catch (Exception unused) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return null;
        }
    }
}
