package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.d0;
import com.google.gson.internal.r;
import com.google.gson.internal.t;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.s;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes11.dex */
public final class MapTypeAdapterFactory implements s {

    /* renamed from: d, reason: collision with root package name */
    public final r f26348d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f26349e;

    public final class Adapter<K, V> extends com.google.gson.r {

        /* renamed from: a, reason: collision with root package name */
        public final com.google.gson.r f26350a;

        /* renamed from: b, reason: collision with root package name */
        public final com.google.gson.r f26351b;

        /* renamed from: c, reason: collision with root package name */
        public final d0 f26352c;

        public Adapter(i iVar, Type type, com.google.gson.r rVar, Type type2, com.google.gson.r rVar2, d0 d0Var) {
            this.f26350a = new TypeAdapterRuntimeTypeWrapper(iVar, rVar, type);
            this.f26351b = new TypeAdapterRuntimeTypeWrapper(iVar, rVar2, type2);
            this.f26352c = d0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.r
        public Object b(za.b bVar) throws IOException {
            za.c cVarI = bVar.I();
            if (cVarI == za.c.NULL) {
                bVar.C();
                return null;
            }
            Map map = (Map) this.f26352c.a();
            za.c cVar = za.c.BEGIN_ARRAY;
            com.google.gson.r rVar = this.f26351b;
            com.google.gson.r rVar2 = this.f26350a;
            if (cVarI == cVar) {
                bVar.a();
                while (bVar.n()) {
                    bVar.a();
                    Object objB = rVar2.b(bVar);
                    if (map.put(objB, rVar.b(bVar)) != null) {
                        throw new q("duplicate key: " + objB);
                    }
                    bVar.i();
                }
                bVar.i();
            } else {
                bVar.b();
                while (bVar.n()) {
                    ((za.a) t.f26453a).getClass();
                    int iF = bVar.f442997n;
                    if (iF == 0) {
                        iF = bVar.f();
                    }
                    if (iF == 13) {
                        bVar.f442997n = 9;
                    } else if (iF == 12) {
                        bVar.f442997n = 8;
                    } else {
                        if (iF != 14) {
                            throw new IllegalStateException("Expected a name but was " + bVar.I() + bVar.t());
                        }
                        bVar.f442997n = 10;
                    }
                    Object objB2 = rVar2.b(bVar);
                    if (map.put(objB2, rVar.b(bVar)) != null) {
                        throw new q("duplicate key: " + objB2);
                    }
                }
                bVar.j();
            }
            return map;
        }

        @Override // com.google.gson.r
        public void c(za.d dVar, Object obj) throws IOException {
            String strE;
            Map map = (Map) obj;
            if (map == null) {
                dVar.q();
                return;
            }
            boolean z16 = MapTypeAdapterFactory.this.f26349e;
            com.google.gson.r rVar = this.f26351b;
            if (!z16) {
                dVar.c();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    dVar.k(String.valueOf(entry.getKey()));
                    rVar.c(dVar, entry.getValue());
                }
                dVar.j();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i16 = 0;
            boolean z17 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                com.google.gson.r rVar2 = this.f26350a;
                K key = entry2.getKey();
                rVar2.getClass();
                try {
                    b bVar = new b();
                    rVar2.c(bVar, key);
                    List list = bVar.f26388q;
                    if (!((ArrayList) list).isEmpty()) {
                        throw new IllegalStateException("Expected one JSON element but was " + list);
                    }
                    k kVar = bVar.f26390s;
                    arrayList.add(kVar);
                    arrayList2.add(entry2.getValue());
                    kVar.getClass();
                    z17 |= (kVar instanceof j) || (kVar instanceof n);
                } catch (IOException e16) {
                    throw new l(e16);
                }
            }
            if (z17) {
                dVar.b();
                int size = arrayList.size();
                while (i16 < size) {
                    dVar.b();
                    e.A.c(dVar, (k) arrayList.get(i16));
                    rVar.c(dVar, arrayList2.get(i16));
                    dVar.i();
                    i16++;
                }
                dVar.i();
                return;
            }
            dVar.c();
            int size2 = arrayList.size();
            while (i16 < size2) {
                k kVar2 = (k) arrayList.get(i16);
                kVar2.getClass();
                boolean z18 = kVar2 instanceof p;
                if (z18) {
                    if (!z18) {
                        throw new IllegalStateException("Not a JSON Primitive: " + kVar2);
                    }
                    p pVar = (p) kVar2;
                    Object obj2 = pVar.f26460d;
                    if (obj2 instanceof Number) {
                        strE = String.valueOf(pVar.d());
                    } else if (obj2 instanceof Boolean) {
                        strE = Boolean.toString(obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : Boolean.parseBoolean(pVar.e()));
                    } else {
                        if (!(obj2 instanceof String)) {
                            throw new AssertionError();
                        }
                        strE = pVar.e();
                    }
                } else {
                    if (!(kVar2 instanceof m)) {
                        throw new AssertionError();
                    }
                    strE = "null";
                }
                dVar.k(strE);
                rVar.c(dVar, arrayList2.get(i16));
                i16++;
            }
            dVar.j();
        }
    }

    public MapTypeAdapterFactory(r rVar, boolean z16) {
        this.f26348d = rVar;
        this.f26349e = z16;
    }

    @Override // com.google.gson.s
    public com.google.gson.r a(i iVar, ya.a aVar) {
        Type[] actualTypeArguments;
        Type type = aVar.f433344b;
        if (!Map.class.isAssignableFrom(aVar.f433343a)) {
            return null;
        }
        Class clsE = com.google.gson.internal.e.e(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            Type typeF = com.google.gson.internal.e.f(type, clsE, Map.class);
            actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new Adapter(iVar, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? e.f26402c : iVar.d(new ya.a(type2)), actualTypeArguments[1], iVar.d(new ya.a(actualTypeArguments[1])), this.f26348d.a(aVar));
    }
}
