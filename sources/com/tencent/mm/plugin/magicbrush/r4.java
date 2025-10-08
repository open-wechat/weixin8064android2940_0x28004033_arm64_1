package com.tencent.mm.plugin.magicbrush;

import java.util.Locale;

@cv4.b
/* loaded from: classes8.dex */
public final class r4 extends bv4.w implements r3 {
    public j23.f0 aa(String instanceName, String pkgPath, String customName, String str) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(pkgPath, "pkgPath");
        kotlin.jvm.internal.o.g(customName, "customName");
        com.tencent.mm.plugin.magicbrush.fs.k kVar = com.tencent.mm.plugin.magicbrush.fs.k.f139248a;
        String lowerCase = instanceName.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        j23.f0 f0Var = (j23.f0) com.tencent.mm.plugin.magicbrush.fs.k.f139249b.get(lowerCase);
        if (f0Var != null) {
            f0Var.x8(pkgPath, customName, str);
        }
        return f0Var;
    }

    public String da(String instanceName, String nonFlattenFilePath) {
        String strE2;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(nonFlattenFilePath, "nonFlattenFilePath");
        com.tencent.mm.plugin.magicbrush.fs.k kVar = com.tencent.mm.plugin.magicbrush.fs.k.f139248a;
        String lowerCase = instanceName.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        j23.f0 f0Var = (j23.f0) com.tencent.mm.plugin.magicbrush.fs.k.f139249b.get(lowerCase);
        return (f0Var == null || (strE2 = f0Var.e2(nonFlattenFilePath)) == null) ? "" : strE2;
    }

    public l23.b0 fa(com.tencent.mm.plugin.appbrand.jsapi.f jsapi, String appId) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        kotlin.jvm.internal.o.g(appId, "appId");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return new b43.q0(jsapi, appId);
    }
}
