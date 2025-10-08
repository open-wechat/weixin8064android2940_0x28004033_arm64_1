package com.tencent.mm.feature.performance;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class p4 implements lf3.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f63684a;

    public p4(String str) {
        this.f63684a = str;
    }

    public void a(Object any) {
        kotlin.jvm.internal.o.g(any, "any");
        l3 l3Var = r4.f63713h;
        Map mapA = l3.a(l3Var);
        String str = this.f63684a;
        synchronized (mapA) {
            long jLongValue = any instanceof Number ? ((Number) any).longValue() : any.hashCode();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", "leakInspect release: " + jLongValue + ", type=" + any.getClass().getName(), null);
            Map map = (Map) l3.a(l3Var).get(str);
            if (map != null) {
            }
        }
    }

    public lf3.e b(Object any) {
        lf3.e eVar;
        kotlin.jvm.internal.o.g(any, "any");
        l3 l3Var = r4.f63713h;
        Map mapA = l3.a(l3Var);
        String str = this.f63684a;
        synchronized (mapA) {
            long jLongValue = any instanceof Number ? ((Number) any).longValue() : any.hashCode();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", "leakInspect track: " + jLongValue + ", type=" + any.getClass().getName(), null);
            Map mapA2 = l3.a(l3Var);
            Object linkedHashMap = mapA2.get(str);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                mapA2.put(str, linkedHashMap);
            }
            eVar = new lf3.e(jLongValue, any);
            ((Map) linkedHashMap).put(Long.valueOf(jLongValue), eVar);
        }
        return eVar;
    }
}
