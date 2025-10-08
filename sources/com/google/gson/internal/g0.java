package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class g0 extends i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f26444a;

    public g0(Method method) {
        this.f26444a = method;
    }

    @Override // com.google.gson.internal.i0
    public Object b(Class cls) {
        i0.a(cls);
        return this.f26444a.invoke(null, cls, Object.class);
    }
}
