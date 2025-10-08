package dd1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class y {
    public y(kotlin.jvm.internal.i iVar) {
    }

    public final w a(String src, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        w wVar;
        x xVar = new x(src);
        if (z16) {
            wVar = (w) xVar.invoke();
        } else {
            int i16 = ed1.e.f220495e;
            kotlin.jvm.internal.o.g(src, "src");
            Uri uri = Uri.parse(src);
            ed1.a aVar = new ed1.a(a3.f181960a, o71.z.f317062a, ed1.c.f220493r.createDataSource(), null, 8, null);
            kotlin.jvm.internal.o.d(uri);
            ed1.e eVar = new ed1.e(aVar, new n71.a(aVar, uri, null, 4, null), null);
            try {
                try {
                    boolean zA = m71.b.f302969a.a(eVar);
                    String strB = eVar.b();
                    wVar = new w(src, strB == null ? src : strB, zA, eVar.a(), eVar.f(), eVar.c());
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppBrand.VideoDataSource", e16, "create, judge isHls fail", new Object[0]);
                    wVar = (w) xVar.invoke();
                }
                ai5.b.a(eVar, null);
            } finally {
            }
        }
        Objects.toString(wVar);
        return wVar;
    }

    public final a0 b(String srcUrl) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        w wVarA = a(srcUrl, false);
        return new a0(wVarA.f210230a, wVarA.f210231b, wVarA.f210233d, wVarA.f210234e, wVarA.f210235f, wVarA.f210232c);
    }
}
