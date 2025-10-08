package com.tencent.mm.sdk.platformtools;

import android.util.Xml;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes11.dex */
public abstract class ea {
    public static final HashMap a(InputStream inputStream) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(inputStream, null);
        String[] strArr = new String[1];
        int eventType = xmlPullParserNewPullParser.getEventType();
        while (eventType != 2) {
            if (eventType == 3) {
                throw new XmlPullParserException("Unexpected end tag at: " + xmlPullParserNewPullParser.getName());
            }
            if (eventType == 4) {
                throw new XmlPullParserException("Unexpected text: " + xmlPullParserNewPullParser.getText());
            }
            eventType = xmlPullParserNewPullParser.next();
            if (eventType == 1) {
                throw new XmlPullParserException("Unexpected end of document");
            }
        }
        return (HashMap) b(xmlPullParserNewPullParser, strArr);
    }

    public static final Object b(XmlPullParser xmlPullParser, String[] strArr) throws XmlPullParserException, IOException, NumberFormatException {
        int next;
        Object objValueOf = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        String name = xmlPullParser.getName();
        if (!name.equals("null")) {
            if (name.equals("string")) {
                String str = "";
                while (true) {
                    int next2 = xmlPullParser.next();
                    if (next2 == 1) {
                        throw new XmlPullParserException("Unexpected end of document in <string>");
                    }
                    if (next2 == 3) {
                        if (xmlPullParser.getName().equals("string")) {
                            strArr[0] = attributeValue;
                            return str;
                        }
                        throw new XmlPullParserException("Unexpected end tag in <string>: " + xmlPullParser.getName());
                    }
                    if (next2 == 4) {
                        str = str + xmlPullParser.getText();
                    } else if (next2 == 2) {
                        throw new XmlPullParserException("Unexpected start tag in <string>: " + xmlPullParser.getName());
                    }
                }
            } else if (name.equals("int")) {
                objValueOf = Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, "value")));
            } else if (name.equals("long")) {
                objValueOf = Long.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("float")) {
                objValueOf = Float.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("double")) {
                objValueOf = Double.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else {
                if (!name.equals(DownloadSetting.TYPE_BOOLEAN)) {
                    if (name.equals("int-array")) {
                        xmlPullParser.next();
                        try {
                            int[] iArr = new int[Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"))];
                            int eventType = xmlPullParser.getEventType();
                            int i16 = 0;
                            do {
                                if (eventType == 2) {
                                    if (!xmlPullParser.getName().equals("item")) {
                                        throw new XmlPullParserException("Expected item tag at: " + xmlPullParser.getName());
                                    }
                                    try {
                                        iArr[i16] = Integer.parseInt(xmlPullParser.getAttributeValue(null, "value"));
                                    } catch (NullPointerException unused) {
                                        throw new XmlPullParserException("Need value attribute in item");
                                    } catch (NumberFormatException unused2) {
                                        throw new XmlPullParserException("Not a number in value attribute in item");
                                    }
                                } else if (eventType == 3) {
                                    if (xmlPullParser.getName().equals("int-array")) {
                                        strArr[0] = attributeValue;
                                        return iArr;
                                    }
                                    if (!xmlPullParser.getName().equals("item")) {
                                        throw new XmlPullParserException("Expected int-array end tag at: " + xmlPullParser.getName());
                                    }
                                    i16++;
                                }
                                eventType = xmlPullParser.next();
                            } while (eventType != 1);
                            throw new XmlPullParserException("Document ended before int-array end tag");
                        } catch (NullPointerException unused3) {
                            throw new XmlPullParserException("Need num attribute in byte-array");
                        } catch (NumberFormatException unused4) {
                            throw new XmlPullParserException("Not a number in num attribute in byte-array");
                        }
                    }
                    if (name.equals("map")) {
                        xmlPullParser.next();
                        HashMap map = new HashMap();
                        int eventType2 = xmlPullParser.getEventType();
                        do {
                            if (eventType2 == 2) {
                                Object objB = b(xmlPullParser, strArr);
                                String str2 = strArr[0];
                                if (str2 == null) {
                                    throw new XmlPullParserException("Map value without name attribute: " + xmlPullParser.getName());
                                }
                                map.put(str2, objB);
                            } else if (eventType2 == 3) {
                                if (xmlPullParser.getName().equals("map")) {
                                    strArr[0] = attributeValue;
                                    return map;
                                }
                                throw new XmlPullParserException("Expected map end tag at: " + xmlPullParser.getName());
                            }
                            eventType2 = xmlPullParser.next();
                        } while (eventType2 != 1);
                        throw new XmlPullParserException("Document ended before map end tag");
                    }
                    if (name.equals("list")) {
                        xmlPullParser.next();
                        ArrayList arrayList = new ArrayList();
                        int eventType3 = xmlPullParser.getEventType();
                        do {
                            if (eventType3 == 2) {
                                arrayList.add(b(xmlPullParser, strArr));
                            } else if (eventType3 == 3) {
                                if (xmlPullParser.getName().equals("list")) {
                                    strArr[0] = attributeValue;
                                    return arrayList;
                                }
                                throw new XmlPullParserException("Expected list end tag at: " + xmlPullParser.getName());
                            }
                            eventType3 = xmlPullParser.next();
                        } while (eventType3 != 1);
                        throw new XmlPullParserException("Document ended before list end tag");
                    }
                    if (!name.equals("set")) {
                        throw new XmlPullParserException("Unknown tag: ".concat(name));
                    }
                    xmlPullParser.next();
                    HashSet hashSet = new HashSet();
                    int eventType4 = xmlPullParser.getEventType();
                    do {
                        if (eventType4 == 2) {
                            hashSet.add(b(xmlPullParser, strArr));
                        } else if (eventType4 == 3) {
                            if (xmlPullParser.getName().equals("set")) {
                                strArr[0] = attributeValue;
                                return hashSet;
                            }
                            throw new XmlPullParserException("Expected set end tag at: " + xmlPullParser.getName());
                        }
                        eventType4 = xmlPullParser.next();
                    } while (eventType4 != 1);
                    throw new XmlPullParserException("Document ended before set end tag");
                }
                objValueOf = Boolean.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            }
        }
        do {
            next = xmlPullParser.next();
            if (next == 1) {
                throw new XmlPullParserException("Unexpected end of document in <" + name + ">");
            }
            if (next == 3) {
                if (xmlPullParser.getName().equals(name)) {
                    strArr[0] = attributeValue;
                    return objValueOf;
                }
                throw new XmlPullParserException("Unexpected end tag in <" + name + ">: " + xmlPullParser.getName());
            }
            if (next == 4) {
                throw new XmlPullParserException("Unexpected text in <" + name + ">: " + xmlPullParser.getName());
            }
        } while (next != 2);
        throw new XmlPullParserException("Unexpected start tag in <" + name + ">: " + xmlPullParser.getName());
    }

    public static final void c(Map map, OutputStream outputStream) throws IllegalStateException, IOException, IllegalArgumentException {
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(outputStream, ProtocolPackage.ServerEncoding);
        xmlSerializerNewSerializer.startDocument(null, Boolean.TRUE);
        xmlSerializerNewSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
        d(map, null, xmlSerializerNewSerializer);
        xmlSerializerNewSerializer.endDocument();
    }

    public static final void d(Map map, String str, XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
        if (map == null) {
            xmlSerializer.startTag(null, "null");
            xmlSerializer.endTag(null, "null");
            return;
        }
        xmlSerializer.startTag(null, "map");
        if (str != null) {
            xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        }
        for (Map.Entry entry : map.entrySet()) {
            e(entry.getValue(), (String) entry.getKey(), xmlSerializer);
        }
        xmlSerializer.endTag(null, "map");
    }

    public static final void e(Object obj, String str, XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
        String str2;
        if (obj == null) {
            xmlSerializer.startTag(null, "null");
            if (str != null) {
                xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
            }
            xmlSerializer.endTag(null, "null");
            return;
        }
        if (obj instanceof String) {
            xmlSerializer.startTag(null, "string");
            if (str != null) {
                xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
            }
            xmlSerializer.text(obj.toString());
            xmlSerializer.endTag(null, "string");
            return;
        }
        if (obj instanceof Integer) {
            str2 = "int";
        } else if (obj instanceof Long) {
            str2 = "long";
        } else if (obj instanceof Float) {
            str2 = "float";
        } else if (obj instanceof Double) {
            str2 = "double";
        } else {
            if (!(obj instanceof Boolean)) {
                int i16 = 0;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    xmlSerializer.startTag(null, "byte-array");
                    if (str != null) {
                        xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                    }
                    int length = bArr.length;
                    xmlSerializer.attribute(null, "num", Integer.toString(length));
                    StringBuilder sb6 = new StringBuilder(bArr.length * 2);
                    while (i16 < length) {
                        byte b16 = bArr[i16];
                        int i17 = b16 >> 4;
                        sb6.append(i17 >= 10 ? (i17 + 97) - 10 : i17 + 48);
                        int i18 = b16 & 255;
                        sb6.append(i18 >= 10 ? (i18 + 97) - 10 : i18 + 48);
                        i16++;
                    }
                    xmlSerializer.text(sb6.toString());
                    xmlSerializer.endTag(null, "byte-array");
                    return;
                }
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    xmlSerializer.startTag(null, "int-array");
                    if (str != null) {
                        xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                    }
                    int length2 = iArr.length;
                    xmlSerializer.attribute(null, "num", Integer.toString(length2));
                    while (i16 < length2) {
                        xmlSerializer.startTag(null, "item");
                        xmlSerializer.attribute(null, "value", Integer.toString(iArr[i16]));
                        xmlSerializer.endTag(null, "item");
                        i16++;
                    }
                    xmlSerializer.endTag(null, "int-array");
                    return;
                }
                if (obj instanceof Map) {
                    d((Map) obj, str, xmlSerializer);
                    return;
                }
                if (obj instanceof List) {
                    List list = (List) obj;
                    xmlSerializer.startTag(null, "list");
                    if (str != null) {
                        xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                    }
                    int size = list.size();
                    while (i16 < size) {
                        e(list.get(i16), null, xmlSerializer);
                        i16++;
                    }
                    xmlSerializer.endTag(null, "list");
                    return;
                }
                if (obj instanceof Set) {
                    Set set = (Set) obj;
                    xmlSerializer.startTag(null, "set");
                    if (str != null) {
                        xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                    }
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        e(it.next(), null, xmlSerializer);
                    }
                    xmlSerializer.endTag(null, "set");
                    return;
                }
                if (!(obj instanceof CharSequence)) {
                    throw new RuntimeException("writeValueXml: unable to write value " + obj);
                }
                xmlSerializer.startTag(null, "string");
                if (str != null) {
                    xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                }
                xmlSerializer.text(obj.toString());
                xmlSerializer.endTag(null, "string");
                return;
            }
            str2 = DownloadSetting.TYPE_BOOLEAN;
        }
        xmlSerializer.startTag(null, str2);
        if (str != null) {
            xmlSerializer.attribute(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        }
        xmlSerializer.attribute(null, "value", obj.toString());
        xmlSerializer.endTag(null, str2);
    }
}
