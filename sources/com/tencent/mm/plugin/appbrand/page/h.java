package com.tencent.mm.plugin.appbrand.page;

import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.plugin.appbrand.utils.o1 {
    @Override // com.tencent.mm.plugin.appbrand.utils.o1, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "DummyPullDownExtension: invoke(%s), args=%s", method.getName(), ym5.a.c(objArr, "NULL"));
        return super.invoke(obj, method, objArr);
    }
}
