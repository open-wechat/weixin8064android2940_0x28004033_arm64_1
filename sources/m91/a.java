package m91;

import android.content.Context;
import com.tencent.luggage.bridge.impl.c;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.appbrand.jsapi.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.b3;
import n91.d;
import w11.k;
import wc.b;

/* loaded from: classes8.dex */
public class a extends c {

    /* renamed from: b */
    public static final k f303616b = new d();

    @Override // wc.c
    public void a(b bVar) {
        m2.j("MicroMsg.LuggageInitDelegateWxImpl", "onInitComponent %s", z.f51272c);
        ((n) bVar).b(l21.d.class, this.f28732a);
    }

    @Override // wc.c
    public void b(wc.d dVar) {
        m2.j("MicroMsg.LuggageInitDelegateWxImpl", "onInitialize %s", z.f51272c);
        Context context = a3.f181960a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        b3.E = context;
        dVar.b(l21.d.class, this.f28732a);
        dVar.b(k.class, f303616b);
    }
}
