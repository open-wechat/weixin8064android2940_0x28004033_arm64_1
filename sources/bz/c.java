package bz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import ki5.v;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public final String f18662a;

    /* renamed from: b */
    public final String f18663b;

    /* renamed from: c */
    public final Object f18664c;

    /* renamed from: d */
    public final Class f18665d;

    /* renamed from: e */
    public Object f18666e;

    /* renamed from: f */
    public final oh5.g f18667f;

    static {
        new a(null);
    }

    public c(Object defaultValue, String key) {
        o.g(defaultValue, "defaultValue");
        o.g(key, "key");
        this.f18662a = "brandService_accounts";
        this.f18667f = oh5.h.a(new b(this));
        this.f18663b = key;
        this.f18664c = defaultValue;
        this.f18665d = defaultValue.getClass();
    }

    public final r4 a() {
        Object value = ((n) this.f18667f).getValue();
        o.f(value, "getValue(...)");
        return (r4) value;
    }

    public final Object b(Object thisRef, v property) throws IllegalAccessException, InstantiationException {
        o.g(thisRef, "thisRef");
        o.g(property, "property");
        this.f18666e = thisRef;
        Class cls = Float.TYPE;
        Class cls2 = this.f18665d;
        boolean zB = o.b(cls2, cls) ? true : o.b(cls2, Float.class);
        String str = this.f18663b;
        Object obj = this.f18664c;
        if (zB) {
            r4 r4VarA = a();
            o.e(obj, "null cannot be cast to non-null type kotlin.Float");
            return Float.valueOf(r4VarA.getFloat(str, ((Float) obj).floatValue()));
        }
        if (o.b(cls2, Integer.TYPE) ? true : o.b(cls2, Integer.class)) {
            r4 r4VarA2 = a();
            o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            return Integer.valueOf(r4VarA2.getInt(str, ((Integer) obj).intValue()));
        }
        if (o.b(cls2, String.class)) {
            r4 r4VarA3 = a();
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String string = r4VarA3.getString(str, (String) obj);
            o.e(string, "null cannot be cast to non-null type T of com.tencent.mm.feature.ecs.util.BrandEcsMMKVProperty");
            return string;
        }
        if (o.b(cls2, Long.TYPE) ? true : o.b(cls2, Long.class)) {
            r4 r4VarA4 = a();
            o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            return Long.valueOf(r4VarA4.getLong(str, ((Long) obj).longValue()));
        }
        if (o.b(cls2, Boolean.TYPE) ? true : o.b(cls2, Boolean.class)) {
            r4 r4VarA5 = a();
            o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return Boolean.valueOf(r4VarA5.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (o.b(cls2, byte[].class)) {
            byte[] bArrJ = a().j(str);
            if (bArrJ != null) {
                obj = bArrJ;
            }
            o.e(obj, "null cannot be cast to non-null type T of com.tencent.mm.feature.ecs.util.BrandEcsMMKVProperty");
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        if (!arrayList.contains(com.tencent.mm.protobuf.f.class)) {
            throw new IllegalAccessError("unsupported type:" + cls2);
        }
        byte[] bArrJ2 = a().j(str);
        if (bArrJ2 == null) {
            return obj;
        }
        try {
            Object objNewInstance = cls2.newInstance();
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProtoBuf");
            com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) objNewInstance;
            fVar.parseFrom(bArrJ2);
            return fVar;
        } catch (Exception unused) {
            m2.e("MircoMsg.BrandEcsMMKVProperty", "parse pb failed, class:" + cls2.getCanonicalName(), null);
            return obj;
        }
    }

    public final void c(Object thisRef, v property, Object obj) {
        o.g(thisRef, "thisRef");
        o.g(property, "property");
        this.f18666e = thisRef;
        String str = this.f18663b;
        if (obj == null) {
            a().R(str);
            return;
        }
        Class cls = Float.TYPE;
        Class cls2 = this.f18665d;
        if (o.b(cls2, cls) ? true : o.b(cls2, Float.class)) {
            a().putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (o.b(cls2, Integer.TYPE) ? true : o.b(cls2, Integer.class)) {
            a().putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (o.b(cls2, String.class)) {
            a().putString(str, (String) obj);
            return;
        }
        if (o.b(cls2, Long.TYPE) ? true : o.b(cls2, Long.class)) {
            a().putLong(str, ((Long) obj).longValue());
            return;
        }
        if (o.b(cls2, Boolean.TYPE) ? true : o.b(cls2, Boolean.class)) {
            a().putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (o.b(cls2, byte[].class)) {
            a().D(str, (byte[]) obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        if (!arrayList.contains(com.tencent.mm.protobuf.f.class)) {
            throw new IllegalAccessError("unsupported type:" + cls2);
        }
        a().D(str, ((com.tencent.mm.protobuf.f) obj).toByteArray());
    }
}
