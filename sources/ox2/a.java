package ox2;

import java.io.IOException;
import kotlin.jvm.internal.o;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import wk5.n0;

/* loaded from: classes6.dex */
public abstract class a {
    public void a(XmlPullParser parser) {
        String name;
        o.g(parser, "parser");
        while (parser.next() != 3 && parser.getEventType() != 1) {
            if (parser.getEventType() == 2 && (name = parser.getName()) != null) {
                b(name, parser);
            }
        }
    }

    public abstract void b(String str, XmlPullParser xmlPullParser);

    public final int c(XmlPullParser parser, String name) {
        o.g(parser, "parser");
        o.g(name, "name");
        String strE = e(parser, name);
        if (strE.length() == 0) {
            return 0;
        }
        return Integer.parseInt(strE);
    }

    public final long d(XmlPullParser parser, String name) {
        o.g(parser, "parser");
        o.g(name, "name");
        String strE = e(parser, name);
        if (strE.length() == 0) {
            return 0L;
        }
        return Long.parseLong(strE);
    }

    public final String e(XmlPullParser parser, String name) {
        String string;
        o.g(parser, "parser");
        o.g(name, "name");
        String attributeValue = parser.getAttributeValue(null, name);
        return (attributeValue == null || (string = n0.q0(attributeValue).toString()) == null) ? "" : string;
    }

    public final String f(XmlPullParser parser) throws XmlPullParserException, IOException {
        String text;
        o.g(parser, "parser");
        if (parser.next() == 4) {
            text = parser.getText();
            o.f(text, "getText(...)");
            parser.nextTag();
        } else {
            text = "";
        }
        return n0.q0(text).toString();
    }
}
