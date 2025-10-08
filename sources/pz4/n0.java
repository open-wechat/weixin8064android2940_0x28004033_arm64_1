package pz4;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes7.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParser f331999a;

    /* renamed from: b, reason: collision with root package name */
    public final XmlSerializer f332000b;

    /* renamed from: c, reason: collision with root package name */
    public StringBuilder f332001c;

    public n0(String str) throws XmlPullParserException {
        ThreadLocal threadLocal = new ThreadLocal();
        ThreadLocal threadLocal2 = new ThreadLocal();
        this.f332001c = new StringBuilder();
        if (threadLocal.get() == null) {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            kotlin.jvm.internal.o.d(xmlPullParserNewPullParser);
            this.f331999a = xmlPullParserNewPullParser;
            threadLocal.set(xmlPullParserNewPullParser);
        }
        Object obj = threadLocal.get();
        kotlin.jvm.internal.o.d(obj);
        XmlPullParser xmlPullParser = (XmlPullParser) obj;
        xmlPullParser.setInput(new StringReader(str));
        this.f331999a = xmlPullParser;
        if (threadLocal2.get() == null) {
            XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
            kotlin.jvm.internal.o.d(xmlSerializerNewSerializer);
            this.f332000b = xmlSerializerNewSerializer;
            threadLocal2.set(xmlSerializerNewSerializer);
        }
        Object obj2 = threadLocal2.get();
        kotlin.jvm.internal.o.d(obj2);
        this.f332000b = (XmlSerializer) obj2;
    }

    public final String a(String replaceKey, String newValue) throws XmlPullParserException, IllegalStateException, IOException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(replaceKey, "replaceKey");
        kotlin.jvm.internal.o.g(newValue, "newValue");
        StringWriter stringWriter = new StringWriter();
        XmlSerializer xmlSerializer = this.f332000b;
        xmlSerializer.setOutput(stringWriter);
        XmlPullParser xmlPullParser = this.f331999a;
        if (xmlPullParser.getEventType() == 0) {
            xmlSerializer.startDocument(xmlPullParser.getInputEncoding(), Boolean.TRUE);
        }
        while (true) {
            int iNextToken = xmlPullParser.nextToken();
            switch (iNextToken) {
                case 0:
                    xmlSerializer.startDocument(xmlPullParser.getInputEncoding(), Boolean.TRUE);
                    continue;
                case 1:
                    xmlSerializer.endDocument();
                    break;
                case 2:
                    StringBuilder sb6 = this.f332001c;
                    sb6.append('.');
                    sb6.append(xmlPullParser.getName());
                    String namespace = xmlPullParser.getNamespace();
                    if (namespace == null || namespace.length() == 0) {
                        namespace = null;
                    }
                    xmlSerializer.startTag(namespace, xmlPullParser.getName());
                    for (int i16 = 0; i16 < xmlPullParser.getAttributeCount(); i16++) {
                        String attributeNamespace = xmlPullParser.getAttributeNamespace(i16);
                        if (attributeNamespace == null || attributeNamespace.length() == 0) {
                            attributeNamespace = null;
                        }
                        xmlSerializer.attribute(attributeNamespace, xmlPullParser.getAttributeName(i16), xmlPullParser.getAttributeValue(i16));
                    }
                    continue;
                    break;
                case 3:
                    String namespace2 = xmlPullParser.getNamespace();
                    xmlSerializer.endTag(namespace2 == null || namespace2.length() == 0 ? null : namespace2, xmlPullParser.getName());
                    StringBuilder sb7 = this.f332001c;
                    StringBuilder sbDelete = sb7.delete(sb7.lastIndexOf("."), this.f332001c.length());
                    kotlin.jvm.internal.o.f(sbDelete, "delete(...)");
                    this.f332001c = sbDelete;
                    if (sbDelete.length() == 0) {
                        break;
                    }
                    break;
                case 4:
                    if (kotlin.jvm.internal.o.b(this.f332001c.toString(), replaceKey)) {
                        xmlSerializer.text(newValue);
                    } else {
                        xmlSerializer.text(xmlPullParser.getText());
                        continue;
                    }
                case 5:
                    if (kotlin.jvm.internal.o.b(this.f332001c.toString(), replaceKey)) {
                        xmlSerializer.cdsect(newValue);
                    } else {
                        xmlSerializer.cdsect(xmlPullParser.getText());
                        continue;
                    }
                case 6:
                    xmlSerializer.entityRef(xmlPullParser.getName());
                    continue;
                case 7:
                    xmlSerializer.ignorableWhitespace(xmlPullParser.getText());
                    continue;
                case 8:
                    xmlSerializer.processingInstruction(xmlPullParser.getText());
                    continue;
                case 9:
                    xmlSerializer.comment(xmlPullParser.getText());
                    continue;
                case 10:
                    xmlSerializer.docdecl(xmlPullParser.getText());
                    continue;
                default:
                    throw new IllegalStateException("Unknown token " + iNextToken);
            }
        }
        xmlSerializer.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
