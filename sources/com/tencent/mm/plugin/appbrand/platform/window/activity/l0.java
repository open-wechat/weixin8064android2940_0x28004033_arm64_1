package com.tencent.mm.plugin.appbrand.platform.window.activity;

import com.tencent.mm.plugin.appbrand.utils.o1;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class l0 extends o1 {
    @Override // com.tencent.mm.plugin.appbrand.utils.o1, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        m2.j("Luggage.WXA.WindowAndroidActivityCutoutHandler.Dummy", "dummy invoke method(%s) args(%s)", method.getName(), ym5.a.c(objArr, "NULL"));
        return super.invoke(obj, method, objArr);
    }
}
