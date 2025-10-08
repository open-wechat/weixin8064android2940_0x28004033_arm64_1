package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class f0 extends i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f26442a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26443b;

    public f0(Method method, int i16) {
        this.f26442a = method;
        this.f26443b = i16;
    }

    @Override // com.google.gson.internal.i0
    public Object b(Class cls) {
        i0.a(cls);
        return this.f26442a.invoke(null, cls, Integer.valueOf(this.f26443b));
    }
}
