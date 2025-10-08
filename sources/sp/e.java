package sp;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class e extends bq.b {

    /* renamed from: b, reason: collision with root package name */
    public int f357781b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f357782c = new ArrayList();

    @Override // bq.b
    public void a(XmlPullParser parser) {
        kotlin.jvm.internal.o.g(parser, "parser");
        this.f357782c.clear();
        super.a(parser);
    }

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        if (iHashCode != 3242771) {
            if (iHashCode != 96632902) {
                if (iHashCode == 1660947809 && tag.equals("emojiAnimVersion")) {
                    this.f357781b = e(parser);
                    return;
                }
            } else if (tag.equals("emoji")) {
                return;
            }
        } else if (tag.equals("item")) {
            c cVar = new c();
            cVar.a(parser);
            this.f357782c.add(cVar);
            return;
        }
        g(parser);
    }
}
