package gp3;

import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes4.dex */
public class o {

    /* renamed from: a */
    public final XmlPullParser f255166a;

    /* renamed from: b */
    public StringBuilder f255167b = new StringBuilder();

    /* renamed from: c */
    public final Map f255168c;

    /* renamed from: d */
    public final Map f255169d;

    public o(String str) throws XmlPullParserException {
        ThreadLocal threadLocal = p.f255170a;
        XmlPullParser xmlPullParser = (XmlPullParser) threadLocal.get();
        this.f255166a = xmlPullParser;
        if (xmlPullParser == null) {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.f255166a = xmlPullParserNewPullParser;
            threadLocal.set(xmlPullParserNewPullParser);
        }
        this.f255166a.setInput(new StringReader(str));
        this.f255169d = new HashMap();
        this.f255168c = new HashMap();
    }

    public Map a() throws XmlPullParserException, IOException {
        Map map;
        XmlPullParser xmlPullParser = this.f255166a;
        int eventType = xmlPullParser.getEventType();
        while (true) {
            map = this.f255168c;
            if (eventType == 1) {
                break;
            }
            eventType = xmlPullParser.next();
            if (eventType == 2) {
                StringBuilder sb6 = this.f255167b;
                sb6.append('.');
                sb6.append(xmlPullParser.getName());
                String string = this.f255167b.toString();
                int iHashCode = string.hashCode();
                HashMap map2 = (HashMap) this.f255169d;
                Integer num = (Integer) map2.get(Integer.valueOf(iHashCode));
                if (num != null) {
                    Integer numValueOf = Integer.valueOf(num.intValue() + 1);
                    this.f255167b.append(numValueOf);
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
                    ((HashMap) map).put(this.f255167b.toString(), text);
                }
            } else if (eventType == 3) {
                StringBuilder sb7 = this.f255167b;
                StringBuilder sbDelete = sb7.delete(sb7.lastIndexOf("."), this.f255167b.length());
                this.f255167b = sbDelete;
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
