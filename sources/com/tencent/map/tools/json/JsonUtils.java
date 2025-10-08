package com.tencent.map.tools.json;

import android.text.TextUtils;
import com.tencent.map.tools.Util;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.annotation.JsonType;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class JsonUtils {
    public static <T> String collectionToJson(Collection<T> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (T t16 : collection) {
            if (t16 instanceof JsonEncoder) {
                jSONArray.put(((JsonEncoder) t16).toJson());
            } else {
                jSONArray.put((Object) null);
            }
        }
        return jSONArray.toString();
    }

    public static <T> JSONObject modelToJson(T t16) {
        if (t16 instanceof JsonEncoder) {
            return ((JsonEncoder) t16).toJson();
        }
        return null;
    }

    public static <T> String modelToJsonString(T t16) {
        JSONObject jSONObjectModelToJson = modelToJson(t16);
        if (jSONObjectModelToJson != null) {
            return jSONObjectModelToJson.toString();
        }
        return null;
    }

    public static <C extends Collection> C parseTo(Class<C> cls, JSONArray jSONArray, Class cls2, Object... objArr) {
        C c16 = (C) Util.newInstance(cls, new Object[0]);
        if (jSONArray != null) {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                Object objOpt = jSONArray.opt(i16);
                if (objOpt instanceof JSONArray) {
                    c16.add(parseTo(cls, (JSONArray) objOpt, cls2, objArr));
                } else if (objOpt instanceof JSONObject) {
                    c16.add(parseToModel((JSONObject) objOpt, cls2, objArr));
                } else if (objOpt.getClass() == cls2) {
                    c16.add(objOpt);
                } else if (objOpt instanceof Integer) {
                    if (cls2 == Double.class) {
                        c16.add(Double.valueOf(((Integer) objOpt).doubleValue()));
                    } else if (cls2 == Long.class) {
                        c16.add(Long.valueOf(((Integer) objOpt).longValue()));
                    } else if (cls2 == Float.class) {
                        c16.add(Float.valueOf(((Integer) objOpt).floatValue()));
                    } else if (cls2 == String.class) {
                        c16.add(objOpt.toString());
                    }
                } else if (objOpt instanceof Double) {
                    if (cls2 == Integer.class) {
                        c16.add(Integer.valueOf(((Double) objOpt).intValue()));
                    } else if (cls2 == Long.class) {
                        c16.add(Long.valueOf(((Double) objOpt).longValue()));
                    } else if (cls2 == Float.class) {
                        c16.add(Float.valueOf(((Double) objOpt).floatValue()));
                    } else if (cls2 == String.class) {
                        c16.add(objOpt.toString());
                    }
                } else if (objOpt instanceof Long) {
                    if (cls2 == Integer.class) {
                        c16.add(Integer.valueOf(((Long) objOpt).intValue()));
                    } else if (cls2 == Double.class) {
                        c16.add(Double.valueOf(((Long) objOpt).doubleValue()));
                    } else if (cls2 == Float.class) {
                        c16.add(Float.valueOf(((Long) objOpt).floatValue()));
                    } else if (cls2 == String.class) {
                        c16.add(objOpt.toString());
                    }
                }
            }
        }
        return c16;
    }

    public static Object parseToArray(JSONArray jSONArray, Class cls) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        Object objNewInstance = Array.newInstance((Class<?>) cls, length);
        for (int i16 = 0; i16 < length; i16++) {
            try {
                Array.set(objNewInstance, i16, jSONArray.get(i16));
            } catch (JSONException unused) {
            }
        }
        return objNewInstance;
    }

    public static <T> List<T> parseToList(JSONArray jSONArray, Class<T> cls, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                arrayList.add(parseToModel(jSONArray.optJSONObject(i16), cls, objArr));
            }
        }
        return arrayList;
    }

    public static <T> T parseToModel(JSONObject jSONObject, Class<T> cls, Object... objArr) {
        Class<? extends JsonParser.Deserializer> clsDeserializer;
        JsonType jsonType = (JsonType) cls.getAnnotation(JsonType.class);
        JsonParser jsonParser = null;
        if (jsonType != null && (clsDeserializer = jsonType.deserializer()) != JsonParser.Deserializer.class) {
            try {
                Object objDeserialize = ((JsonParser.Deserializer) Util.newInstance(clsDeserializer, new Object[0])).deserialize(null, "", jSONObject);
                if (objDeserialize != null) {
                    if (cls.isAssignableFrom(objDeserialize.getClass())) {
                        jsonParser = (T) objDeserialize;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        if (jsonParser == null) {
            jsonParser = (T) Util.newInstance(cls, objArr);
        }
        if (jsonParser instanceof JsonParser) {
            jsonParser.parse(jSONObject);
        }
        return (T) jsonParser;
    }

    public static <T> T parseToModel(String str, Class<T> cls, Object... objArr) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (T) parseToModel(new JSONObject(str), cls, objArr);
        } catch (JSONException unused) {
            return null;
        }
    }
}
