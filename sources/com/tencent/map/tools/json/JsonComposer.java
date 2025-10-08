package com.tencent.map.tools.json;

import android.text.TextUtils;
import com.tencent.map.tools.Util;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.map.tools.json.annotation.JsonType;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class JsonComposer implements JsonEncoder, JsonParser {
    private static Map<Class, Map<Field, String>> sClassJsonMap = new ConcurrentHashMap();
    private String mFieldNamePrefix;
    private Map<Field, String> mJsonFields;
    private FieldNameStyle mFieldNameStyle = FieldNameStyle.HUMP;
    private boolean mAllowEmpty = true;
    private Map<Field, JsonParser.Deserializer> mFieldDeserializer = new HashMap();
    private Map<Class, JsonParser.Deserializer> mClassDeserializer = new HashMap();

    private synchronized void checkJsonComposerElements() {
        Collection<Field> collectionKeySet;
        Class<? extends JsonParser.Deserializer> clsDeserializer;
        JsonType jsonType = (JsonType) getClass().getAnnotation(JsonType.class);
        if (jsonType != null) {
            this.mAllowEmpty = jsonType.allowEmpty();
            this.mFieldNameStyle = jsonType.fieldNameStyle();
            this.mFieldNamePrefix = jsonType.fieldNamePrefix();
            Class<? extends JsonParser.Deserializer> clsDeserializer2 = jsonType.deserializer();
            if (clsDeserializer2 != JsonParser.Deserializer.class) {
                this.mClassDeserializer.put(getClass(), (JsonParser.Deserializer) Util.newInstance(clsDeserializer2, new Object[0]));
            }
        }
        this.mJsonFields = sClassJsonMap.get(getClass());
        ArrayList arrayList = new ArrayList();
        Map<Field, String> map = this.mJsonFields;
        if (map == null) {
            this.mJsonFields = new ConcurrentHashMap();
            for (Class<?> superclass = getClass(); superclass != JsonComposer.class; superclass = superclass.getSuperclass()) {
                arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
            }
            sClassJsonMap.put(getClass(), this.mJsonFields);
            collectionKeySet = arrayList;
        } else {
            collectionKeySet = map.keySet();
        }
        for (Field field : collectionKeySet) {
            if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()) && !Modifier.isFinal(field.getModifiers())) {
                JsonType jsonType2 = (JsonType) field.getType().getAnnotation(JsonType.class);
                if (jsonType2 != null && (clsDeserializer = jsonType2.deserializer()) != JsonParser.Deserializer.class) {
                    this.mFieldDeserializer.put(field, (JsonParser.Deserializer) Util.newInstance(clsDeserializer, new Object[0]));
                }
                Json json = (Json) field.getAnnotation(Json.class);
                if (json != null) {
                    if (!json.ignore()) {
                        if (TextUtils.isEmpty(json.name())) {
                            this.mJsonFields.put(field, translateFieldName(field.getName()));
                        } else {
                            this.mJsonFields.put(field, json.name());
                        }
                    }
                    Class<? extends JsonParser.Deserializer> clsDeserializer3 = json.deserializer();
                    if (clsDeserializer3 != JsonParser.Deserializer.class) {
                        this.mFieldDeserializer.put(field, (JsonParser.Deserializer) Util.newInstance(clsDeserializer3, new Object[0]));
                    }
                } else if (!field.getName().contains("this")) {
                    this.mJsonFields.put(field, translateFieldName(field.getName()));
                }
            }
        }
    }

    private String pickString(String str) {
        while (!TextUtils.isEmpty(str)) {
            int iIndexOf = str.indexOf("<");
            int iLastIndexOf = str.lastIndexOf(">");
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            if (iLastIndexOf < 0) {
                iLastIndexOf = str.length();
            }
            if (iLastIndexOf > iIndexOf) {
                str = str.substring(iIndexOf + 1, iLastIndexOf);
                if (!str.contains("<") || !str.contains(">")) {
                }
            }
            return str;
        }
        return str;
    }

    private String translateFieldName(String str) {
        String str2 = this.mFieldNamePrefix;
        if (str2 != null && str.startsWith(str2)) {
            String strSubstring = str.substring(this.mFieldNamePrefix.length(), this.mFieldNamePrefix.length() + 1);
            str = strSubstring.toLowerCase() + str.substring(this.mFieldNamePrefix.length() + 1);
        }
        if (this.mFieldNameStyle != FieldNameStyle.UNDERLINE) {
            return str;
        }
        Matcher matcher = Pattern.compile("[A-Z]").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, "_" + matcher.group(0).toLowerCase());
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public Object getFieldValueByJsonName(String str) {
        Map<Field, String> map = this.mJsonFields;
        if (map == null) {
            return null;
        }
        for (Map.Entry<Field, String> entry : map.entrySet()) {
            if (entry.getValue().equals(str)) {
                return entry.getKey().get(this);
            }
        }
        return null;
    }

    public boolean onEachItemParse(String str, Object obj) {
        return false;
    }

    public boolean onEachItemToJson(JSONObject jSONObject, String str, Object obj) {
        return false;
    }

    @Override // com.tencent.map.tools.json.JsonParser
    public void parse(JSONObject jSONObject) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Class clsFindClass;
        checkJsonComposerElements();
        JsonParser.Deserializer deserializer = this.mClassDeserializer.get(getClass());
        if (deserializer != null) {
            try {
                deserializer.deserialize(this, getClass().getName(), jSONObject);
                return;
            } catch (JSONException unused) {
            }
        }
        for (Map.Entry<Field, String> entry : this.mJsonFields.entrySet()) {
            Field key = entry.getKey();
            key.setAccessible(true);
            Class<?> type = key.getType();
            Object objOpt = jSONObject.opt(entry.getValue());
            JsonParser.Deserializer deserializer2 = this.mFieldDeserializer.get(key);
            if (deserializer2 != null) {
                try {
                    key.set(this, deserializer2.deserialize(this, entry.getValue(), objOpt));
                } catch (Exception unused2) {
                }
            }
            if (!onEachItemParse(entry.getValue(), objOpt)) {
                if (objOpt instanceof JSONArray) {
                    Type genericType = key.getGenericType();
                    if (genericType instanceof ParameterizedType) {
                        String strPickString = pickString(genericType.toString());
                        try {
                            if (!TextUtils.isEmpty(strPickString) && (clsFindClass = Util.findClass(strPickString, getClass().getClassLoader())) != null) {
                                key.set(this, Set.class.isAssignableFrom(key.getType()) ? JsonUtils.parseTo(HashSet.class, (JSONArray) objOpt, clsFindClass, new Object[0]) : List.class.isAssignableFrom(key.getType()) ? JsonUtils.parseTo(ArrayList.class, (JSONArray) objOpt, clsFindClass, new Object[0]) : null);
                            }
                        } catch (IllegalAccessException | NumberFormatException | Exception unused3) {
                        }
                    } else {
                        Class cls = (Class) genericType;
                        if (cls.isArray()) {
                            key.set(this, JsonUtils.parseToArray((JSONArray) objOpt, cls.getComponentType()));
                        }
                    }
                } else if (objOpt instanceof JSONObject) {
                    key.set(this, JsonUtils.parseToModel((JSONObject) objOpt, key.getType(), new Object[0]));
                } else if (type == String.class) {
                    key.set(this, String.valueOf(objOpt));
                } else if (type == Boolean.TYPE) {
                    if (objOpt instanceof Boolean) {
                        key.setBoolean(this, ((Boolean) objOpt).booleanValue());
                    } else if (objOpt instanceof String) {
                        if (objOpt.equals("false")) {
                            key.setBoolean(this, false);
                        } else if (objOpt.equals("true")) {
                            key.setBoolean(this, true);
                        }
                    }
                } else if (type == Byte.TYPE) {
                    if (objOpt instanceof Byte) {
                        key.setByte(this, ((Byte) objOpt).byteValue());
                    } else if (objOpt instanceof Number) {
                        key.setByte(this, ((Number) objOpt).byteValue());
                    }
                } else if (type == Character.TYPE) {
                    if (objOpt instanceof Character) {
                        key.setChar(this, ((Character) objOpt).charValue());
                    } else if (objOpt instanceof Integer) {
                        if (Character.isLetter(((Integer) objOpt).intValue())) {
                            key.setChar(this, Character.toChars(((Integer) objOpt).intValue())[0]);
                        } else if (10 > ((Integer) objOpt).intValue() && ((Integer) objOpt).intValue() >= 0) {
                            key.setChar(this, Character.forDigit(((Integer) objOpt).intValue(), 10));
                        }
                    }
                } else if (type == Double.TYPE) {
                    if (objOpt instanceof Number) {
                        key.setDouble(this, ((Number) objOpt).doubleValue());
                    } else if (objOpt instanceof String) {
                        key.setDouble(this, Double.parseDouble((String) objOpt));
                    }
                } else if (type == Float.TYPE) {
                    if (objOpt instanceof Number) {
                        key.setFloat(this, ((Number) objOpt).floatValue());
                    } else if (objOpt instanceof String) {
                        key.setFloat(this, Float.parseFloat((String) objOpt));
                    }
                } else if (type == Integer.TYPE) {
                    if (objOpt instanceof Number) {
                        key.setInt(this, ((Number) objOpt).intValue());
                    } else if (objOpt instanceof String) {
                        key.setInt(this, Integer.parseInt((String) objOpt));
                    }
                } else if (type == Long.TYPE) {
                    if (objOpt instanceof Number) {
                        key.setLong(this, ((Number) objOpt).longValue());
                    } else if (objOpt instanceof String) {
                        key.setLong(this, Long.parseLong((String) objOpt));
                    }
                } else if (type == Short.TYPE) {
                    if (objOpt instanceof Number) {
                        key.setShort(this, ((Number) objOpt).shortValue());
                    } else if (objOpt instanceof String) {
                        key.setShort(this, Short.parseShort((String) objOpt));
                    }
                } else if (objOpt != null) {
                    key.set(this, objOpt);
                }
            }
        }
    }

    @Override // com.tencent.map.tools.json.JsonEncoder
    public JSONObject toJson() throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        Object obj;
        checkJsonComposerElements();
        Set<Map.Entry<Field, String>> setEntrySet = this.mJsonFields.entrySet();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Field, String> entry : setEntrySet) {
            Field key = entry.getKey();
            key.setAccessible(true);
            Class<?> type = key.getType();
            JSONArray jSONArray = null;
            try {
                obj = key.get(this);
            } catch (IllegalAccessException unused) {
                obj = null;
            }
            if (!onEachItemToJson(jSONObject, entry.getValue(), obj)) {
                if (Collection.class.isAssignableFrom(type)) {
                    try {
                        Collection collection = (Collection) key.get(this);
                        JSONArray jSONArray2 = new JSONArray();
                        if (collection != null && !collection.isEmpty()) {
                            for (Object obj2 : collection) {
                                if (obj2 instanceof JsonEncoder) {
                                    jSONArray2.put(JsonUtils.modelToJson(obj2));
                                }
                            }
                        }
                        String value = entry.getValue();
                        if (this.mAllowEmpty || (collection != null && !collection.isEmpty())) {
                            jSONArray = jSONArray2;
                        }
                        jSONObject.put(value, jSONArray);
                    } catch (IllegalAccessException | JSONException unused2) {
                    }
                } else {
                    Object jSONObject2 = key.get(this);
                    if (jSONObject2 instanceof Double) {
                        jSONObject.put(entry.getValue(), ((Double) jSONObject2).doubleValue());
                    } else if (jSONObject2 instanceof Long) {
                        jSONObject.put(entry.getValue(), ((Long) jSONObject2).longValue());
                    } else if (jSONObject2 instanceof Integer) {
                        jSONObject.put(entry.getValue(), ((Integer) jSONObject2).intValue());
                    } else if (jSONObject2 instanceof Boolean) {
                        jSONObject.put(entry.getValue(), ((Boolean) jSONObject2).booleanValue());
                    } else if (jSONObject2 instanceof JsonEncoder) {
                        jSONObject.put(entry.getValue(), JsonUtils.modelToJson(jSONObject2));
                    } else if (jSONObject2 == null || !jSONObject2.getClass().isArray()) {
                        String value2 = entry.getValue();
                        if (jSONObject2 == null && this.mAllowEmpty) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject.put(value2, jSONObject2);
                    } else {
                        jSONObject.put(entry.getValue(), new JSONArray(jSONObject2));
                    }
                }
            }
        }
        return jSONObject;
    }
}
