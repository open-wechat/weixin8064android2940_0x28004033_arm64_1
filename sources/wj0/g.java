package wj0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import mj0.l;
import pj0.u;

/* loaded from: classes15.dex */
public final class g implements f {

    /* renamed from: a */
    public final /* synthetic */ h f392478a;

    public g(h hVar) {
        this.f392478a = hVar;
    }

    public void a(rj0.e resultData) {
        o.g(resultData, "resultData");
        u uVar = u.f327774f;
        h hVar = this.f392478a;
        hVar.getClass();
        hVar.f392484n = uVar;
        hVar.g(resultData);
        if ((resultData.a() ? resultData : null) != null) {
            String str = hVar.f392483m;
            StringBuilder sb6 = new StringBuilder("[ImageLoader] onTaskDownFin. get bitmap successs. ");
            sj0.a aVar = hVar.f392479f;
            sb6.append(aVar);
            sb6.append(' ');
            sb6.append(resultData.f346457b);
            m2.j(str, sb6.toString(), null);
            l.f305588b.a().a(aVar, resultData, hVar.f392482i);
        }
        hVar.f(resultData);
        hVar.b(hVar.f392484n);
    }

    public void b() {
        u uVar = u.f327775g;
        h hVar = this.f392478a;
        hVar.getClass();
        hVar.f392484n = uVar;
        m2.j(hVar.f392483m, "onTaskFail " + hVar.f392479f, null);
        hVar.b(hVar.f392484n);
    }
}
