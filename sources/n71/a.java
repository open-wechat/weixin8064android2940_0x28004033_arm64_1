package n71;

import android.net.Uri;
import h9.k;
import h9.m;
import h9.n;
import java.io.FilterInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a extends FilterInputStream {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(k dataSource, Uri uri, InputStream realInputStream, int i16, i iVar) {
        if ((i16 & 4) != 0) {
            String scheme = uri.getScheme();
            realInputStream = o.b("http", scheme) || o.b("https", scheme) ? new b(dataSource, uri) : new m(dataSource, new n(uri, 0));
        }
        o.g(dataSource, "dataSource");
        o.g(uri, "uri");
        o.g(realInputStream, "realInputStream");
        super(realInputStream);
    }
}
