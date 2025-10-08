package bq;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class l extends b {

    /* renamed from: b, reason: collision with root package name */
    public final mv0.h f17326b = new mv0.h();

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        boolean zB = kotlin.jvm.internal.o.b(tag, "AppId");
        mv0.h hVar = this.f17326b;
        if (zB) {
            hVar.f307234d = f(parser);
        } else if (kotlin.jvm.internal.o.b(tag, "UserName")) {
            hVar.f307235e = f(parser);
        } else {
            g(parser);
        }
    }
}
