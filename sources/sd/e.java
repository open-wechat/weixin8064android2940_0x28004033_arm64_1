package sd;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.b3;
import y71.h;
import y71.k;

/* loaded from: classes8.dex */
public abstract class e extends com.tencent.luggage.bridge.impl.c {
    @Override // wc.c
    public void a(wc.b bVar) {
        ((n) bVar).b(l21.d.class, this.f28732a);
    }

    @Override // wc.c
    public void b(wc.d dVar) {
        Context context = a3.f181960a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        b3.E = context;
        dVar.b(l21.d.class, this.f28732a);
        dVar.b(h.class, new k());
        dVar.b(x71.b.class, new x71.a());
    }
}
