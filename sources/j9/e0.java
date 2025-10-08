package j9;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes8.dex */
public abstract class e0 {
    public static String a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i16 = 0; i16 < attributeCount; i16++) {
            if (str.equals(xmlPullParser.getAttributeName(i16))) {
                return xmlPullParser.getAttributeValue(i16);
            }
        }
        return null;
    }
}
