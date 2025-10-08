package com.tencent.youtu.sdkkitframework.common;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class WeJson {
    private static final String EMPTY_ARR = "[]";
    private static final String EMPTY_MAP = "{}";

    private <T> T fromArr(JSONArray jSONArray, Class<T> cls) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Class<?> componentType = cls.getComponentType();
        T t16 = (T) Array.newInstance(componentType, jSONArray.length());
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            Array.set(t16, i16, fromJsonData(getObject(jSONArray, i16), componentType, componentType));
        }
        return t16;
    }

    private <T> T fromJsonArr(JSONArray jSONArray, Class<T> cls, Class<?> cls2) throws WeJsonException {
        if (cls.equals(List.class)) {
            return (T) fromList(jSONArray, cls, cls2);
        }
        if (cls.isArray()) {
            return (T) fromArr(jSONArray, cls);
        }
        throw new WeJsonException("json \u89e3\u6790\u9519\u8bef:\u4e0d\u652f\u6301\u7684\u7c7b\u578b:".concat(cls.getName()));
    }

    private Object fromJsonData(Object obj, Class<?> cls, Class<?> cls2) {
        return obj instanceof JSONArray ? fromJsonArr((JSONArray) obj, cls, cls2) : obj instanceof JSONObject ? fromJsonObj((JSONObject) obj, cls, cls2) : obj;
    }

    private <T> T fromJsonObj(JSONObject jSONObject, Class<T> cls, Class<?> cls2) {
        return cls.equals(Map.class) ? (T) fromMap(jSONObject, cls, cls2) : (T) fromPojo(jSONObject, cls);
    }

    private List fromList(JSONArray jSONArray, Class<List> cls, Class<?> cls2) throws IllegalAccessException, WeJsonException, InstantiationException {
        List listNewInstance;
        if (cls2 == null) {
            throw new WeJsonException("\u65e0\u6cd5\u786e\u5b9a\u5217\u8868\u9879\u7684\u7c7b\u578b");
        }
        if (cls.getName().equals("java.util.List")) {
            listNewInstance = new ArrayList();
        } else {
            try {
                listNewInstance = cls.newInstance();
            } catch (Exception e16) {
                throw new WeJsonException("\u521b\u5efaList\u7c7b\u578b\u5931\u8d25,\u8be5\u5217\u8868\u4e0d\u652f\u6301\u65e0\u53c2\u5b9e\u4f8b\u5316", e16);
            }
        }
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            Object object = getObject(jSONArray, i16);
            if (object instanceof JSONArray) {
                listNewInstance.add(fromJsonArr((JSONArray) object, cls, cls2));
            } else if (object instanceof JSONObject) {
                listNewInstance.add(fromJsonObj((JSONObject) object, cls, cls2));
            } else {
                listNewInstance.add(object);
            }
        }
        return listNewInstance;
    }

    private Map fromMap(JSONObject jSONObject, Class<Map> cls, Class<?> cls2) throws IllegalAccessException, WeJsonException, InstantiationException {
        Map mapNewInstance;
        if (cls2 == null) {
            throw new WeJsonException("\u65e0\u6cd5\u786e\u5b9a\u5217\u8868\u9879\u7684\u7c7b\u578b");
        }
        if (cls.getName().equals("java.util.Map")) {
            mapNewInstance = new HashMap();
        } else {
            try {
                mapNewInstance = cls.newInstance();
            } catch (Exception e16) {
                throw new WeJsonException("\u521b\u5efaMap\u7c7b\u578b\u5931\u8d25,\u8be5Map\u4e0d\u652f\u6301\u65e0\u53c2\u5b9e\u4f8b\u5316", e16);
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object object = getObject(jSONObject, next);
            if (object != null) {
                mapNewInstance.put(next, fromJsonData(object, cls, cls2));
            } else {
                mapNewInstance.put(next, null);
            }
        }
        return mapNewInstance;
    }

    private <T> T fromPojo(JSONObject jSONObject, Class<T> cls) throws IllegalAccessException, InstantiationException, WeJsonException, IllegalArgumentException, InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        Class<? super T> superclass = cls.getSuperclass();
        Field[] declaredFields2 = new Field[0];
        if (superclass != null) {
            declaredFields2 = superclass.getDeclaredFields();
        }
        int length = declaredFields.length + declaredFields2.length;
        Field[] fieldArr = new Field[length];
        for (int i16 = 0; i16 < declaredFields.length; i16++) {
            fieldArr[i16] = declaredFields[i16];
        }
        for (int length2 = declaredFields.length; length2 < length; length2++) {
            fieldArr[length2] = declaredFields2[length2 - declaredFields.length];
        }
        if (length == 0) {
            return null;
        }
        try {
            T tNewInstance = cls.newInstance();
            for (int i17 = 0; i17 < length; i17++) {
                Field field = fieldArr[i17];
                String name = field.getName();
                if (!name.contains("$")) {
                    int modifiers = field.getModifiers();
                    Object objOpt = jSONObject.opt(name);
                    if (objOpt == null) {
                        continue;
                    } else {
                        Object objFromJsonData = fromJsonData(objOpt, getMemberType(cls, field), getSubType(cls, field, objOpt));
                        if (JSONObject.NULL.equals(objFromJsonData)) {
                            objFromJsonData = null;
                        }
                        if ((modifiers & 1) != 0) {
                            try {
                                field.set(tNewInstance, objFromJsonData);
                            } catch (IllegalAccessException e16) {
                                throw new WeJsonException("\u8bbe\u7f6e\u6210\u5458\u53d8\u91cf\u503c\u5931\u8d25.", e16);
                            }
                        } else {
                            StringBuilder sb6 = new StringBuilder("set");
                            sb6.append(name.substring(0, 1).toUpperCase());
                            sb6.append(name.length() == 1 ? "" : name.substring(1));
                            try {
                                try {
                                    cls.getMethod(sb6.toString(), field.getType()).invoke(tNewInstance, objFromJsonData);
                                } catch (Exception e17) {
                                    throw new WeJsonException("\u8c03\u7528set\u65b9\u6cd5\u5931\u8d25.", e17);
                                }
                            } catch (NoSuchMethodException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            return tNewInstance;
        } catch (Exception e18) {
            throw new WeJsonException("\u5fc5\u987b\u4e3a\u8be5\u7c7b\u578b\u63d0\u4f9b\u4e00\u4e2a\u65e0\u53c2\u6784\u9020\u65b9\u6cd5:".concat(cls.getName()), e18);
        }
    }

    private <T> Class<?> getMemberType(Class<T> cls, Field field) throws WeJsonException {
        if (!(field.getGenericType() instanceof TypeVariable)) {
            return field.getType();
        }
        cls.getTypeParameters();
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof ParameterizedType)) {
            throw new WeJsonException("\u7f3a\u5c11\u6cdb\u578b\u4fe1\u606f:" + cls);
        }
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        if (type instanceof Class) {
            return (Class) type;
        }
        throw new WeJsonException("\u4e0d\u652f\u6301\u5d4c\u5957\u6cdb\u578b");
    }

    private Object getObject(JSONArray jSONArray, int i16) throws WeJsonException {
        try {
            return jSONArray.get(i16);
        } catch (JSONException e16) {
            throw new WeJsonException("JSONArray.get() cause JSONException", e16);
        }
    }

    private <T> Class<?> getSubType(Class<T> cls, Field field, Object obj) throws WeJsonException {
        if (field.getGenericType() instanceof TypeVariable) {
            cls.getTypeParameters();
            Type genericSuperclass = cls.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                throw new WeJsonException("\u7f3a\u5c11\u6cdb\u578b\u4fe1\u606f:" + cls);
            }
            Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
            if (type instanceof Class) {
                return (Class) type;
            }
            throw new WeJsonException("\u4e0d\u652f\u6301\u5d4c\u5957\u6cdb\u578b");
        }
        if (field.getType().equals(List.class)) {
            Type genericType = field.getGenericType();
            if (!(genericType instanceof ParameterizedType)) {
                throw new WeJsonException("\u7f3a\u5c11\u6cdb\u578b\u7c7b\u578b\u58f0\u660e:" + field.getName());
            }
            Type type2 = ((ParameterizedType) genericType).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (Class) type2;
            }
            throw new WeJsonException("\u4e0d\u652f\u6301\u5d4c\u5957\u6cdb\u578b:" + field.getName());
        }
        if (!field.getType().equals(Map.class)) {
            return field.getType();
        }
        Type genericType2 = field.getGenericType();
        if (!(genericType2 instanceof ParameterizedType)) {
            throw new WeJsonException("\u7f3a\u5c11\u6cdb\u578b\u7c7b\u578b\u58f0\u660e:" + field.getName());
        }
        Type type3 = ((ParameterizedType) genericType2).getActualTypeArguments()[1];
        if (type3 instanceof Class) {
            return (Class) type3;
        }
        throw new WeJsonException("\u4e0d\u652f\u6301\u5d4c\u5957\u6cdb\u578b:" + field.getName());
    }

    private String getValidStr(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"").replace("\b", "\\b").replace("\n", "\\n").replace("\r", "\\r").replace("\f", "\\f").replace("\t", "\\t");
    }

    private <T> boolean isPrimitivePackageType(T t16) {
        return (t16 instanceof Integer) || (t16 instanceof Short) || (t16 instanceof Long) || (t16 instanceof Byte) || (t16 instanceof Boolean) || (t16 instanceof Float) || (t16 instanceof Double) || (t16 instanceof Character);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void process(StringBuilder sb6, T t16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (t16.getClass().isPrimitive()) {
            sb6.append(t16);
            return;
        }
        if (t16 instanceof String) {
            sb6.append('\"');
            sb6.append(getValidStr((String) t16));
            sb6.append('\"');
        } else {
            if (isPrimitivePackageType(t16)) {
                sb6.append(t16);
                return;
            }
            if (t16.getClass().isArray()) {
                processArr(sb6, (Object[]) t16);
                return;
            }
            if (t16 instanceof Iterable) {
                processIterable(sb6, (Iterable) t16);
            } else if (t16 instanceof Map) {
                processMap(sb6, (Map) t16);
            } else {
                processObj(sb6, t16);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void processArr(StringBuilder sb6, Object[] objArr) {
        if (objArr.length == 0) {
            sb6.append(EMPTY_ARR);
            return;
        }
        sb6.append('[');
        for (int i16 = 0; i16 < objArr.length; i16++) {
            process(sb6, objArr[i16]);
            if (i16 < objArr.length - 1) {
                sb6.append(',');
            }
        }
        sb6.append(']');
    }

    private void processIterable(StringBuilder sb6, Iterable iterable) {
        Iterator it = iterable.iterator();
        sb6.append('[');
        int i16 = 0;
        while (it.hasNext()) {
            i16++;
            process(sb6, it.next());
            sb6.append(',');
        }
        if (i16 > 0) {
            sb6.deleteCharAt(sb6.length() - 1);
        }
        sb6.append(']');
    }

    private void processMap(StringBuilder sb6, Map<String, Object> map) {
        if (map.size() == 0) {
            sb6.append(EMPTY_MAP);
            return;
        }
        sb6.append('{');
        int size = map.size();
        int i16 = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            if (key != null && !key.equals("") && value != null && (!(value instanceof String) || !entry.equals(""))) {
                sb6.append('\"');
                sb6.append(key);
                sb6.append('\"');
                sb6.append(':');
                process(sb6, value);
                if (i16 < size - 1) {
                    sb6.append(',');
                }
                i16++;
            }
        }
        sb6.append('}');
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void processObj(StringBuilder sb6, T t16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object objInvoke;
        Field[] declaredFields = t16.getClass().getDeclaredFields();
        Field[] declaredFields2 = t16.getClass().getSuperclass().getDeclaredFields();
        int length = declaredFields.length + declaredFields2.length;
        Field[] fieldArr = new Field[length];
        int i16 = 0;
        for (int i17 = 0; i17 < declaredFields.length; i17++) {
            fieldArr[i17] = declaredFields[i17];
        }
        for (int length2 = declaredFields.length; length2 < length; length2++) {
            fieldArr[length2] = declaredFields2[length2 - declaredFields.length];
        }
        if (length == 0) {
            sb6.append(EMPTY_MAP);
            return;
        }
        HashMap map = new HashMap();
        int i18 = 0;
        while (true) {
            String strSubstring = "";
            if (i18 >= length) {
                break;
            }
            try {
                Field field = fieldArr[i18];
                int modifiers = field.getModifiers();
                if ((modifiers & 8) == 0) {
                    String name = field.getName();
                    if (!name.contains("$")) {
                        if ((modifiers & 1) != 0) {
                            Object obj = field.get(t16);
                            if (obj != null) {
                                map.put(name, obj);
                            }
                        } else {
                            Class<?> cls = t16.getClass();
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append("get");
                            sb7.append(name.substring(0, 1).toUpperCase());
                            if (name.length() != 1) {
                                strSubstring = name.substring(1);
                            }
                            sb7.append(strSubstring);
                            Method method = cls.getMethod(sb7.toString(), new Class[0]);
                            if (method != null && (objInvoke = method.invoke(t16, new Object[0])) != null) {
                                map.put(name, objInvoke);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            i18++;
        }
        sb6.append('{');
        int size = map.size();
        for (Map.Entry entry : map.entrySet()) {
            i16++;
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof String) && value.equals("")) {
                if (str.equals("image")) {
                    value = "";
                }
            }
            sb6.append('\"');
            sb6.append(str);
            sb6.append('\"');
            sb6.append(':');
            process(sb6, value);
            if (i16 < size) {
                sb6.append(',');
            }
        }
        sb6.append('}');
    }

    public <T> T fromJson(String str, Class<T> cls) throws WeJsonException {
        if (str == null) {
            return null;
        }
        if (cls == null) {
            throw new WeJsonException("\u5fc5\u987b\u6307\u5b9aclassOfT");
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("[")) {
            try {
                T t16 = (T) fromJsonArr(new JSONArray(strTrim), cls, null);
                if (t16 != null) {
                    return t16;
                }
            } catch (Exception e16) {
                throw new WeJsonException("json \u89e3\u6790\u9519\u8bef" + e16.getMessage(), e16);
            }
        } else if (strTrim.startsWith("{")) {
            try {
                return (T) fromJsonObj(new JSONObject(strTrim), cls, null);
            } catch (Exception e17) {
                throw new WeJsonException("json \u89e3\u6790\u9519\u8bef:" + e17.getMessage(), e17);
            }
        }
        throw new WeJsonException("classOfT \u6307\u5b9a\u9519\u8bef");
    }

    public <T> String toJson(T t16) {
        return toJson(t16, 0);
    }

    public <T> String toJson(T t16, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (t16 == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        process(sb6, t16);
        return sb6.toString();
    }

    private Object getObject(JSONObject jSONObject, String str) throws WeJsonException {
        try {
            return jSONObject.get(str);
        } catch (JSONException e16) {
            throw new WeJsonException("JSONObject.get() cause JSONException", e16);
        }
    }
}
