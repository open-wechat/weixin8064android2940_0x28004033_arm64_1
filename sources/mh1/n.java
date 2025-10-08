package mh1;

import android.database.Cursor;
import android.net.Uri;
import v55.i1;

/* loaded from: classes11.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public static final Cursor a(n nVar, Uri uri, String... strArr) {
        nVar.getClass();
        return (Cursor) i1.a("WxDocumentFile.query", new m(strArr, uri));
    }

    public final r b(Uri uri) {
        kotlin.jvm.internal.o.g(uri, "uri");
        return (r) i1.a("WxDocumentFile.fromUri", new l(uri));
    }
}
