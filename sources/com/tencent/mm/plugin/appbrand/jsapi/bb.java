package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class bb extends com.tencent.mm.plugin.appbrand.ipc.v {
    private bb() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        JsApiPrivateAddContact$AddContactResult jsApiPrivateAddContact$AddContactResult = new JsApiPrivateAddContact$AddContactResult();
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiPrivateAddContact$AddContactRequest)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiPrivateAddContact", "handleRequest !(request instanceof AddContactRequest)", null);
            jsApiPrivateAddContact$AddContactResult.f74174d = -1;
            finishProcess(jsApiPrivateAddContact$AddContactResult);
        } else {
            JsApiPrivateAddContact$AddContactRequest jsApiPrivateAddContact$AddContactRequest = (JsApiPrivateAddContact$AddContactRequest) appBrandProxyUIProcessTask$ProcessRequest;
            qo4.a aVar = new qo4.a();
            aVar.f338459g = jsApiPrivateAddContact$AddContactRequest.f74173f == 1;
            ((xp4.o) ((xp4.p) ((qo4.m1) bv4.n0.c(qo4.m1.class))).aa(getActivityContext(), jsApiPrivateAddContact$AddContactRequest.f74171d, jsApiPrivateAddContact$AddContactRequest.f74172e, new ab(this, jsApiPrivateAddContact$AddContactResult), aVar)).f();
        }
    }
}
