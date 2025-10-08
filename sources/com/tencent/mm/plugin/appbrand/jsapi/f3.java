package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.ui.MMActivity;
import wq4.bm0;
import wq4.tl0;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes13.dex */
final class f3 extends com.tencent.mm.plugin.appbrand.ipc.v {
    private f3() {
    }

    private int c(JsApiAddToFavorites$IPCFavRequest jsApiAddToFavorites$IPCFavRequest) {
        zk0 zk0Var = new zk0();
        zk0Var.k0(19);
        String str = jsApiAddToFavorites$IPCFavRequest.f74090n;
        zk0Var.W = str;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            zk0Var.B0(true);
        }
        zk0Var.V = jsApiAddToFavorites$IPCFavRequest.f74090n;
        zk0Var.R0(jsApiAddToFavorites$IPCFavRequest.f74089m);
        zk0Var.p0(jsApiAddToFavorites$IPCFavRequest.f74089m);
        zk0Var.h0(vz1.r1.d(zk0Var.toString(), 19));
        bm0 bm0Var = new bm0();
        bm0Var.e(nt0.w1.s());
        bm0Var.c(System.currentTimeMillis());
        bm0Var.g(jsApiAddToFavorites$IPCFavRequest.f74093q);
        wk0 wk0Var = new wk0();
        wk0Var.f413501e = jsApiAddToFavorites$IPCFavRequest.f74084e;
        wk0Var.f413503g = jsApiAddToFavorites$IPCFavRequest.f74086g;
        wk0Var.f413505i = jsApiAddToFavorites$IPCFavRequest.f74085f;
        wk0Var.f413502f = jsApiAddToFavorites$IPCFavRequest.f74088i;
        wk0Var.f413507n = jsApiAddToFavorites$IPCFavRequest.f74087h;
        wk0Var.f413500d = jsApiAddToFavorites$IPCFavRequest.f74083d;
        wk0Var.f413508o = jsApiAddToFavorites$IPCFavRequest.f74091o;
        wk0Var.f413512s = jsApiAddToFavorites$IPCFavRequest.f74092p;
        wk0Var.f413510q = jsApiAddToFavorites$IPCFavRequest.f74094r;
        wk0Var.f413511r = jsApiAddToFavorites$IPCFavRequest.f74095s;
        tl0 tl0Var = new tl0();
        tl0Var.f410838f.add(zk0Var);
        tl0Var.b(wk0Var);
        tl0Var.o(bm0Var);
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0Var.p(jsApiAddToFavorites$IPCFavRequest.f74089m);
        String str2 = jsApiAddToFavorites$IPCFavRequest.f74089m;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212561e = str2;
        d4Var.f212560d = str2;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 19;
        doFavoriteEvent.e();
        return doFavoriteEvent.f51438h.f212683a;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        JsApiAddToFavorites$IPCFavRequest jsApiAddToFavorites$IPCFavRequest = (JsApiAddToFavorites$IPCFavRequest) appBrandProxyUIProcessTask$ProcessRequest;
        if (jsApiAddToFavorites$IPCFavRequest.f74097u) {
            com.tencent.mm.plugin.appbrand.ui.ma.g(getActivityContext(), true);
        }
        int iC = c(jsApiAddToFavorites$IPCFavRequest);
        JsApiAddToFavorites$IPCFavResult jsApiAddToFavorites$IPCFavResult = new JsApiAddToFavorites$IPCFavResult();
        jsApiAddToFavorites$IPCFavResult.f74098d = iC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToFavorites", "fav result:%d", Integer.valueOf(iC));
        r02.e eVar = (r02.e) bv4.n0.c(r02.e.class);
        MMActivity activityContext = getActivityContext();
        d3 d3Var = new d3(this, jsApiAddToFavorites$IPCFavResult);
        e3 e3Var = new e3(this);
        ((a00.e) eVar).getClass();
        com.tencent.mm.plugin.fav.ui.o1.f(-1, iC, 32, activityContext, null, d3Var, null, e3Var);
    }
}
