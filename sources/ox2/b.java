package ox2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import java.io.IOException;
import kotlin.jvm.internal.o;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public final class b extends g {
    @Override // ox2.g, ox2.a
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        o.g(tag, "tag");
        o.g(parser, "parser");
        super.b(tag, parser);
    }

    @Override // ox2.g
    public HandOff h() {
        return new HandOffFile();
    }
}
