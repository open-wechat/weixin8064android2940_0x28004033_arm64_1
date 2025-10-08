package jj0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class g {
    public final void a(sj0.a url, oj0.h fileNameCreator, pj0.c loader, c callback) throws Throwable {
        o.g(url, "url");
        o.g(fileNameCreator, "fileNameCreator");
        o.g(loader, "loader");
        o.g(callback, "callback");
        f fVar = new f(loader, this, url, fileNameCreator, callback);
        pj0.o oVar = (pj0.o) loader;
        if (oVar.f327755c == null) {
            qj0.g gVar = (qj0.g) oVar.f327753a;
            StringBuilder sb6 = new StringBuilder("pool heavy poolSize ");
            qj0.h hVar = gVar.f337590c;
            sb6.append(hVar.f337594a);
            sb6.append(" priority ");
            int i16 = hVar.f337594a;
            sb6.append(i16);
            sb6.append(" name: ");
            String str = gVar.f337592e;
            sb6.append(str);
            m2.j(gVar.f337593f, sb6.toString(), null);
            oVar.f327755c = new qj0.c(str, i16, i16, new uj0.a());
        }
        pj0.a aVar = oVar.f327755c;
        if (aVar != null) {
            ((qj0.c) aVar).execute(fVar);
        }
    }

    public abstract void b(sj0.a aVar, oj0.h hVar, b bVar);
}
