package s6;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import pl5.i0;

/* loaded from: classes6.dex */
public final class a implements b {
    @Override // s6.b
    public boolean a(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        if (!o.b(data.getScheme(), "file")) {
            return false;
        }
        i0 i0Var = z6.d.f442014a;
        List<String> pathSegments = data.getPathSegments();
        o.f(pathSegments, "pathSegments");
        String str = (String) n0.X(pathSegments);
        return str != null && !o.b(str, "android_asset");
    }

    @Override // s6.b
    public Object d(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        return b4.b.a(data);
    }
}
