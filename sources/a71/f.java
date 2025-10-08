package a71;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.ui.launcher.API_openWeAppSearch$OpenSearchResponse;
import com.tencent.mm.plugin.websearch.d1;
import mh4.d2;
import mh4.w0;
import sb0.a2;
import tb0.v0;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f1468d;

    public f(g gVar) {
        this.f1468d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d2 d2Var = new d2();
        d2Var.f305076b = 201;
        d2Var.f305077c = 262208;
        d2Var.A = !((a2) ((v0) n0.c(v0.class))).aa(201, 262208);
        w0 w0Var = (w0) n0.c(w0.class);
        g gVar = this.f1468d;
        ((d1) w0Var).fa(gVar.getActivityContext(), d2Var);
        gVar.finishProcess(new API_openWeAppSearch$OpenSearchResponse(true));
    }
}
