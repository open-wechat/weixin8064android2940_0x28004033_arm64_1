package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class e0 extends i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f26440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26441b;

    public e0(Method method, Object obj) {
        this.f26440a = method;
        this.f26441b = obj;
    }

    @Override // com.google.gson.internal.i0
    public Object b(Class cls) {
        i0.a(cls);
        return this.f26440a.invoke(this.f26441b, cls);
    }
}
