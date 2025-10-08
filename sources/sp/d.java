package sp;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class d extends bq.b {

    /* renamed from: b, reason: collision with root package name */
    public int f357779b;

    /* renamed from: c, reason: collision with root package name */
    public int f357780c;

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        if (iHashCode != -1086372345) {
            if (iHashCode != -1017208180) {
                if (iHashCode == 95467907 && tag.equals("delay")) {
                    this.f357779b = e(parser);
                    return;
                }
            } else if (tag.equals("effectId")) {
                f(parser);
                return;
            }
        } else if (tag.equals("effectVersion")) {
            this.f357780c = e(parser);
            return;
        }
        g(parser);
    }
}
