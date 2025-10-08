package ox2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.IOException;
import kotlin.jvm.internal.o;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public final class h extends g {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // ox2.g, ox2.a
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        o.g(tag, "tag");
        o.g(parser, "parser");
        switch (tag.hashCode()) {
            case -103833126:
                if (tag.equals("handofftype")) {
                    String strF = f(parser);
                    ((HandOffURL) g()).setHandOffType(strF.length() == 0 ? 0 : Integer.parseInt(strF));
                    break;
                }
                break;
            case 116079:
                if (tag.equals("url")) {
                    ((HandOffURL) g()).setUrl(f(parser));
                    break;
                }
                break;
            case 3226745:
                if (tag.equals("icon")) {
                    ((HandOffURL) g()).setIcon(f(parser));
                    break;
                }
                break;
            case 110371416:
                if (tag.equals(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
                    ((HandOffURL) g()).setTitle(f(parser));
                    break;
                }
                break;
        }
        super.b(tag, parser);
    }

    @Override // ox2.g
    public HandOff h() {
        return new HandOffURL();
    }
}
