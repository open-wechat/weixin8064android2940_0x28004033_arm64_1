package wm4;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public final class b3 extends bq.b {

    /* renamed from: b, reason: collision with root package name */
    public String f393706b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f393707c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f393708d = "";

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        if (iHashCode != 75327) {
            if (iHashCode != 2420395) {
                if (iHashCode == 2575653 && tag.equals("Sha1")) {
                    this.f393708d = f(parser);
                    return;
                }
            } else if (tag.equals("Name")) {
                this.f393707c = f(parser);
                return;
            }
        } else if (tag.equals("Key")) {
            this.f393706b = f(parser);
            return;
        }
        g(parser);
    }
}
