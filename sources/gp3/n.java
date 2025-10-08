package gp3;

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes11.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public q f255161a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f255162b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f255163c;

    /* renamed from: d, reason: collision with root package name */
    public final XmlPullParser f255164d;

    /* renamed from: e, reason: collision with root package name */
    public int f255165e;

    public n(String xml, q qVar) throws XmlPullParserException {
        kotlin.jvm.internal.o.g(xml, "xml");
        this.f255161a = qVar;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        kotlin.jvm.internal.o.f(xmlPullParserNewPullParser, "newPullParser(...)");
        this.f255164d = xmlPullParserNewPullParser;
        xmlPullParserNewPullParser.setInput(new StringReader(xml));
    }

    public final void a() {
        q qVarEnterParent;
        q qVar = this.f255161a;
        XmlPullParser xmlPullParser = this.f255164d;
        if (qVar != null) {
            String name = xmlPullParser.getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            qVarEnterParent = qVar.enterParent(name);
        } else {
            qVarEnterParent = null;
        }
        this.f255161a = qVarEnterParent;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i16 = 0; i16 < attributeCount; i16++) {
            q qVar2 = this.f255161a;
            if (qVar2 != null) {
                String attributeName = xmlPullParser.getAttributeName(i16);
                kotlin.jvm.internal.o.f(attributeName, "getAttributeName(...)");
                String attributeValue = xmlPullParser.getAttributeValue(i16);
                kotlin.jvm.internal.o.f(attributeValue, "getAttributeValue(...)");
                qVar2.writeAttr(attributeName, attributeValue);
            }
        }
    }

    public final void b(Integer num) {
        String text;
        q qVar;
        XmlPullParser xmlPullParser = this.f255164d;
        if (num != null) {
            if (this.f255163c != null) {
                return;
            } else {
                this.f255163c = num;
            }
        }
        try {
            this.f255162b = false;
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (this.f255161a == null || this.f255162b) {
                    break;
                }
                eventType = xmlPullParser.next();
                if (eventType == 2) {
                    this.f255165e++;
                    a();
                } else if (eventType == 3) {
                    this.f255165e--;
                    q qVar2 = this.f255161a;
                    this.f255161a = qVar2 != null ? qVar2.exitParent("") : null;
                    if (this.f255165e == 0) {
                        break;
                    }
                } else if (eventType == 4 && (text = xmlPullParser.getText()) != null && (qVar = this.f255161a) != null) {
                    qVar.writeText(text);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th6) {
            this.f255163c = null;
            throw th6;
        }
        this.f255163c = null;
    }
}
