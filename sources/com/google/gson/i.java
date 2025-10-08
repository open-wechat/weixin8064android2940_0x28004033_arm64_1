package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SqlDateTypeAdapter;
import com.google.gson.internal.bind.TimeTypeAdapter;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: g */
    public static final ya.a f26307g = new ya.a(Object.class);

    /* renamed from: a */
    public final ThreadLocal f26308a;

    /* renamed from: b */
    public final Map f26309b;

    /* renamed from: c */
    public final com.google.gson.internal.r f26310c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f26311d;

    /* renamed from: e */
    public final List f26312e;

    /* renamed from: f */
    public final boolean f26313f;

    public i() {
        Excluder excluder = Excluder.f26314i;
        g gVar = g.f26305d;
        Map mapEmptyMap = Collections.emptyMap();
        Collections.emptyList();
        Collections.emptyList();
        List listEmptyList = Collections.emptyList();
        this.f26308a = new ThreadLocal();
        this.f26309b = new ConcurrentHashMap();
        com.google.gson.internal.r rVar = new com.google.gson.internal.r(mapEmptyMap);
        this.f26310c = rVar;
        this.f26313f = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.internal.bind.e.B);
        arrayList.add(ObjectTypeAdapter.f26354b);
        arrayList.add(excluder);
        arrayList.addAll(listEmptyList);
        arrayList.add(com.google.gson.internal.bind.e.f26415p);
        arrayList.add(com.google.gson.internal.bind.e.f26406g);
        arrayList.add(com.google.gson.internal.bind.e.f26403d);
        arrayList.add(com.google.gson.internal.bind.e.f26404e);
        arrayList.add(com.google.gson.internal.bind.e.f26405f);
        final r rVar2 = com.google.gson.internal.bind.e.f26410k;
        arrayList.add(com.google.gson.internal.bind.e.b(Long.TYPE, Long.class, rVar2));
        arrayList.add(com.google.gson.internal.bind.e.b(Double.TYPE, Double.class, new r(this) { // from class: com.google.gson.Gson$1
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return Double.valueOf(bVar.v());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    dVar.q();
                } else {
                    i.a(number.doubleValue());
                    dVar.z(number);
                }
            }
        }));
        arrayList.add(com.google.gson.internal.bind.e.b(Float.TYPE, Float.class, new r(this) { // from class: com.google.gson.Gson$2
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return Float.valueOf((float) bVar.v());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    dVar.q();
                } else {
                    i.a(number.floatValue());
                    dVar.z(number);
                }
            }
        }));
        arrayList.add(com.google.gson.internal.bind.e.f26411l);
        arrayList.add(com.google.gson.internal.bind.e.f26407h);
        arrayList.add(com.google.gson.internal.bind.e.f26408i);
        arrayList.add(com.google.gson.internal.bind.e.a(AtomicLong.class, new TypeAdapter$1(new r() { // from class: com.google.gson.Gson$4
            @Override // com.google.gson.r
            public Object b(za.b bVar) {
                return new AtomicLong(((Number) rVar2.b(bVar)).longValue());
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) {
                rVar2.c(dVar, Long.valueOf(((AtomicLong) obj).get()));
            }
        })));
        arrayList.add(com.google.gson.internal.bind.e.a(AtomicLongArray.class, new TypeAdapter$1(new r() { // from class: com.google.gson.Gson$5
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                bVar.a();
                while (bVar.n()) {
                    arrayList2.add(Long.valueOf(((Number) rVar2.b(bVar)).longValue()));
                }
                bVar.i();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i16 = 0; i16 < size; i16++) {
                    atomicLongArray.set(i16, ((Long) arrayList2.get(i16)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                dVar.b();
                int length = atomicLongArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    rVar2.c(dVar, Long.valueOf(atomicLongArray.get(i16)));
                }
                dVar.i();
            }
        })));
        arrayList.add(com.google.gson.internal.bind.e.f26409j);
        arrayList.add(com.google.gson.internal.bind.e.f26412m);
        arrayList.add(com.google.gson.internal.bind.e.f26416q);
        arrayList.add(com.google.gson.internal.bind.e.f26417r);
        arrayList.add(com.google.gson.internal.bind.e.a(BigDecimal.class, com.google.gson.internal.bind.e.f26413n));
        arrayList.add(com.google.gson.internal.bind.e.a(BigInteger.class, com.google.gson.internal.bind.e.f26414o));
        arrayList.add(com.google.gson.internal.bind.e.f26418s);
        arrayList.add(com.google.gson.internal.bind.e.f26419t);
        arrayList.add(com.google.gson.internal.bind.e.f26421v);
        arrayList.add(com.google.gson.internal.bind.e.f26422w);
        arrayList.add(com.google.gson.internal.bind.e.f26425z);
        arrayList.add(com.google.gson.internal.bind.e.f26420u);
        arrayList.add(com.google.gson.internal.bind.e.f26401b);
        arrayList.add(DateTypeAdapter.f26345b);
        arrayList.add(com.google.gson.internal.bind.e.f26424y);
        arrayList.add(TimeTypeAdapter.f26365b);
        arrayList.add(SqlDateTypeAdapter.f26363b);
        arrayList.add(com.google.gson.internal.bind.e.f26423x);
        arrayList.add(ArrayTypeAdapter.f26339c);
        arrayList.add(com.google.gson.internal.bind.e.f26400a);
        arrayList.add(new CollectionTypeAdapterFactory(rVar));
        arrayList.add(new MapTypeAdapterFactory(rVar, false));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(rVar);
        this.f26311d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(com.google.gson.internal.bind.e.C);
        arrayList.add(new ReflectiveTypeAdapterFactory(rVar, gVar, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.f26312e = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d16) {
        if (Double.isNaN(d16) || Double.isInfinite(d16)) {
            throw new IllegalArgumentException(d16 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public Object b(String str, Class cls) {
        Object objC = c(str, cls);
        if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Void.TYPE) {
            cls = Void.class;
        }
        return cls.cast(objC);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(java.lang.String r5, java.lang.reflect.Type r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.io.StringReader r1 = new java.io.StringReader
            r1.<init>(r5)
            za.b r5 = new za.b
            r5.<init>(r1)
            java.lang.String r1 = "AssertionError (GSON 2.8.6): "
            r2 = 1
            r5.f442991e = r2
            r3 = 0
            r5.I()     // Catch: java.lang.Throwable -> L28 java.lang.AssertionError -> L2a java.io.IOException -> L44 java.lang.IllegalStateException -> L4b java.io.EOFException -> L52
            ya.a r2 = new ya.a     // Catch: java.io.EOFException -> L25 java.lang.Throwable -> L28 java.lang.AssertionError -> L2a java.io.IOException -> L44 java.lang.IllegalStateException -> L4b
            r2.<init>(r6)     // Catch: java.io.EOFException -> L25 java.lang.Throwable -> L28 java.lang.AssertionError -> L2a java.io.IOException -> L44 java.lang.IllegalStateException -> L4b
            com.google.gson.r r6 = r4.d(r2)     // Catch: java.io.EOFException -> L25 java.lang.Throwable -> L28 java.lang.AssertionError -> L2a java.io.IOException -> L44 java.lang.IllegalStateException -> L4b
            java.lang.Object r0 = r6.b(r5)     // Catch: java.io.EOFException -> L25 java.lang.Throwable -> L28 java.lang.AssertionError -> L2a java.io.IOException -> L44 java.lang.IllegalStateException -> L4b
            goto L55
        L25:
            r6 = move-exception
            r2 = r3
            goto L53
        L28:
            r6 = move-exception
            goto L7f
        L2a:
            r6 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = r6.getMessage()     // Catch: java.lang.Throwable -> L28
            r2.append(r1)     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L28
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L28
            r0.initCause(r6)     // Catch: java.lang.Throwable -> L28
            throw r0     // Catch: java.lang.Throwable -> L28
        L44:
            r6 = move-exception
            com.google.gson.q r0 = new com.google.gson.q     // Catch: java.lang.Throwable -> L28
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L28
            throw r0     // Catch: java.lang.Throwable -> L28
        L4b:
            r6 = move-exception
            com.google.gson.q r0 = new com.google.gson.q     // Catch: java.lang.Throwable -> L28
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L28
            throw r0     // Catch: java.lang.Throwable -> L28
        L52:
            r6 = move-exception
        L53:
            if (r2 == 0) goto L79
        L55:
            r5.f442991e = r3
            if (r0 == 0) goto L78
            za.c r5 = r5.I()     // Catch: java.io.IOException -> L6a za.e -> L71
            za.c r6 = za.c.END_DOCUMENT     // Catch: java.io.IOException -> L6a za.e -> L71
            if (r5 != r6) goto L62
            goto L78
        L62:
            com.google.gson.l r5 = new com.google.gson.l     // Catch: java.io.IOException -> L6a za.e -> L71
            java.lang.String r6 = "JSON document was not fully consumed."
            r5.<init>(r6)     // Catch: java.io.IOException -> L6a za.e -> L71
            throw r5     // Catch: java.io.IOException -> L6a za.e -> L71
        L6a:
            r5 = move-exception
            com.google.gson.l r6 = new com.google.gson.l
            r6.<init>(r5)
            throw r6
        L71:
            r5 = move-exception
            com.google.gson.q r6 = new com.google.gson.q
            r6.<init>(r5)
            throw r6
        L78:
            return r0
        L79:
            com.google.gson.q r0 = new com.google.gson.q     // Catch: java.lang.Throwable -> L28
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L28
            throw r0     // Catch: java.lang.Throwable -> L28
        L7f:
            r5.f442991e = r3
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.i.c(java.lang.String, java.lang.reflect.Type):java.lang.Object");
    }

    public r d(ya.a aVar) {
        boolean z16;
        Map map = this.f26309b;
        r rVar = (r) ((ConcurrentHashMap) map).get(aVar == null ? f26307g : aVar);
        if (rVar != null) {
            return rVar;
        }
        ThreadLocal threadLocal = this.f26308a;
        Map map2 = (Map) threadLocal.get();
        if (map2 == null) {
            map2 = new HashMap();
            threadLocal.set(map2);
            z16 = true;
        } else {
            z16 = false;
        }
        Gson$FutureTypeAdapter gson$FutureTypeAdapter = (Gson$FutureTypeAdapter) map2.get(aVar);
        if (gson$FutureTypeAdapter != null) {
            return gson$FutureTypeAdapter;
        }
        try {
            Gson$FutureTypeAdapter gson$FutureTypeAdapter2 = new Gson$FutureTypeAdapter();
            map2.put(aVar, gson$FutureTypeAdapter2);
            Iterator it = this.f26312e.iterator();
            while (it.hasNext()) {
                r rVarA = ((s) it.next()).a(this, aVar);
                if (rVarA != null) {
                    if (gson$FutureTypeAdapter2.f26303a != null) {
                        throw new AssertionError();
                    }
                    gson$FutureTypeAdapter2.f26303a = rVarA;
                    ((ConcurrentHashMap) map).put(aVar, rVarA);
                    return rVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } finally {
            map2.remove(aVar);
            if (z16) {
                threadLocal.remove();
            }
        }
    }

    public r e(s sVar, ya.a aVar) {
        List<s> list = this.f26312e;
        if (!list.contains(sVar)) {
            sVar = this.f26311d;
        }
        boolean z16 = false;
        for (s sVar2 : list) {
            if (z16) {
                r rVarA = sVar2.a(this, aVar);
                if (rVarA != null) {
                    return rVarA;
                }
            } else if (sVar2 == sVar) {
                z16 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public za.d f(Writer writer) {
        za.d dVar = new za.d(writer);
        dVar.f443025n = false;
        return dVar;
    }

    public String g(Object obj) {
        if (obj == null) {
            k kVar = m.f26458d;
            StringWriter stringWriter = new StringWriter();
            try {
                h(kVar, f(stringWriter));
                return stringWriter.toString();
            } catch (IOException e16) {
                throw new l(e16);
            }
        }
        Type type = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            i(obj, type, f(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e17) {
            throw new l(e17);
        }
    }

    public void h(k kVar, za.d dVar) {
        boolean z16 = dVar.f443022h;
        dVar.f443022h = true;
        boolean z17 = dVar.f443023i;
        dVar.f443023i = this.f26313f;
        boolean z18 = dVar.f443025n;
        dVar.f443025n = false;
        try {
            try {
                com.google.gson.internal.bind.e.A.c(dVar, kVar);
            } catch (IOException e16) {
                throw new l(e16);
            } catch (AssertionError e17) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e17.getMessage());
                assertionError.initCause(e17);
                throw assertionError;
            }
        } finally {
            dVar.f443022h = z16;
            dVar.f443023i = z17;
            dVar.f443025n = z18;
        }
    }

    public void i(Object obj, Type type, za.d dVar) {
        r rVarD = d(new ya.a(type));
        boolean z16 = dVar.f443022h;
        dVar.f443022h = true;
        boolean z17 = dVar.f443023i;
        dVar.f443023i = this.f26313f;
        boolean z18 = dVar.f443025n;
        dVar.f443025n = false;
        try {
            try {
                try {
                    rVarD.c(dVar, obj);
                } catch (AssertionError e16) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e16.getMessage());
                    assertionError.initCause(e16);
                    throw assertionError;
                }
            } catch (IOException e17) {
                throw new l(e17);
            }
        } finally {
            dVar.f443022h = z16;
            dVar.f443023i = z17;
            dVar.f443025n = z18;
        }
    }

    public String toString() {
        return "{serializeNulls:false,factories:" + this.f26312e + ",instanceCreators:" + this.f26310c + "}";
    }
}
