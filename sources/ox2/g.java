package ox2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import gl.d4;
import java.io.IOException;
import kotlin.jvm.internal.o;
import oh5.n;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public abstract class g extends a {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f323051a = oh5.h.a(new f(this));

    @Override // ox2.a
    public void a(XmlPullParser parser) {
        o.g(parser, "parser");
        String strE = e(parser, d4.COL_ID);
        long jD = d(parser, "createtime");
        g().setId(strE);
        g().setCreateTime(jD);
        super.a(parser);
    }

    @Override // ox2.a
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        o.g(tag, "tag");
        o.g(parser, "parser");
        if (o.b(tag, "displaySourceName")) {
            g().setDisplaySourceName(f(parser));
        }
    }

    public final HandOff g() {
        return (HandOff) ((n) this.f323051a).getValue();
    }

    public abstract HandOff h();
}
