package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.r;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes11.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends r {

    /* renamed from: a, reason: collision with root package name */
    public final i f26368a;

    /* renamed from: b, reason: collision with root package name */
    public final r f26369b;

    /* renamed from: c, reason: collision with root package name */
    public final Type f26370c;

    public TypeAdapterRuntimeTypeWrapper(i iVar, r rVar, Type type) {
        this.f26368a = iVar;
        this.f26369b = rVar;
        this.f26370c = type;
    }

    @Override // com.google.gson.r
    public Object b(za.b bVar) {
        return this.f26369b.b(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.reflect.Type] */
    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) {
        ?? r06 = this.f26370c;
        Class<?> cls = (obj == null || !(r06 == Object.class || (r06 instanceof TypeVariable) || (r06 instanceof Class))) ? r06 : obj.getClass();
        r rVar = this.f26369b;
        if (cls != r06) {
            r rVarD = this.f26368a.d(new ya.a(cls));
            if (!(rVarD instanceof ReflectiveTypeAdapterFactory.Adapter) || (rVar instanceof ReflectiveTypeAdapterFactory.Adapter)) {
                rVar = rVarD;
            }
        }
        rVar.c(dVar, obj);
    }
}
