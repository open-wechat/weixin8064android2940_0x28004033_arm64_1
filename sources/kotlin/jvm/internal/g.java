package kotlin.jvm.internal;

import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.b1;
import ph5.c1;
import wk5.n0;

/* loaded from: classes11.dex */
public final class g implements ki5.d, f {

    /* renamed from: e, reason: collision with root package name */
    public static final Map f292776e;

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f292777f;

    /* renamed from: g, reason: collision with root package name */
    public static final Map f292778g;

    /* renamed from: d, reason: collision with root package name */
    public final Class f292779d;

    static {
        int i16 = 0;
        List listI = ph5.c0.i(di5.a.class, di5.l.class, di5.p.class, di5.q.class, di5.r.class, di5.s.class, di5.t.class, di5.u.class, di5.v.class, di5.w.class, di5.b.class, di5.c.class, di5.d.class, di5.e.class, di5.f.class, di5.g.class, di5.h.class, di5.i.class, di5.j.class, di5.k.class, di5.m.class, di5.n.class, di5.o.class);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listI, 10));
        for (Object obj : listI) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            arrayList.add(new oh5.l((Class) obj, Integer.valueOf(i16)));
            i16 = i17;
        }
        f292776e = c1.o(arrayList);
        HashMap map = new HashMap();
        map.put(DownloadSetting.TYPE_BOOLEAN, "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        o.f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb6 = new StringBuilder("kotlin.jvm.internal.");
            o.d(str);
            sb6.append(n0.k0(str, '.', str));
            sb6.append("CompanionObject");
            map3.put(sb6.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f292776e.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f292777f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, n0.k0(str2, '.', str2));
        }
        f292778g = linkedHashMap;
    }

    public g(Class jClass) {
        o.g(jClass, "jClass");
        this.f292779d = jClass;
    }

    @Override // ki5.d
    public List a() {
        throw new ci5.b();
    }

    @Override // ki5.d
    public String d() {
        String str;
        Class jClass = this.f292779d;
        o.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        boolean zIsArray = jClass.isArray();
        HashMap map = f292777f;
        if (!zIsArray) {
            String str2 = (String) map.get(jClass.getName());
            return str2 == null ? jClass.getCanonicalName() : str2;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
            strConcat = str.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    @Override // ki5.d
    public Collection e() {
        throw new ci5.b();
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && o.b(ci5.a.c(this), ci5.a.c((ki5.d) obj));
    }

    @Override // kotlin.jvm.internal.f
    public Class f() {
        return this.f292779d;
    }

    @Override // ki5.d
    public String g() {
        Class jClass = this.f292779d;
        o.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            Map map = f292778g;
            if (!zIsArray) {
                String str = (String) ((LinkedHashMap) map).get(jClass.getName());
                return str == null ? jClass.getSimpleName() : str;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive()) {
                String str2 = (String) ((LinkedHashMap) map).get(componentType.getName());
                if (str2 != null) {
                    strConcat = str2.concat("Array");
                }
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return n0.i0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return n0.j0(simpleName, '$', null, 2, null);
        }
        return n0.i0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public int hashCode() {
        return ci5.a.c(this).hashCode();
    }

    @Override // ki5.d
    public boolean isAbstract() {
        throw new ci5.b();
    }

    public String toString() {
        return this.f292779d.toString() + " (Kotlin reflection is not available)";
    }
}
