package ue;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s {

    /* renamed from: a */
    public final String f372540a;

    /* renamed from: b */
    public final Object f372541b;

    /* renamed from: c */
    public final Class f372542c;

    /* renamed from: d */
    public Object f372543d;

    /* renamed from: e */
    public final oh5.g f372544e;

    static {
        new q(null);
    }

    public s(Object defaultValue) {
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        this.f372544e = oh5.h.a(new r(this));
        this.f372541b = defaultValue;
        this.f372542c = defaultValue.getClass();
    }

    public final r4 a() {
        Object value = ((oh5.n) this.f372544e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (r4) value;
    }

    public final Object b(Object thisRef, ki5.v property) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(thisRef, "thisRef");
        kotlin.jvm.internal.o.g(property, "property");
        this.f372543d = thisRef;
        Class cls = Float.TYPE;
        Class cls2 = this.f372542c;
        boolean zB = kotlin.jvm.internal.o.b(cls2, cls) ? true : kotlin.jvm.internal.o.b(cls2, Float.class);
        Object obj = this.f372541b;
        if (zB) {
            r4 r4VarA = a();
            String name = property.getName();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Float");
            return Float.valueOf(r4VarA.getFloat(name, ((Float) obj).floatValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, Integer.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Integer.class)) {
            r4 r4VarA2 = a();
            String name2 = property.getName();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            return Integer.valueOf(r4VarA2.getInt(name2, ((Integer) obj).intValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, String.class)) {
            r4 r4VarA3 = a();
            String name3 = property.getName();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String string = r4VarA3.getString(name3, (String) obj);
            kotlin.jvm.internal.o.e(string, "null cannot be cast to non-null type T of com.tencent.luggage.util.LuggageMMKVProperty");
            return string;
        }
        if (kotlin.jvm.internal.o.b(cls2, Long.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Long.class)) {
            r4 r4VarA4 = a();
            String name4 = property.getName();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            return Long.valueOf(r4VarA4.getLong(name4, ((Long) obj).longValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, Boolean.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Boolean.class)) {
            r4 r4VarA5 = a();
            String name5 = property.getName();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return Boolean.valueOf(r4VarA5.getBoolean(name5, ((Boolean) obj).booleanValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, byte[].class)) {
            byte[] bArrJ = a().j(property.getName());
            if (bArrJ != null) {
                obj = bArrJ;
            }
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type T of com.tencent.luggage.util.LuggageMMKVProperty");
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        if (!arrayList.contains(com.tencent.mm.protobuf.f.class)) {
            throw new IllegalAccessError("unsupported type:" + cls2);
        }
        byte[] bArrJ2 = a().j(property.getName());
        if (bArrJ2 == null) {
            return obj;
        }
        try {
            Object objNewInstance = cls2.newInstance();
            kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProtoBuf");
            com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) objNewInstance;
            fVar.parseFrom(bArrJ2);
            return fVar;
        } catch (Exception unused) {
            m2.e("AppBrand.utils.AppBrandMMKVProperty", "parse pb failed, class:" + cls2.getCanonicalName(), null);
            return obj;
        }
    }

    public final void c(Object thisRef, ki5.v property, Object obj) {
        kotlin.jvm.internal.o.g(thisRef, "thisRef");
        kotlin.jvm.internal.o.g(property, "property");
        this.f372543d = thisRef;
        if (obj == null) {
            a().R(property.getName());
            return;
        }
        Class cls = Float.TYPE;
        Class cls2 = this.f372542c;
        if (kotlin.jvm.internal.o.b(cls2, cls) ? true : kotlin.jvm.internal.o.b(cls2, Float.class)) {
            a().putFloat(property.getName(), ((Float) obj).floatValue());
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, Integer.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Integer.class)) {
            a().putInt(property.getName(), ((Integer) obj).intValue());
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, String.class)) {
            a().putString(property.getName(), (String) obj);
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, Long.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Long.class)) {
            a().putLong(property.getName(), ((Long) obj).longValue());
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, Boolean.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Boolean.class)) {
            a().putBoolean(property.getName(), ((Boolean) obj).booleanValue());
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, byte[].class)) {
            a().D(property.getName(), (byte[]) obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        if (!arrayList.contains(com.tencent.mm.protobuf.f.class)) {
            throw new IllegalAccessError("unsupported type:" + cls2);
        }
        a().D(property.getName(), ((com.tencent.mm.protobuf.f) obj).toByteArray());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(Object defaultValue, String mmkvName) {
        this(defaultValue);
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        kotlin.jvm.internal.o.g(mmkvName, "mmkvName");
        this.f372540a = mmkvName;
        this.f372541b = defaultValue;
        this.f372542c = defaultValue.getClass();
    }
}
