package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.d0;
import com.google.gson.internal.r;
import com.google.gson.s;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class CollectionTypeAdapterFactory implements s {

    /* renamed from: d, reason: collision with root package name */
    public final r f26342d;

    public static final class Adapter<E> extends com.google.gson.r {

        /* renamed from: a, reason: collision with root package name */
        public final com.google.gson.r f26343a;

        /* renamed from: b, reason: collision with root package name */
        public final d0 f26344b;

        public Adapter(i iVar, Type type, com.google.gson.r rVar, d0 d0Var) {
            this.f26343a = new TypeAdapterRuntimeTypeWrapper(iVar, rVar, type);
            this.f26344b = d0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.r
        public Object b(za.b bVar) throws IOException {
            if (bVar.I() == za.c.NULL) {
                bVar.C();
                return null;
            }
            Collection collection = (Collection) this.f26344b.a();
            bVar.a();
            while (bVar.n()) {
                collection.add(this.f26343a.b(bVar));
            }
            bVar.i();
            return collection;
        }

        @Override // com.google.gson.r
        public void c(za.d dVar, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                dVar.q();
                return;
            }
            dVar.b();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f26343a.c(dVar, it.next());
            }
            dVar.i();
        }
    }

    public CollectionTypeAdapterFactory(r rVar) {
        this.f26342d = rVar;
    }

    @Override // com.google.gson.s
    public com.google.gson.r a(i iVar, ya.a aVar) {
        Type type = aVar.f433344b;
        Class cls = aVar.f433343a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type typeF = com.google.gson.internal.e.f(type, cls, Collection.class);
        if (typeF instanceof WildcardType) {
            typeF = ((WildcardType) typeF).getUpperBounds()[0];
        }
        Class cls2 = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments()[0] : Object.class;
        return new Adapter(iVar, cls2, iVar.d(new ya.a(cls2)), this.f26342d.a(aVar));
    }
}
