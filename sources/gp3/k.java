package gp3;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.l1;
import ph5.z;
import wk5.i0;
import wk5.n0;

/* loaded from: classes14.dex */
public class k extends a {
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        if (z16) {
            if (obj == null || kotlin.jvm.internal.o.b(obj, 0) || kotlin.jvm.internal.o.b(obj, 0L) || kotlin.jvm.internal.o.b(obj, Float.valueOf(0.0f)) || kotlin.jvm.internal.o.b(obj, Double.valueOf(0.0d)) || kotlin.jvm.internal.o.b(obj, "") || kotlin.jvm.internal.o.b(n0.q0(obj.toString()).toString(), "") || kotlin.jvm.internal.o.b(n0.q0(obj.toString()).toString(), "null")) {
                return true;
            }
        } else if (obj == null) {
            return true;
        }
        return false;
    }

    public String getXmlParserPrefixTag(String tagName, String xmlPrefixTag) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        if (n0.K(xmlPrefixTag)) {
            return tagName;
        }
        return xmlPrefixTag + "." + tagName;
    }

    public String getXmlParserRootTag(String tagName, String xmlPrefixTag) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        return n0.K(xmlPrefixTag) ? tagName : (String) ph5.n0.V(n0.b0(xmlPrefixTag, new String[]{"."}, false, 0, 6, null));
    }

    public final boolean isPrimaryClassType(Class<?> clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        if (kotlin.jvm.internal.o.b(clazz, Integer.TYPE) ? true : kotlin.jvm.internal.o.b(clazz, Short.TYPE) ? true : kotlin.jvm.internal.o.b(clazz, Long.TYPE) ? true : kotlin.jvm.internal.o.b(clazz, Double.TYPE) ? true : kotlin.jvm.internal.o.b(clazz, Float.TYPE) ? true : kotlin.jvm.internal.o.b(clazz, Boolean.TYPE)) {
            return true;
        }
        return kotlin.jvm.internal.o.b(clazz, String.class);
    }

    public boolean isPrimaryValueType(Object obj) {
        return (obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short) || (obj instanceof Character);
    }

    public boolean isXmlListNeedCountAttr(String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        return false;
    }

    public final Class<?> primaryPbFieldToClazz(int i16) {
        if (i16 == 1) {
            return String.class;
        }
        if (i16 == 2) {
            return Integer.TYPE;
        }
        if (i16 == 3) {
            return Long.TYPE;
        }
        if (i16 == 4) {
            return Double.TYPE;
        }
        if (i16 == 5) {
            return Float.TYPE;
        }
        if (i16 != 7) {
            return null;
        }
        return Boolean.TYPE;
    }

    public boolean processXmlEmptySerializeNode(String valueXml, String tagName, boolean z16) {
        kotlin.jvm.internal.o.g(valueXml, "valueXml");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        if (z16) {
            if (kotlin.jvm.internal.o.b(valueXml, "<" + tagName + "></" + tagName + ">")) {
                return true;
            }
        }
        return false;
    }

    public String processXmlValue(Object value, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (!processXmlValueUseCData(value, tagName, itemTagName, z16)) {
            return value instanceof String ? ra4.g.f343843a.a((String) value) : value.toString();
        }
        if (value instanceof Number) {
            return value.toString();
        }
        if (!(value instanceof String) || !n0.y((CharSequence) value, "]]>", false)) {
            return "<![CDATA[" + value + "]]>";
        }
        return "<![CDATA[" + i0.r((String) value, "]]>", "]]]]><![CDATA[>", false) + "]]>";
    }

    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        return false;
    }

    public void putFieldValueFromJsonObject(j serializeObj, JSONObject jsonObj) {
        kotlin.jvm.internal.o.g(serializeObj, "serializeObj");
        kotlin.jvm.internal.o.g(jsonObj, "jsonObj");
        serializeObj.fromJson(jsonObj);
    }

    public void putJSONArrayFromList(JSONArray array, String key, List<?> list, boolean z16) {
        kotlin.jvm.internal.o.g(array, "array");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(list, "list");
        for (Object obj : list) {
            if (!checkValueSkip(key, obj, z16) && obj != null) {
                if (isPrimaryValueType(obj)) {
                    array.put(obj);
                } else if (obj instanceof j) {
                    array.put(((j) obj).toJson(z16));
                }
            }
        }
    }

    public void putJSONObjectFromValue(JSONObject obj, String key, Object obj2, boolean z16) {
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(key, "key");
        if (checkValueSkip(key, obj2, z16) || obj2 == null) {
            return;
        }
        if (obj2 instanceof List) {
            JSONArray jSONArray = new JSONArray();
            putJSONArrayFromList(jSONArray, "", (List) obj2, z16);
            obj.put(key, jSONArray);
        } else if (isPrimaryValueType(obj2)) {
            obj.put(key, obj2);
        } else if (obj2 instanceof j) {
            obj.put(key, ((j) obj2).toJson(z16));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void putListValueFromJsonArray(List<T> list, Class<T> itemClazz, JSONArray jsonArr) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(itemClazz, "itemClazz");
        kotlin.jvm.internal.o.g(jsonArr, "jsonArr");
        int length = jsonArr.length();
        for (int i16 = 0; i16 < length; i16++) {
            Object objOpt = jsonArr.opt(i16);
            if (objOpt != null) {
                if (objOpt instanceof JSONObject) {
                    Constructor<?>[] constructors = itemClazz.getConstructors();
                    kotlin.jvm.internal.o.f(constructors, "getConstructors(...)");
                    Object objNewInstance = ((Constructor) z.J(constructors)).newInstance(new Object[0]);
                    kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.plugin.serialize.BaseSerializeClass");
                    j jVar = (j) objNewInstance;
                    jVar.fromJson((JSONObject) objOpt);
                    list.add(jVar);
                } else if (isPrimaryValueType(objOpt)) {
                    list.add(objOpt);
                }
            }
        }
    }

    public void putXmlStrFromAttribute(StringBuilder xmlBuilder, String key, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(xmlBuilder, "xmlBuilder");
        kotlin.jvm.internal.o.g(key, "key");
        if (checkValueSkip(key, obj, z16) || !isPrimaryValueType(obj)) {
            return;
        }
        if (!(obj instanceof String)) {
            xmlBuilder.append(" " + key + "=\"" + obj + "\"");
            return;
        }
        xmlBuilder.append(" " + key + "=\"" + ra4.g.f343843a.a((String) obj) + "\"");
    }

    public void putXmlStrFromList(StringBuilder xmlBuilder, List<?> list, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(xmlBuilder, "xmlBuilder");
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (!list.isEmpty()) {
            if (isXmlListNeedCountAttr(tagName, itemTagName, z16)) {
                xmlBuilder.append("<" + tagName + " count=\"" + list.size() + "\">");
            } else {
                xmlBuilder.append("<" + tagName + ">");
            }
            for (Object obj : list) {
                if (!checkValueSkip(tagName, obj, z16) && obj != null) {
                    if (obj instanceof j) {
                        xmlBuilder.append(((j) obj).toXml(z16, n0.K(itemTagName) ? ((j) obj).get__serialName() : itemTagName, ""));
                    } else if (isPrimaryValueType(obj)) {
                        String str = n0.K(itemTagName) ? "item" : itemTagName;
                        xmlBuilder.append("<" + str + ">");
                        xmlBuilder.append(processXmlValue(obj, tagName, itemTagName, z16));
                        xmlBuilder.append("</" + str + ">");
                    }
                }
            }
            xmlBuilder.append("</" + tagName + ">");
        }
    }

    public void putXmlStrFromValue(StringBuilder xmlBuilder, String tagName, String itemTagName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(xmlBuilder, "xmlBuilder");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (checkValueSkip(tagName, obj, z16) || obj == null) {
            return;
        }
        if (isPrimaryValueType(obj)) {
            xmlBuilder.append("<" + tagName + ">" + processXmlValue(obj, tagName, itemTagName, z16) + "</" + tagName + ">");
            return;
        }
        if (obj instanceof List) {
            putXmlStrFromList(xmlBuilder, (List) obj, tagName, itemTagName, z16);
        } else if (obj instanceof j) {
            String xml = ((j) obj).toXml(z16, tagName, "");
            if (processXmlEmptySerializeNode(xml, tagName, z16)) {
                return;
            }
            xmlBuilder.append(xml);
        }
    }

    public void putXmlStrPrefixTag(StringBuilder xmlBuilder, String xmlPrefixTag) {
        kotlin.jvm.internal.o.g(xmlBuilder, "xmlBuilder");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        if (!n0.K(xmlPrefixTag)) {
            List listB0 = n0.b0(xmlPrefixTag, new String[]{"."}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB0) {
                if (!n0.K((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strE0 = ph5.n0.e0(arrayList, "><", "<", ">", 0, null, null, 56, null);
            String strE02 = ph5.n0.e0(new l1(arrayList), "></", "</", ">", 0, null, null, 56, null);
            xmlBuilder.insert(0, strE0);
            xmlBuilder.append(strE02);
        }
    }

    public Boolean toSerializeBoolean(String str, Boolean bool) {
        if (str == null || n0.K(str)) {
            return bool;
        }
        try {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        } catch (NumberFormatException unused) {
            return bool;
        }
    }

    public Double toSerializeDouble(String str, Double d16) {
        if (str == null || n0.K(str)) {
            return d16;
        }
        try {
            return Double.valueOf(Double.parseDouble(str));
        } catch (NumberFormatException unused) {
            return d16;
        }
    }

    public Float toSerializeFloat(String str, Float f16) {
        if (str == null || n0.K(str)) {
            return f16;
        }
        try {
            return Float.valueOf(Float.parseFloat(str));
        } catch (NumberFormatException unused) {
            return f16;
        }
    }

    public Integer toSerializeInt(String str, Integer num) {
        if (str == null || n0.K(str)) {
            return num;
        }
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            return num;
        }
    }

    public Long toSerializeLong(String str, Long l16) {
        if (str == null || n0.K(str)) {
            return l16;
        }
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            return l16;
        }
    }

    public Short toSerializeShort(String str, Short sh6) {
        if (str == null || n0.K(str)) {
            return sh6;
        }
        try {
            return Short.valueOf(Short.parseShort(str));
        } catch (NumberFormatException unused) {
            return sh6;
        }
    }

    public String toSerializeString(String str, String str2) {
        return str == null || n0.K(str) ? str2 : str;
    }
}
