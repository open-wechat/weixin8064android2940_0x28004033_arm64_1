package o71;

import android.net.Uri;
import c71.q1;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a */
    public static final i f317024a = new i();

    public final int a(q1 q1Var, Uri uri) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean zM;
        m2.j("MicroMsg.ExoContentTypeInferer", "inferer#get, useContentInferer: true", null);
        m2.j("MicroMsg.ExoContentTypeInferer", "infer#ContentContentTypeInferer3, uri: " + uri, null);
        if (uri != null) {
            d dVar = new d(q1Var, uri);
            String string = uri.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            InputStream inputStream = (InputStream) dVar.invoke(string);
            if (inputStream != null) {
                try {
                    try {
                        zM = m71.b.f302969a.a(inputStream);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.AppBrand.ContainerFormatInferer", e16, "judge isHls fail", new Object[0]);
                        zM = j71.g.m(string);
                    }
                    ai5.b.a(inputStream, null);
                } finally {
                }
            } else {
                zM = j71.g.m(string);
            }
            i = zM ? 2 : 3;
            m2.j("MicroMsg.ExoContentTypeInferer", "infer#ContentContentTypeInferer3, type: " + i, null);
        }
        return i;
    }
}
