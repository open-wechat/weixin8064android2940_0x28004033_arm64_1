package sd;

import com.tencent.luggage.sdk.customize.impl.g;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import zc1.n0;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc.d f354812d;

    public c(d dVar, wc.d dVar2) {
        this.f354812d = dVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = new g();
        wc.d dVar = this.f354812d;
        dVar.b(q1.class, gVar);
        dVar.b(n0.class, new td.a());
    }
}
