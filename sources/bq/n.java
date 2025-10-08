package bq;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import wk5.n0;
import wk5.q0;

/* loaded from: classes6.dex */
public final class n extends b {

    /* renamed from: b, reason: collision with root package name */
    public final List f17328b = new ArrayList();

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        if (!kotlin.jvm.internal.o.b(tag, "VerRange")) {
            g(parser);
            return;
        }
        oh5.u uVarB = q0.b(n0.T(d(parser, "min"), "0x"), 16);
        int i16 = uVarB != null ? uVarB.f319922d : 0;
        oh5.u uVarB2 = q0.b(n0.T(d(parser, "max"), "0x"), 16);
        ((ArrayList) this.f17328b).add(new oh5.l(new oh5.u(i16), new oh5.u(uVarB2 != null ? uVarB2.f319922d : 0)));
        g(parser);
    }
}
