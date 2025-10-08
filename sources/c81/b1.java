package c81;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.jsapi.EmptyResult;
import com.tencent.mm.plugin.appbrand.jsapi.webview.bwc.HTMLWebViewWithBWC$OpenSearchRequest;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lc81/b1;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class b1 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof HTMLWebViewWithBWC$OpenSearchRequest)) {
            finishProcess(new EmptyResult());
            return;
        }
        mh4.d2 d2Var = new mh4.d2();
        d2Var.f305076b = 182;
        d2Var.f305077c = 0;
        d2Var.A = !((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).aa(201, 262208);
        String query = ((HTMLWebViewWithBWC$OpenSearchRequest) appBrandProxyUIProcessTask$ProcessRequest).getQuery();
        if (query == null) {
            query = "";
        }
        d2Var.f305078d = query;
        q10.q qVar = (q10.q) bv4.n0.c(q10.q.class);
        int i16 = d2Var.f305076b;
        ((o10.u) qVar).getClass();
        d2Var.f305079e = es2.n.k(i16);
        d2Var.f305075a = a3.f181960a;
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
        finishProcess(new EmptyResult());
    }
}
