package ah0;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.oh5;

/* loaded from: classes6.dex */
public abstract class b0 {
    public static final String a(String originKey, HashMap map) {
        kotlin.jvm.internal.o.g(originKey, "originKey");
        if (map == null || !map.containsKey(originKey)) {
            return originKey;
        }
        String str = (String) map.get(originKey);
        return str == null ? "" : str;
    }

    public static final JSONObject b(Object originObj) throws JSONException {
        kotlin.jvm.internal.o.g(originObj, "originObj");
        if (originObj instanceof com.tencent.mm.protobuf.e) {
            return ((com.tencent.mm.protobuf.e) originObj).toJSON();
        }
        JSONObject jSONObject = new JSONObject();
        f(d(originObj, originObj.getClass(), null), jSONObject);
        return jSONObject;
    }

    public static final LinkedList c(LinkedList list, HashMap map) {
        kotlin.jvm.internal.o.g(list, "list");
        Object obj = list.size() > 0 ? list.get(0) : null;
        kotlin.jvm.internal.o.d(obj);
        if (obj.getClass().isPrimitive() || (obj instanceof String)) {
            return list;
        }
        if (obj instanceof oh5) {
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(it.next().toString());
            }
            return linkedList;
        }
        if (!(obj instanceof com.tencent.mm.protobuf.f)) {
            return null;
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            kotlin.jvm.internal.o.d(next);
            linkedList2.add(d(next, next.getClass(), map));
        }
        return linkedList2;
    }

    public static final HashMap d(Object obj, Class clazz, HashMap map) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        LinkedList linkedListC;
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(clazz, "clazz");
        HashMap map2 = new HashMap();
        Field[] fields = clazz.getFields();
        kotlin.jvm.internal.o.d(fields);
        for (Field field : fields) {
            try {
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    if (field.getType().isPrimitive() || (obj2 instanceof String)) {
                        String name = field.getName();
                        kotlin.jvm.internal.o.f(name, "getName(...)");
                        map2.put(a(name, map), obj2);
                    } else if (obj2 instanceof com.tencent.mm.protobuf.f) {
                        if (!Modifier.isStatic(field.getModifiers())) {
                            Class<?> type = field.getType();
                            kotlin.jvm.internal.o.f(type, "getType(...)");
                            HashMap mapD = d(obj2, type, map);
                            String name2 = field.getName();
                            kotlin.jvm.internal.o.f(name2, "getName(...)");
                            map2.put(a(name2, map), mapD);
                        }
                    } else if ((obj2 instanceof LinkedList) && (linkedListC = c((LinkedList) obj2, map)) != null) {
                        String name3 = field.getName();
                        kotlin.jvm.internal.o.f(name3, "getName(...)");
                        map2.put(a(name3, map), linkedListC);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return map2;
    }

    public static final void e(List list, JSONArray array) throws JSONException {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(array, "array");
        for (Object obj : list) {
            if (obj instanceof LinkedList) {
                JSONArray jSONArray = new JSONArray();
                e((List) obj, jSONArray);
                array.put(jSONArray);
            } else if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                f((Map) obj, jSONObject);
                array.put(jSONObject);
            } else {
                array.put(obj);
            }
        }
    }

    public static final void f(Map map, JSONObject obj) throws JSONException {
        kotlin.jvm.internal.o.g(map, "map");
        kotlin.jvm.internal.o.g(obj, "obj");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                f((Map) value, jSONObject);
                obj.put(str, jSONObject);
            } else if (value instanceof LinkedList) {
                JSONArray jSONArray = new JSONArray();
                e((LinkedList) value, jSONArray);
                obj.put(str, jSONArray);
            } else if (value instanceof Long) {
                obj.put(str, value.toString());
            } else {
                obj.put(str, value);
            }
        }
    }

    public static final JSONObject g(Object originObj) {
        kotlin.jvm.internal.o.g(originObj, "originObj");
        try {
            return b(originObj);
        } catch (Exception e16) {
            m2.e("safePbToJSON", "[safePbToJSON] e:" + e16.getMessage(), null);
            return new JSONObject();
        }
    }

    public static final com.tencent.mm.protobuf.g h(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
    }
}
