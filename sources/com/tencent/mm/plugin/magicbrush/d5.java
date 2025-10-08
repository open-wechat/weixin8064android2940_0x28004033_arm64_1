package com.tencent.mm.plugin.magicbrush;

import java.util.HashMap;
import java.util.Locale;

@cv4.b
/* loaded from: classes8.dex */
public final class d5 extends bv4.w implements h4 {
    public com.tencent.mm.plugin.appbrand.appstorage.t1 aa(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        com.tencent.mm.plugin.magicbrush.fs.k kVar = com.tencent.mm.plugin.magicbrush.fs.k.f139248a;
        String lowerCase = instanceName.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        HashMap map = com.tencent.mm.plugin.magicbrush.fs.k.f139249b;
        if (map.containsKey(lowerCase)) {
            return (j23.f0) map.get(lowerCase);
        }
        HashMap map2 = com.tencent.mm.plugin.magicbrush.fs.k.f139250c;
        if (map2.containsKey(lowerCase)) {
            return (j23.f0) map2.get(lowerCase);
        }
        return null;
    }
}
