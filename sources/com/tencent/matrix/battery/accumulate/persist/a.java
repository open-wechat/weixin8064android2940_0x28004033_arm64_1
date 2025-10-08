package com.tencent.matrix.battery.accumulate.persist;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import ph5.c0;
import ph5.n0;
import tg.b;
import tg.d;
import tg.f;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a */
    public static final a f33966a = new a();

    /* renamed from: b */
    public static final g f33967b = h.a(tg.h.f364301d);

    public static List d(a aVar, String str, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 1024;
        }
        aVar.getClass();
        return new d(i16, str);
    }

    public static Map e(a aVar, String str, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 1024;
        }
        aVar.getClass();
        return new f(i16, str);
    }

    public final boolean a(Field field, ki5.d dVar) throws IllegalAccessException, InstantiationException {
        if (dVar != null) {
            if (n0.M(c0.i(i0.a(Integer.TYPE), i0.a(Long.TYPE), i0.a(Float.TYPE), i0.a(Double.TYPE), i0.a(String.class), i0.a(Boolean.TYPE)), dVar) || c0.i(i0.a(List.class), i0.a(Map.class)).contains(dVar)) {
                return true;
            }
            if (li5.f.c(dVar, i0.a(FlattProperty.TypedList.class))) {
                Object objNewInstance = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedList");
                return a(field, ((FlattProperty.TypedList) objNewInstance).itemType());
            }
            if (li5.f.c(dVar, i0.a(FlattProperty.TypedMap.class))) {
                Object objNewInstance2 = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance2, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedMap");
                FlattProperty.TypedMap typedMap = (FlattProperty.TypedMap) objNewInstance2;
                return a(field, typedMap.keyType()) && a(field, typedMap.valueType());
            }
            if (li5.f.c(dVar, i0.a(FlattProperty.TypedPair.class))) {
                Object objNewInstance3 = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance3, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair");
                FlattProperty.TypedPair typedPair = (FlattProperty.TypedPair) objNewInstance3;
                return a(field, typedPair.firstType()) && a(field, typedPair.secondType());
            }
            if (li5.f.c(dVar, i0.a(Parcelable.class)) || li5.f.c(dVar, i0.a(Serializable.class))) {
                if (!dVar.isAbstract()) {
                    return true;
                }
                throw new IllegalStateException(("anno typed should be concrete: " + field + ", " + dVar).toString());
            }
        }
        throw new IllegalStateException(("unsupported type: " + field + ", " + dVar).toString());
    }

    public final void b(FlattParcelable parcelable) throws IOException {
        o.g(parcelable, "parcelable");
        for (Field field : f(parcelable.getClass())) {
            Annotation annotation = field.getAnnotation(FlattProperty.class);
            o.d(annotation);
            FlattProperty flattProperty = (FlattProperty) annotation;
            try {
                Object objG = f33966a.g(i0.a(flattProperty.type()), field);
                field.set(parcelable, objG);
                if (b.a()) {
                    m2.j("MicroMsg.proc.FlattParcelOrm", "#clear: " + field.getName() + ", value=" + objG, null);
                }
            } catch (Throwable th6) {
                String str = "clearErr: " + th6.getMessage() + ", field=" + field.getName() + ", anno=" + flattProperty;
                m2.s("MicroMsg.proc.FlattParcelOrm", str, null);
                zn.a.a(1, "errAccStats", th6, null, "clearErr: " + th6.getMessage(), field.getName(), i0.a(flattProperty.type()).toString());
                b.f364292a = true;
                throw new IOException(str, th6);
            }
        }
    }

    public final void c(String str, Field field, int i16) {
        if (i16 <= 1024) {
            return;
        }
        String str2 = str + "BigSize";
        String str3 = str2 + ": field=" + field.getName() + ", size=" + i16 + '}';
        zn.a.a(1, "errAccStats", null, null, str2, field.getName(), String.valueOf(i16));
        throw new IllegalStateException(str3);
    }

    public final List f(Class cls) {
        Map map = (Map) ((n) f33967b).getValue();
        Object objD0 = map.get(cls);
        if (objD0 == null) {
            Field[] declaredFields = cls.getDeclaredFields();
            o.f(declaredFields, "getDeclaredFields(...)");
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (field.getAnnotation(FlattProperty.class) != null) {
                    arrayList.add(field);
                }
            }
            objD0 = n0.D0(arrayList, new tg.g());
            map.put(cls, objD0);
        }
        return (List) objD0;
    }

    public final Object g(ki5.d dVar, Field field) throws IllegalAccessException, InstantiationException {
        if (o.b(dVar, i0.a(Integer.TYPE))) {
            return 0;
        }
        if (o.b(dVar, i0.a(Long.TYPE))) {
            return 0L;
        }
        if (o.b(dVar, i0.a(Float.TYPE))) {
            return Float.valueOf(0.0f);
        }
        if (o.b(dVar, i0.a(Double.TYPE))) {
            return Double.valueOf(0.0d);
        }
        if (o.b(dVar, i0.a(String.class))) {
            return "";
        }
        if (o.b(dVar, i0.a(Boolean.TYPE))) {
            return Boolean.FALSE;
        }
        if (o.b(dVar, i0.a(List.class))) {
            String name = field.getName();
            o.f(name, "getName(...)");
            return d(this, name, 0, 2, null);
        }
        if (o.b(dVar, i0.a(Map.class))) {
            String name2 = field.getName();
            o.f(name2, "getName(...)");
            return e(this, name2, 0, 2, null);
        }
        if (li5.f.c(dVar, i0.a(FlattProperty.TypedList.class))) {
            String name3 = field.getName();
            o.f(name3, "getName(...)");
            return d(this, name3, 0, 2, null);
        }
        if (li5.f.c(dVar, i0.a(FlattProperty.TypedMap.class))) {
            String name4 = field.getName();
            o.f(name4, "getName(...)");
            return e(this, name4, 0, 2, null);
        }
        if (li5.f.c(dVar, i0.a(FlattProperty.TypedPair.class))) {
            Object objNewInstance = ci5.a.b(dVar).newInstance();
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair");
            FlattProperty.TypedPair typedPair = (FlattProperty.TypedPair) objNewInstance;
            return new l(g(typedPair.firstType(), field), g(typedPair.secondType(), field));
        }
        if (li5.f.c(dVar, i0.a(Parcelable.class))) {
            throw new IllegalStateException("can not used in filed: " + field + ", " + dVar);
        }
        if (li5.f.c(dVar, i0.a(Serializable.class))) {
            throw new IllegalStateException("can not used in filed: " + field + ", " + dVar);
        }
        throw new IllegalStateException("unsupported type: " + field + ", " + dVar);
    }

    public final Object h(ki5.d dVar, Parcel parcel, Field field, ClassLoader classLoader) throws IllegalAccessException, InstantiationException {
        if (o.b(dVar, i0.a(Integer.TYPE))) {
            return Integer.valueOf(parcel.readInt());
        }
        if (o.b(dVar, i0.a(Long.TYPE))) {
            return Long.valueOf(parcel.readLong());
        }
        if (o.b(dVar, i0.a(Float.TYPE))) {
            return Float.valueOf(parcel.readFloat());
        }
        if (o.b(dVar, i0.a(Double.TYPE))) {
            return Double.valueOf(parcel.readDouble());
        }
        if (o.b(dVar, i0.a(String.class))) {
            return parcel.readString();
        }
        if (o.b(dVar, i0.a(Boolean.TYPE))) {
            return Boolean.valueOf(parcel.readInt() == 1);
        }
        if (o.b(dVar, i0.a(List.class))) {
            String name = field.getName();
            o.f(name, "getName(...)");
            List listD = d(this, name, 0, 2, null);
            parcel.readList(listD, classLoader);
            return listD;
        }
        if (o.b(dVar, i0.a(Map.class))) {
            String name2 = field.getName();
            o.f(name2, "getName(...)");
            Map mapE = e(this, name2, 0, 2, null);
            parcel.readMap(mapE, classLoader);
            return mapE;
        }
        boolean zC = li5.f.c(dVar, i0.a(FlattProperty.TypedList.class));
        a aVar = f33966a;
        if (zC) {
            String name3 = field.getName();
            o.f(name3, "getName(...)");
            List listD2 = d(this, name3, 0, 2, null);
            int i16 = parcel.readInt();
            aVar.c("readList", field, i16);
            if (i16 > 0) {
                Object objNewInstance = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedList");
                ki5.d dVarItemType = ((FlattProperty.TypedList) objNewInstance).itemType();
                for (int i17 = 0; i17 < i16; i17++) {
                    ((d) listD2).add(h(dVarItemType, parcel, field, classLoader));
                }
            }
            return listD2;
        }
        if (!li5.f.c(dVar, i0.a(FlattProperty.TypedMap.class))) {
            if (li5.f.c(dVar, i0.a(FlattProperty.TypedPair.class))) {
                Object objNewInstance2 = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance2, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair");
                FlattProperty.TypedPair typedPair = (FlattProperty.TypedPair) objNewInstance2;
                return new l(h(typedPair.firstType(), parcel, field, classLoader), h(typedPair.secondType(), parcel, field, classLoader));
            }
            if (li5.f.c(dVar, i0.a(Parcelable.class))) {
                return parcel.readParcelable(classLoader);
            }
            if (li5.f.c(dVar, i0.a(Serializable.class))) {
                return parcel.readSerializable();
            }
            throw new IllegalStateException("unsupported type: " + field.getName() + ',' + dVar);
        }
        String name4 = field.getName();
        o.f(name4, "getName(...)");
        Map mapE2 = e(this, name4, 0, 2, null);
        int i18 = parcel.readInt();
        aVar.c("readMap", field, i18);
        if (i18 > 0) {
            Object objNewInstance3 = ci5.a.b(dVar).newInstance();
            o.e(objNewInstance3, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedMap");
            FlattProperty.TypedMap typedMap = (FlattProperty.TypedMap) objNewInstance3;
            ki5.d dVarKeyType = typedMap.keyType();
            ki5.d dVarValueType = typedMap.valueType();
            for (int i19 = 0; i19 < i18; i19++) {
                ((HashMap) mapE2).put(h(dVarKeyType, parcel, field, classLoader), h(dVarValueType, parcel, field, classLoader));
            }
        }
        return mapE2;
    }

    public final void i(ki5.d dVar, Object obj, Parcel parcel, int i16, Field field) throws IllegalAccessException, InstantiationException {
        if (obj instanceof Integer) {
            parcel.writeInt(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            parcel.writeLong(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            parcel.writeFloat(((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            if (!Double.isNaN(number.doubleValue())) {
                parcel.writeDouble(number.doubleValue());
                return;
            }
            throw new IllegalStateException(("Nan double: " + field.getName() + ',' + dVar + ',' + obj).toString());
        }
        if (obj instanceof String) {
            parcel.writeString((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            parcel.writeInt(((Boolean) obj).booleanValue() ? 1 : 0);
            return;
        }
        boolean z16 = obj instanceof List;
        a aVar = f33966a;
        if (z16) {
            if (o.b(dVar, i0.a(List.class))) {
                parcel.writeList((List) obj);
                return;
            }
            if (!li5.f.c(dVar, i0.a(FlattProperty.TypedList.class))) {
                throw new IllegalStateException("unsupported list: " + field.getName() + ',' + dVar + ',' + obj);
            }
            int size = ((List) obj).size();
            aVar.c("writeList", field, size);
            parcel.writeInt(size);
            if (size > 0) {
                Object objNewInstance = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedList");
                ki5.d dVarItemType = ((FlattProperty.TypedList) objNewInstance).itemType();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    aVar.i(dVarItemType, it.next(), parcel, i16, field);
                }
                return;
            }
            return;
        }
        if (obj instanceof Map) {
            if (o.b(dVar, i0.a(Map.class))) {
                parcel.writeMap((Map) obj);
                return;
            }
            if (!li5.f.c(dVar, i0.a(FlattProperty.TypedMap.class))) {
                throw new IllegalStateException("unsupported map: " + field.getName() + ',' + dVar + ',' + obj);
            }
            Map map = (Map) obj;
            int size2 = map.size();
            aVar.c("writeMap", field, size2);
            parcel.writeInt(size2);
            if (size2 > 0) {
                Object objNewInstance2 = ci5.a.b(dVar).newInstance();
                o.e(objNewInstance2, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedMap");
                FlattProperty.TypedMap typedMap = (FlattProperty.TypedMap) objNewInstance2;
                ki5.d dVarKeyType = typedMap.keyType();
                ki5.d dVarValueType = typedMap.valueType();
                for (Map.Entry entry : map.entrySet()) {
                    aVar.i(dVarKeyType, entry.getKey(), parcel, i16, field);
                    aVar.i(dVarValueType, entry.getValue(), parcel, i16, field);
                }
                return;
            }
            return;
        }
        if (!(obj instanceof l)) {
            if (obj instanceof Parcelable) {
                parcel.writeParcelable((Parcelable) obj, i16);
                return;
            }
            if (obj instanceof Serializable) {
                parcel.writeSerializable((Serializable) obj);
                return;
            }
            throw new IllegalStateException("unsupported type: " + field.getName() + ',' + dVar + ',' + obj);
        }
        if (!li5.f.c(dVar, i0.a(FlattProperty.TypedPair.class))) {
            throw new IllegalStateException("unsupported pair: " + field.getName() + ',' + dVar + ',' + obj);
        }
        Object objNewInstance3 = ci5.a.b(dVar).newInstance();
        o.e(objNewInstance3, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair");
        FlattProperty.TypedPair typedPair = (FlattProperty.TypedPair) objNewInstance3;
        ki5.d dVarFirstType = typedPair.firstType();
        ki5.d dVarSecondType = typedPair.secondType();
        l lVar = (l) obj;
        i(dVarFirstType, lVar.f319907d, parcel, i16, field);
        i(dVarSecondType, lVar.f319908e, parcel, i16, field);
    }

    public final void j(FlattParcelable parcelable, Parcel parcel) throws IOException {
        o.g(parcelable, "parcelable");
        o.g(parcel, "parcel");
        List<Field> listF = f(parcelable.getClass());
        listF.size();
        parcelable.getSize();
        for (Field field : listF) {
            Annotation annotation = field.getAnnotation(FlattProperty.class);
            o.d(annotation);
            FlattProperty flattProperty = (FlattProperty) annotation;
            try {
                a aVar = f33966a;
                ki5.d dVarA = i0.a(flattProperty.type());
                ClassLoader classLoader = parcelable.getClass().getClassLoader();
                o.d(classLoader);
                Object objH = aVar.h(dVarA, parcel, field, classLoader);
                field.set(parcelable, objH);
                if (b.a()) {
                    m2.j("MicroMsg.proc.FlattParcelOrm", "#readFromParcel: " + field.getName() + ", value=" + objH, null);
                }
            } catch (Throwable th6) {
                String str = "readErr: " + th6.getMessage() + ", field=" + field.getName() + ", anno=" + flattProperty;
                m2.s("MicroMsg.proc.FlattParcelOrm", str, null);
                zn.a.a(1, "errAccStats", th6, null, "readErr: " + th6.getMessage(), field.getName(), i0.a(flattProperty.type()).toString());
                b.f364292a = true;
                throw new IOException(str, th6);
            }
        }
    }

    public final void k(FlattParcelable parcelable, Parcel parcel, int i16) throws IllegalAccessException, IOException, IllegalArgumentException {
        o.g(parcelable, "parcelable");
        o.g(parcel, "parcel");
        List<Field> listF = f(parcelable.getClass());
        listF.size();
        parcelable.getSize();
        for (Field field : listF) {
            Annotation annotation = field.getAnnotation(FlattProperty.class);
            o.d(annotation);
            FlattProperty flattProperty = (FlattProperty) annotation;
            Object obj = field.get(parcelable);
            try {
                if (b.a()) {
                    m2.j("MicroMsg.proc.FlattParcelOrm", "#writeToParcel: " + field.getName() + ", value=" + obj, null);
                }
                f33966a.i(i0.a(flattProperty.type()), obj, parcel, i16, field);
            } catch (Throwable th6) {
                StringBuilder sb6 = new StringBuilder("writeErr: ");
                sb6.append(th6.getMessage());
                sb6.append(", field=");
                sb6.append(field.getName());
                sb6.append(", anno=");
                sb6.append(flattProperty);
                sb6.append(", type=");
                sb6.append(obj != null ? obj.getClass().getName() : null);
                sb6.append(", value=");
                sb6.append(obj != null ? obj.toString() : null);
                String string = sb6.toString();
                m2.s("MicroMsg.proc.FlattParcelOrm", string, null);
                String[] strArr = new String[5];
                strArr[0] = "writeErr: " + th6.getMessage();
                strArr[1] = field.getName();
                strArr[2] = i0.a(flattProperty.type()).toString();
                strArr[3] = obj != null ? obj.getClass().getName() : null;
                strArr[4] = obj != null ? obj.toString() : null;
                zn.a.a(1, "errAccStats", th6, null, strArr);
                b.f364292a = true;
                throw new IOException(string, th6);
            }
        }
    }
}
