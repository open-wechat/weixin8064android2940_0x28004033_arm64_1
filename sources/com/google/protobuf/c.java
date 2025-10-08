package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class c extends f implements k8 {
    protected int memoizedSize = -1;

    public static boolean b(Object obj, Object obj2) {
        boolean z16 = obj instanceof byte[];
        if (z16 && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        return (z16 ? y.g((byte[]) obj) : (y) obj).equals(obj2 instanceof byte[] ? y.g((byte[]) obj2) : (y) obj2);
    }

    public static Map c(List list) {
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        k8 k8Var = (k8) it.next();
        r3 descriptorForType = k8Var.getDescriptorForType();
        b4 b4VarL = descriptorForType.l("key");
        b4 b4VarL2 = descriptorForType.l("value");
        Object field = k8Var.getField(b4VarL2);
        if (field instanceof y3) {
            field = Integer.valueOf(((y3) field).f27343e.f26836f);
        }
        map.put(k8Var.getField(b4VarL), field);
        while (it.hasNext()) {
            k8 k8Var2 = (k8) it.next();
            Object field2 = k8Var2.getField(b4VarL2);
            if (field2 instanceof y3) {
                field2 = Integer.valueOf(((y3) field2).f27343e.f26836f);
            }
            map.put(k8Var2.getField(b4VarL), field2);
        }
        return map;
    }

    public static boolean compareFields(Map<b4, Object> map, Map<b4, Object> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (b4 b4Var : map.keySet()) {
            if (!map2.containsKey(b4Var)) {
                return false;
            }
            Object obj = map.get(b4Var);
            Object obj2 = map2.get(b4Var);
            if (b4Var.f26530m == a4.f26472h) {
                if (b4Var.l1()) {
                    List list = (List) obj;
                    List list2 = (List) obj2;
                    if (list.size() != list2.size()) {
                        return false;
                    }
                    for (int i16 = 0; i16 < list.size(); i16++) {
                        if (!b(list.get(i16), list2.get(i16))) {
                            return false;
                        }
                    }
                } else if (!b(obj, obj2)) {
                    return false;
                }
            } else if (b4Var.p()) {
                if (!e8.e(c((List) obj), c((List) obj2))) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public static int hashBoolean(boolean z16) {
        return z16 ? 1231 : 1237;
    }

    @Deprecated
    public static int hashEnum(p6 p6Var) {
        return p6Var.getNumber();
    }

    @Deprecated
    public static int hashEnumList(List<? extends p6> list) {
        Iterator<? extends p6> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashFields(int i16, Map<b4, Object> map) {
        int i17;
        int iA;
        for (Map.Entry<b4, Object> entry : map.entrySet()) {
            b4 key = entry.getKey();
            Object value = entry.getValue();
            int i18 = (i16 * 37) + key.f26525e.f27179f;
            if (key.p()) {
                i17 = i18 * 53;
                iA = e8.a(c((List) value));
            } else if (key.f26530m != a4.f26473i) {
                i17 = i18 * 53;
                iA = value.hashCode();
            } else if (key.l1()) {
                int i19 = i18 * 53;
                Iterator it = ((List) value).iterator();
                int number = 1;
                while (it.hasNext()) {
                    number = (number * 31) + ((p6) it.next()).getNumber();
                }
                i16 = i19 + number;
            } else {
                i17 = i18 * 53;
                iA = ((p6) value).getNumber();
            }
            i16 = i17 + iA;
        }
        return i16;
    }

    @Deprecated
    public static int hashLong(long j16) {
        return (int) (j16 ^ (j16 >>> 32));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k8)) {
            return false;
        }
        k8 k8Var = (k8) obj;
        if (getDescriptorForType() != k8Var.getDescriptorForType()) {
            return false;
        }
        return compareFields(getAllFields(), k8Var.getAllFields()) && getUnknownFields().equals(k8Var.getUnknownFields());
    }

    public List<String> findInitializationErrors() {
        ArrayList arrayList = new ArrayList();
        w8.b(this, "", arrayList);
        return arrayList;
    }

    public String getInitializationErrorString() {
        return w8.a(findInitializationErrors());
    }

    @Override // com.google.protobuf.f
    public int getMemoizedSerializedSize() {
        return this.memoizedSize;
    }

    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashFields = (hashFields(com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptorForType().hashCode(), getAllFields()) * 29) + getUnknownFields().hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    public j8 newBuilderForType(b bVar) {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    @Override // com.google.protobuf.f
    public pa newUninitializedMessageException() {
        return a.newUninitializedMessageException((k8) this);
    }

    @Override // com.google.protobuf.f
    public void setMemoizedSerializedSize(int i16) {
        this.memoizedSize = i16;
    }

    public final String toString() {
        Logger logger = ia.f26817a;
        ga gaVar = ga.f26759b;
        gaVar.getClass();
        try {
            StringBuilder sb6 = new StringBuilder();
            gaVar.a(this, new ha(sb6, false, null));
            return sb6.toString();
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }
}
