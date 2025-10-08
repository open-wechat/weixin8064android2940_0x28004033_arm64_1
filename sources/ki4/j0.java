package ki4;

import java.util.UUID;

/* loaded from: classes9.dex */
public final class j0 {
    public j0(kotlin.jvm.internal.i iVar) {
    }

    public final k0 a(String word, String query, String tagTitle, String docInfo, int i16, String imgUrl, int i17) {
        kotlin.jvm.internal.o.g(word, "word");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(tagTitle, "tagTitle");
        kotlin.jvm.internal.o.g(docInfo, "docInfo");
        kotlin.jvm.internal.o.g(imgUrl, "imgUrl");
        String string = UUID.randomUUID().toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.o.d(string);
        return new k0(word, query, tagTitle, null, null, string, 0, null, 0, 0, null, i16, 0, jCurrentTimeMillis, 0, null, docInfo, imgUrl, i17, 55256, null);
    }
}
