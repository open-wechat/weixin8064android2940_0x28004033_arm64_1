package s6;

import android.net.Uri;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements b {
    @Override // s6.b
    public boolean a(Object obj) {
        String data = (String) obj;
        o.g(data, "data");
        return true;
    }

    @Override // s6.b
    public Object d(Object obj) {
        String data = (String) obj;
        o.g(data, "data");
        Uri uri = Uri.parse(data);
        o.f(uri, "parse(this)");
        return uri;
    }
}
