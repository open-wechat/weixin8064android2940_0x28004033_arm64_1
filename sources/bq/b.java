package bq;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f17317a = new a(null);

    public void a(XmlPullParser parser) {
        String name;
        kotlin.jvm.internal.o.g(parser, "parser");
        while (parser.next() != 3 && parser.getEventType() != 1) {
            if (parser.getEventType() == 2 && (name = parser.getName()) != null) {
                b(name, parser);
            }
        }
    }

    public abstract void b(String str, XmlPullParser xmlPullParser);

    public final int c(XmlPullParser parser, String name) {
        kotlin.jvm.internal.o.g(parser, "parser");
        kotlin.jvm.internal.o.g(name, "name");
        String strD = d(parser, name);
        if (strD.length() == 0) {
            return 0;
        }
        return Integer.parseInt(strD);
    }

    public final String d(XmlPullParser parser, String name) {
        kotlin.jvm.internal.o.g(parser, "parser");
        kotlin.jvm.internal.o.g(name, "name");
        String attributeValue = parser.getAttributeValue(null, name);
        return attributeValue == null ? "" : attributeValue;
    }

    public final int e(XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(parser, "parser");
        String strF = f(parser);
        if (strF.length() == 0) {
            return 0;
        }
        return Integer.parseInt(strF);
    }

    public final String f(XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(parser, "parser");
        if (parser.next() != 4) {
            return "";
        }
        String text = parser.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        parser.nextTag();
        return text;
    }

    public final void g(XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(parser, "parser");
        if (parser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i16 = 1;
        while (i16 != 0) {
            int next = parser.next();
            if (next == 2) {
                i16++;
            } else if (next == 3) {
                i16--;
            }
        }
    }
}
