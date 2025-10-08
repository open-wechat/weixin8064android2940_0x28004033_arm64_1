package com.tencent.mm.plugin.appbrand;

/* loaded from: classes6.dex */
public class u implements o0.a {
    public u(p pVar) {
    }

    @Override // o0.a
    public Object apply(Object obj) {
        h21.b5 b5Var = (h21.b5) obj;
        Object[] objArr = new Object[1];
        objArr[0] = b5Var == null ? "null" : b5Var.field_appId;
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandCommand", "prefetch contact get %s", objArr);
        return null;
    }
}
