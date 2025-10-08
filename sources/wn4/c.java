package wn4;

import java.io.IOException;
import kotlin.jvm.internal.o;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes7.dex */
public abstract class c {
    public static final void a(b bVar, XmlSerializer serializer) throws IllegalStateException, IOException, IllegalArgumentException {
        o.g(bVar, "<this>");
        o.g(serializer, "serializer");
        g gVarK = bVar.k();
        if (gVarK == null) {
            return;
        }
        serializer.startTag(null, "extcommoninfo");
        serializer.startTag(null, "refermsg");
        serializer.startTag(null, "svrid");
        serializer.text(gVarK.o() + "");
        serializer.endTag(null, "svrid");
        serializer.startTag(null, "signature");
        serializer.text(gVarK.getSignature());
        serializer.endTag(null, "signature");
        serializer.startTag(null, "strid");
        serializer.text(gVarK.m());
        serializer.endTag(null, "strid");
        serializer.startTag(null, "createtime");
        serializer.text(gVarK.getCreateTime() + "");
        serializer.endTag(null, "createtime");
        serializer.endTag(null, "refermsg");
        serializer.endTag(null, "extcommoninfo");
    }
}
