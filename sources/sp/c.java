package sp;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class c extends bq.b {

    /* renamed from: b, reason: collision with root package name */
    public String f357776b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f357777c = "";

    /* renamed from: d, reason: collision with root package name */
    public d f357778d;

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        if (iHashCode != -2092800739) {
            if (iHashCode != -796017875) {
                if (iHashCode == 106079 && tag.equals("key")) {
                    this.f357776b = f(parser);
                    return;
                }
            } else if (tag.equals("animFile")) {
                this.f357777c = f(parser);
                return;
            }
        } else if (tag.equals("screenEffect")) {
            d dVar = new d();
            dVar.a(parser);
            this.f357778d = dVar;
            return;
        }
        g(parser);
    }
}
