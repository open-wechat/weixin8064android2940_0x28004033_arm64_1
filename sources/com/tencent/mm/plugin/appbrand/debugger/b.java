package com.tencent.mm.plugin.appbrand.debugger;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.appbrand.ui.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f73199a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f73200b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f73201c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f73202d;

    public b(String key, Object defaultValue, SharedPreferences sharedPreferences, int i16, kotlin.jvm.internal.i iVar) {
        sharedPreferences = (i16 & 4) != 0 ? null : sharedPreferences;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        this.f73199a = key;
        this.f73200b = defaultValue;
        this.f73201c = defaultValue.getClass();
        this.f73202d = sharedPreferences == null ? r4.H("AppBrandDebugUI") : sharedPreferences;
    }

    public final Object a(Object thisRef, ki5.v property) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(thisRef, "thisRef");
        kotlin.jvm.internal.o.g(property, "property");
        boolean zG = d4.g();
        Object obj = this.f73200b;
        if (!zG) {
            return obj;
        }
        Class cls = Float.TYPE;
        Class cls2 = this.f73201c;
        boolean zB = kotlin.jvm.internal.o.b(cls2, cls) ? true : kotlin.jvm.internal.o.b(cls2, Float.class);
        String str = this.f73199a;
        SharedPreferences sharedPreferences = this.f73202d;
        if (zB) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Float");
            return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, Integer.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Integer.class)) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, String.class)) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String string = sharedPreferences.getString(str, (String) obj);
            kotlin.jvm.internal.o.e(string, "null cannot be cast to non-null type T of com.tencent.mm.plugin.appbrand.debugger.AppBrandDebugPreferenceDelegate");
            return string;
        }
        if (kotlin.jvm.internal.o.b(cls2, Long.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Long.class)) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, Boolean.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Boolean.class)) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (kotlin.jvm.internal.o.b(cls2, byte[].class)) {
            if (!(sharedPreferences instanceof r4)) {
                throw new IllegalAccessError("unsupported type:" + cls2);
            }
            byte[] bArrJ = ((r4) sharedPreferences).j(str);
            if (bArrJ != null) {
                obj = bArrJ;
            }
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type T of com.tencent.mm.plugin.appbrand.debugger.AppBrandDebugPreferenceDelegate");
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        if (!arrayList.contains(com.tencent.mm.protobuf.f.class) || !(sharedPreferences instanceof r4)) {
            throw new IllegalAccessError("unsupported type:" + cls2);
        }
        byte[] bArrJ2 = ((r4) sharedPreferences).j(str);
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
            m2.e("MicroMsg.AppBrandDebugUIPreferenceDelegate", "parse pb failed, class:" + cls2.getCanonicalName(), null);
            return obj;
        }
    }

    public final void b(Object thisRef, ki5.v property, Object obj) {
        kotlin.jvm.internal.o.g(thisRef, "thisRef");
        kotlin.jvm.internal.o.g(property, "property");
        String str = this.f73199a;
        SharedPreferences sharedPreferences = this.f73202d;
        if (obj == null) {
            sharedPreferences.edit().remove(str).apply();
            return;
        }
        Class cls = Float.TYPE;
        Class cls2 = this.f73201c;
        if (kotlin.jvm.internal.o.b(cls2, cls) ? true : kotlin.jvm.internal.o.b(cls2, Float.class)) {
            sharedPreferences.edit().putFloat(str, ((Float) obj).floatValue()).apply();
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, Integer.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Integer.class)) {
            sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).apply();
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, String.class)) {
            sharedPreferences.edit().putString(str, (String) obj).apply();
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, Long.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Long.class)) {
            sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).apply();
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, Boolean.TYPE) ? true : kotlin.jvm.internal.o.b(cls2, Boolean.class)) {
            sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).apply();
            return;
        }
        if (kotlin.jvm.internal.o.b(cls2, byte[].class)) {
            if (!(sharedPreferences instanceof r4)) {
                throw new IllegalAccessError("unsupported type:" + cls2);
            }
            ((r4) sharedPreferences).D(str, (byte[]) obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Class superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        if (!arrayList.contains(com.tencent.mm.protobuf.f.class) || !(sharedPreferences instanceof r4)) {
            throw new IllegalAccessError("unsupported type:" + cls2);
        }
        ((r4) sharedPreferences).D(str, ((com.tencent.mm.protobuf.f) obj).toByteArray());
    }
}
