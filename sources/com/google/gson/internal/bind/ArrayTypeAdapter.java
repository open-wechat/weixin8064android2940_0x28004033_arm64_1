package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.s;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class ArrayTypeAdapter<E> extends r {

    /* renamed from: c, reason: collision with root package name */
    public static final s f26339c = new s() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.s
        public r a(i iVar, ya.a aVar) {
            Type type = aVar.f433344b;
            boolean z16 = type instanceof GenericArrayType;
            if (!z16 && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z16 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new ArrayTypeAdapter(iVar, iVar.d(new ya.a(genericComponentType)), com.google.gson.internal.e.e(genericComponentType));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final Class f26340a;

    /* renamed from: b, reason: collision with root package name */
    public final r f26341b;

    public ArrayTypeAdapter(i iVar, r rVar, Class cls) {
        this.f26341b = new TypeAdapterRuntimeTypeWrapper(iVar, rVar, cls);
        this.f26340a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.r
    public Object b(za.b bVar) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (bVar.I() == za.c.NULL) {
            bVar.C();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        bVar.a();
        while (bVar.n()) {
            arrayList.add(this.f26341b.b(bVar));
        }
        bVar.i();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f26340a, size);
        for (int i16 = 0; i16 < size; i16++) {
            Array.set(objNewInstance, i16, arrayList.get(i16));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            dVar.q();
            return;
        }
        dVar.b();
        int length = Array.getLength(obj);
        for (int i16 = 0; i16 < length; i16++) {
            this.f26341b.c(dVar, Array.get(obj, i16));
        }
        dVar.i();
    }
}
