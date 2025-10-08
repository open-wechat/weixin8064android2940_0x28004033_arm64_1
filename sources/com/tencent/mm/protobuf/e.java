package com.tencent.mm.protobuf;

import com.tencent.mapsdk.internal.rv;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.v;
import ph5.z;
import wk5.g0;
import wk5.h0;
import wk5.w;

/* loaded from: classes9.dex */
public class e extends f {
    private Object[] __cachedMaps;
    private i[] __fields;
    private boolean[] __hasSetBitSet;
    public boolean __hasSetEnabled;
    public boolean __printBytes;

    public e(j[] attrs) {
        o.g(attrs, "attrs");
        ArrayList arrayList = new ArrayList(attrs.length);
        for (j jVar : attrs) {
            arrayList.add(new i(jVar, null, 2, null));
        }
        this.__fields = (i[]) arrayList.toArray(new i[0]);
        this.__hasSetBitSet = new boolean[attrs.length];
        this.__cachedMaps = new Object[attrs.length];
    }

    public final <T> void addElement(int i16, T t16) {
        getList(i16).add(t16);
        this.__fields[i16].f181697a.getClass();
    }

    public int appendAttrs(j[] attrs) {
        o.g(attrs, "attrs");
        i[] iVarArr = this.__fields;
        int length = iVarArr.length;
        ArrayList arrayList = new ArrayList(attrs.length);
        for (j jVar : attrs) {
            arrayList.add(new i(jVar, null, 2, null));
        }
        this.__fields = (i[]) v.y(iVarArr, arrayList.toArray(new i[0]));
        boolean[] zArr = this.__hasSetBitSet;
        int length2 = attrs.length;
        o.g(zArr, "<this>");
        int length3 = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length3 + length2);
        System.arraycopy(new boolean[length2], 0, zArrCopyOf, length3, length2);
        o.d(zArrCopyOf);
        this.__hasSetBitSet = zArrCopyOf;
        this.__cachedMaps = new Object[attrs.length];
        return length;
    }

    public final Object b(j jVar, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objValueOf;
        Constructor constructor;
        Object objNewInstance = null;
        switch (jVar.f181702d) {
            case 2:
                return h0.g(String.valueOf(obj));
            case 3:
                return h0.h(String.valueOf(obj));
            case 4:
                String strValueOf = String.valueOf(obj);
                try {
                    if (w.f393314a.d(strValueOf)) {
                        objValueOf = Double.valueOf(Double.parseDouble(strValueOf));
                        break;
                    }
                } catch (NumberFormatException unused) {
                }
                return null;
            case 5:
                return g0.e(String.valueOf(obj));
            case 6:
                if (!this.__printBytes) {
                    objValueOf = g.a((String) obj, rv.f32703b);
                    break;
                } else {
                    objValueOf = g.b(oy0.d.a((String) obj, 0));
                    break;
                }
            case 7:
                return Boolean.valueOf(o.b(String.valueOf(obj), "true"));
            case 8:
                Class cls = jVar.f181703e;
                if (cls != null && (constructor = cls.getConstructor(new Class[0])) != null) {
                    objNewInstance = constructor.newInstance(new Object[0]);
                }
                return (objNewInstance == null || !(objNewInstance instanceof f)) ? obj : ((f) objNewInstance).fromJson(String.valueOf(obj));
            default:
                return obj;
        }
        return objValueOf;
    }

    public final Object c(j jVar, hl5.a aVar, int i16) {
        Constructor constructor;
        switch (jVar.f181702d) {
            case 1:
                return aVar.k(i16);
            case 2:
                return Integer.valueOf(aVar.g(i16));
            case 3:
                return Long.valueOf(aVar.i(i16));
            case 4:
                return Double.valueOf(aVar.e(i16));
            case 5:
                return Float.valueOf(aVar.f(i16));
            case 6:
                return aVar.d(i16);
            case 7:
                return Boolean.valueOf(aVar.c(i16));
            case 8:
                ArrayList arrayList = new ArrayList();
                LinkedList linkedListJ = aVar.j(i16);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    try {
                        Class cls = jVar.f181703e;
                        Object objNewInstance = (cls == null || (constructor = cls.getConstructor(new Class[0])) == null) ? null : constructor.newInstance(new Object[0]);
                        if (objNewInstance != null && (objNewInstance instanceof f)) {
                            if (bArr != null) {
                                if (!(bArr.length == 0)) {
                                    ((f) objNewInstance).parseFrom(bArr);
                                }
                            }
                            arrayList.add(objNewInstance);
                        }
                    } catch (Exception unused) {
                    }
                }
                return arrayList;
            default:
                this.__includeUnKnownField = true;
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (!(fVar instanceof e)) {
            return false;
        }
        i[] iVarArr = this.__fields;
        e eVar = (e) fVar;
        if (iVarArr.length != eVar.__fields.length) {
            return false;
        }
        int length = iVarArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (!oy0.f.f323081a.a(getOrDefault(i16), eVar.getOrDefault(i16))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.protobuf.f
    public int computeSize() {
        int iJ;
        try {
            i[] iVarArr = this.__fields;
            int length = iVarArr.length;
            int i16 = 0;
            for (int i17 = 0; i17 < length; i17++) {
                j jVar = iVarArr[i17].f181697a;
                int i18 = jVar.f181699a;
                if (jVar.f181701c) {
                    iJ = gl5.a.g(i18, jVar.f181702d, getLinkedList(i17));
                } else {
                    if (!this.__hasSetEnabled || hasSet(i17)) {
                        switch (jVar.f181702d) {
                            case 1:
                                String string = getString(i17);
                                if (string != null) {
                                    iJ = gl5.a.j(i18, string);
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                iJ = gl5.a.e(i18, getInteger(i17));
                                break;
                            case 3:
                                iJ = gl5.a.h(i18, getLong(i17));
                                break;
                            case 4:
                                iJ = gl5.a.c(i18, getDouble(i17));
                                break;
                            case 5:
                                iJ = gl5.a.d(i18, getFloat(i17));
                                break;
                            case 6:
                                g byteString = getByteString(i17);
                                if (byteString != null) {
                                    iJ = gl5.a.b(i18, byteString);
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                iJ = gl5.a.a(i18, getBoolean(i17));
                                break;
                            case 8:
                                f custom = getCustom(i17);
                                if (custom != null) {
                                    iJ = gl5.a.i(i18, custom.computeSize());
                                    break;
                                } else {
                                    break;
                                }
                            default:
                                continue;
                        }
                    }
                }
                i16 += iJ;
            }
            return i16;
        } catch (Exception unused) {
            return 0;
        }
    }

    public final String debugString() {
        i[] iVarArr = this.__fields;
        if (iVarArr.length != 2 || !o.b(iVarArr[0].f181697a.f181700b, "key") || !o.b(this.__fields[1].f181697a.f181700b, "value")) {
            String string = toJSON().toString();
            o.f(string, "toString(...)");
            return string;
        }
        i[] iVarArr2 = this.__fields;
        return iVarArr2[0].f181698b + "=" + iVarArr2[1].f181698b;
    }

    public final f fromProtobuf(byte[] bArr) {
        return parseFrom(bArr);
    }

    public final boolean getBoolean(int i16) {
        Boolean bool = (Boolean) getOrDefault(i16);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final g getByteString(int i16) {
        return (g) getOrDefault(i16);
    }

    public final <T> List<T> getCommonList(int i16) {
        Object orDefault = getOrDefault(i16);
        if (orDefault instanceof List) {
            return (List) orDefault;
        }
        return null;
    }

    public final <T extends f> T getCustom(int i16) {
        Object orDefault = getOrDefault(i16);
        if (orDefault instanceof f) {
            return (T) orDefault;
        }
        return null;
    }

    public final double getDouble(int i16) {
        Double d16 = (Double) getOrDefault(i16);
        if (d16 != null) {
            return d16.doubleValue();
        }
        return 0.0d;
    }

    public final float getFloat(int i16) {
        Float f16 = (Float) getOrDefault(i16);
        if (f16 != null) {
            return f16.floatValue();
        }
        return 0.0f;
    }

    public final int getInteger(int i16) {
        Integer num = (Integer) getOrDefault(i16);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final <T> LinkedList<T> getLinkedList(int i16) {
        Object orDefault = getOrDefault(i16);
        if (orDefault instanceof LinkedList) {
            return (LinkedList) orDefault;
        }
        return null;
    }

    public final <T> LinkedList<T> getList(int i16) {
        LinkedList<T> linkedList = getLinkedList(i16);
        if (linkedList != null) {
            return linkedList;
        }
        LinkedList<T> linkedList2 = new LinkedList<>();
        set(i16, linkedList2);
        return linkedList2;
    }

    public final long getLong(int i16) {
        Long l16 = (Long) getOrDefault(i16);
        if (l16 != null) {
            return l16.longValue();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> HashMap<K, V> getMap(int i16) {
        HashMap<K, V> map = (HashMap) this.__cachedMaps[i16];
        if (map != null) {
            return map;
        }
        LinkedList<e> list = getList(i16);
        k kVar = new k(new a(list), new b(this.__fields[i16].f181697a, list), new c(list));
        for (e eVar : list) {
            Object orDefault = eVar.getOrDefault(0);
            Object orDefault2 = eVar.getOrDefault(1);
            if (orDefault != null && orDefault2 != null) {
                kVar.put(orDefault, orDefault2);
            }
        }
        this.__cachedMaps[i16] = kVar;
        return kVar;
    }

    public Object getOrDefault(int i16) {
        i iVar = this.__fields[i16];
        Object obj = iVar.f181698b;
        return obj == null ? iVar.f181697a.f181704f : obj;
    }

    public final String getString(int i16) {
        return (String) getOrDefault(i16);
    }

    public final i[] get__fields() {
        return this.__fields;
    }

    public final boolean[] get__hasSetBitSet() {
        return this.__hasSetBitSet;
    }

    public final boolean hasSet(int i16) {
        return this.__hasSetBitSet[i16];
    }

    @Override // com.tencent.mm.protobuf.f
    public f parseFrom(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        this.__initialProtobufBytes = bArr;
        hl5.a aVar = new hl5.a(bArr, f.unknownTagHandler);
        for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
            if (!populateBuilderWithField(aVar, this, nextFieldNumber)) {
                aVar.b();
            }
        }
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean populateBuilderWithField(hl5.a reader, f builder, int i16) {
        o.g(reader, "reader");
        o.g(builder, "builder");
        i[] iVarArr = this.__fields;
        int length = iVarArr.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                i17 = -1;
                break;
            }
            if (iVarArr[i17].f181697a.f181699a == i16) {
                break;
            }
            i17++;
        }
        if (i17 == -1) {
            this.__includeUnKnownField = true;
            return false;
        }
        j jVar = this.__fields[i17].f181697a;
        if (jVar.f181701c) {
            Object objC = c(jVar, reader, i16);
            if (objC instanceof List) {
                Iterator it = ((Iterable) objC).iterator();
                while (it.hasNext()) {
                    addElement(i17, it.next());
                }
            } else {
                addElement(i17, objC);
            }
        } else {
            Object objC2 = c(jVar, reader, i16);
            if (jVar.f181702d == 8 && (objC2 instanceof List)) {
                Iterator it5 = ((Iterable) objC2).iterator();
                while (it5.hasNext()) {
                    set(i17, it5.next());
                }
            } else {
                set(i17, objC2);
            }
        }
        return true;
    }

    public final void replaceDefault(int i16, Object[] replaceList) {
        o.g(replaceList, "replaceList");
        int length = replaceList.length;
        for (int i17 = 0; i17 < length; i17++) {
            this.__fields[i16 + i17].f181697a.f181704f = replaceList[i17];
        }
    }

    public void set(int i16, Object obj) {
        this.__fields[i16].f181698b = obj;
        this.__hasSetBitSet[i16] = true;
    }

    public final void set__fields(i[] iVarArr) {
        o.g(iVarArr, "<set-?>");
        this.__fields = iVarArr;
    }

    public final void set__hasSetBitSet(boolean[] zArr) {
        o.g(zArr, "<set-?>");
        this.__hasSetBitSet = zArr;
    }

    public final String toHexString() {
        byte[] byteArray = toByteArray();
        o.f(byteArray, "toByteArray(...)");
        return z.V(byteArray, "", null, null, 0, null, d.f181694d, 30, null);
    }

    public final byte[] toProtobuf() {
        return toByteArray();
    }

    public final void touchList(int i16) {
        getList(i16);
    }

    @Override // com.tencent.mm.protobuf.f
    public void writeFields(ll5.a aVar) {
        if (aVar == null) {
            return;
        }
        i[] iVarArr = this.__fields;
        int length = iVarArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            j jVar = iVarArr[i16].f181697a;
            int i17 = jVar.f181699a;
            if (jVar.f181701c) {
                LinkedList linkedList = getLinkedList(i16);
                if (linkedList != null) {
                    if (!(!linkedList.isEmpty())) {
                        linkedList = null;
                    }
                    if (linkedList != null) {
                        aVar.g(i17, jVar.f181702d, linkedList);
                    }
                }
            } else if (!this.__hasSetEnabled || hasSet(i16)) {
                switch (jVar.f181702d) {
                    case 1:
                        String string = getString(i16);
                        if (string != null) {
                            aVar.j(i17, string);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        aVar.e(i17, getInteger(i16));
                        break;
                    case 3:
                        aVar.h(i17, getLong(i16));
                        break;
                    case 4:
                        aVar.c(i17, getDouble(i16));
                        break;
                    case 5:
                        aVar.d(i17, getFloat(i16));
                        break;
                    case 6:
                        g byteString = getByteString(i16);
                        if (byteString != null) {
                            aVar.b(i17, byteString);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        aVar.a(i17, getBoolean(i16));
                        break;
                    case 8:
                        f custom = getCustom(i16);
                        if (custom != null) {
                            aVar.i(i17, custom.computeSize());
                            custom.writeFields(aVar);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public e fromJson(String str) {
        if (str != null && "" != str) {
            try {
                fromJson(new JSONObject(str));
            } catch (Exception unused) {
            }
        }
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            i[] iVarArr = this.__fields;
            int length = iVarArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                String str = iVarArr[i16].f181697a.f181700b;
                if (!this.__hasSetEnabled || hasSet(i16)) {
                    Object orDefault = getOrDefault(i16);
                    if (str != null) {
                        oy0.f.f323081a.d(jSONObject, str, orDefault, this.__printBytes);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public final e fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this;
        }
        try {
            i[] iVarArr = this.__fields;
            int length = iVarArr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                int i18 = i17 + 1;
                j jVar = iVarArr[i16].f181697a;
                Object objOpt = jSONObject.opt(jVar.f181700b);
                if (objOpt != null) {
                    if (jVar.f181701c) {
                        if (objOpt instanceof JSONArray) {
                            int length2 = ((JSONArray) objOpt).length();
                            for (int i19 = 0; i19 < length2; i19++) {
                                addElement(i17, b(jVar, ((JSONArray) objOpt).get(i19)));
                            }
                        }
                    } else {
                        set(i17, b(jVar, objOpt));
                    }
                }
                i16++;
                i17 = i18;
            }
        } catch (Exception unused) {
        }
        return this;
    }
}
