package com.tencent.mm.sdk.platformtools;

import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes4.dex */
public class ca {

    /* renamed from: a */
    public final XmlPullParser f182010a;

    /* renamed from: b */
    public StringBuilder f182011b = new StringBuilder();

    /* renamed from: c */
    public final Map f182012c;

    /* renamed from: d */
    public final Map f182013d;

    public ca(String str, String str2, String str3) throws XmlPullParserException {
        ThreadLocal threadLocal = da.f182037b;
        XmlPullParser xmlPullParser = (XmlPullParser) threadLocal.get();
        this.f182010a = xmlPullParser;
        if (xmlPullParser == null) {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.f182010a = xmlPullParserNewPullParser;
            threadLocal.set(xmlPullParserNewPullParser);
        }
        this.f182010a.setInput(new StringReader(str));
        this.f182013d = new HashMap();
        this.f182012c = new HashMap();
    }

    public Map a() throws XmlPullParserException, IOException {
        Map map;
        XmlPullParser xmlPullParser = this.f182010a;
        int eventType = xmlPullParser.getEventType();
        while (true) {
            map = this.f182012c;
            if (eventType == 1) {
                break;
            }
            eventType = xmlPullParser.next();
            if (eventType == 2) {
                StringBuilder sb6 = this.f182011b;
                sb6.append('.');
                sb6.append(xmlPullParser.getName());
                String string = this.f182011b.toString();
                int iHashCode = string.hashCode();
                HashMap map2 = (HashMap) this.f182013d;
                Integer num = (Integer) map2.get(Integer.valueOf(iHashCode));
                if (num != null) {
                    Integer numValueOf = Integer.valueOf(num.intValue() + 1);
                    this.f182011b.append(numValueOf);
                    map2.put(Integer.valueOf(iHashCode), numValueOf);
                    string = string + numValueOf;
                } else {
                    map2.put(Integer.valueOf(iHashCode), 0);
                }
                HashMap map3 = (HashMap) map;
                map3.put(string, "");
                for (int i16 = 0; i16 < xmlPullParser.getAttributeCount(); i16++) {
                    map3.put(string + ".$" + xmlPullParser.getAttributeName(i16), xmlPullParser.getAttributeValue(i16));
                }
            } else if (eventType == 4) {
                String text = xmlPullParser.getText();
                if (text != null) {
                    ((HashMap) map).put(this.f182011b.toString(), text);
                }
            } else if (eventType == 3) {
                StringBuilder sb7 = this.f182011b;
                StringBuilder sbDelete = sb7.delete(sb7.lastIndexOf("."), this.f182011b.length());
                this.f182011b = sbDelete;
                if (sbDelete.length() == 0) {
                    break;
                }
            } else {
                continue;
            }
        }
        return map;
    }
}
