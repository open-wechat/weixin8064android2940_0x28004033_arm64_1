package bq;

import android.util.Xml;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes6.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String filePath, b xmlContent) throws Throwable {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(xmlContent, "xmlContent");
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamF = w6.F(filePath);
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    kotlin.jvm.internal.o.f(xmlPullParserNewPullParser, "newPullParser(...)");
                    xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                    xmlPullParserNewPullParser.setInput(inputStreamF, null);
                    xmlPullParserNewPullParser.nextTag();
                    xmlContent.a(xmlPullParserNewPullParser);
                    if (inputStreamF != null) {
                        inputStreamF.close();
                    }
                } catch (Exception e16) {
                    e = e16;
                    inputStream = inputStreamF;
                    m2.n("MicroMsg.BaseXmlContent", e, "safeParse error", new Object[0]);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = inputStreamF;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
