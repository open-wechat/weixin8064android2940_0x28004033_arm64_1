package q6;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import bm5.v;
import coil.size.Size;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import ph5.n0;
import pl5.i0;

/* loaded from: classes12.dex */
public final class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f333436a;

    public a(Context context) {
        o.g(context, "context");
        this.f333436a = context;
    }

    @Override // q6.g
    public boolean a(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        if (o.b(data.getScheme(), "file")) {
            i0 i0Var = z6.d.f442014a;
            List<String> pathSegments = data.getPathSegments();
            o.f(pathSegments, "pathSegments");
            if (o.b((String) n0.X(pathSegments), "android_asset")) {
                return true;
            }
        }
        return false;
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) throws IOException {
        List<String> pathSegments = ((Uri) obj).getPathSegments();
        o.f(pathSegments, "data.pathSegments");
        String strE0 = n0.e0(n0.P(pathSegments, 1), "/", null, null, 0, null, null, 62, null);
        InputStream inputStreamOpen = this.f333436a.getAssets().open(strE0);
        o.f(inputStreamOpen, "context.assets.open(path)");
        bm5.m mVarB = v.b(v.f(inputStreamOpen));
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        o.f(singleton, "getSingleton()");
        return new n(mVarB, z6.d.a(singleton, strE0), o6.d.DISK);
    }

    @Override // q6.g
    public String c(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        String string = data.toString();
        o.f(string, "data.toString()");
        return string;
    }
}
