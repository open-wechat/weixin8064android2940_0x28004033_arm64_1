package com.tencent.mm.plugin.appbrand.utils;

import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class n1 extends o1 {

    /* renamed from: a */
    public final /* synthetic */ String f85265a;

    public n1(String str) {
        this.f85265a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.o1, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f85265a, "dummy invoke method(%s) args(%s)", method.getName(), ym5.a.c(objArr, "NULL"));
        return super.invoke(obj, method, objArr);
    }
}
