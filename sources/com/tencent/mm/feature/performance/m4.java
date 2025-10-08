package com.tencent.mm.feature.performance;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class m4 implements lf3.f {

    /* renamed from: a */
    public final /* synthetic */ n4 f63664a;

    public m4(n4 n4Var) {
        this.f63664a = n4Var;
    }

    @Override // lf3.f
    public final Map a(String str, int i16, Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (obj instanceof yg.c1) {
            yg.c1 c1Var = (yg.c1) obj;
            if (this.f63664a.a(c1Var)) {
                return null;
            }
            String str2 = c1Var.f436327s;
            kotlin.jvm.internal.o.f(str2, "getScope(...)");
            linkedHashMap.put("scope", str2);
            if (obj instanceof nh.w0) {
                String strZ = ((nh.w0) obj).z();
                kotlin.jvm.internal.o.f(strZ, "getModuleName(...)");
                linkedHashMap.put("module", strZ);
            }
        }
        return linkedHashMap;
    }
}
