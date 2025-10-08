package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.ByRuntimeQrcodeResult;

/* loaded from: classes8.dex */
public class g8 extends com.tencent.luggage.sdk.launching.h {

    /* renamed from: e */
    public final /* synthetic */ h8 f70761e;

    public g8(h8 h8Var) {
        this.f70761e = h8Var;
    }

    @Override // com.tencent.luggage.sdk.launching.h
    public void a(Parcelable parcelable) {
        String respData;
        ByRuntimeQrcodeResult byRuntimeQrcodeResult = (ByRuntimeQrcodeResult) parcelable;
        if (byRuntimeQrcodeResult == null) {
            respData = "{}";
        } else {
            try {
                respData = new lf0.g().h("transitiveData", byRuntimeQrcodeResult.f80656e).h("data", byRuntimeQrcodeResult.f80655d).toString();
            } catch (lf0.f e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Functional.ByRuntimeQrcodeResult", "toJsonString e = %s", e16);
            }
        }
        h8 h8Var = this.f70761e;
        String uuid = h8Var.f70772a;
        kotlin.jvm.internal.o.g(uuid, "uuid");
        kotlin.jvm.internal.o.g(respData, "respData");
        new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.c(uuid, 5, respData).j();
        com.tencent.mm.plugin.appbrand.service.p4 p4Var = h8Var.f70774c;
        if (p4Var != null) {
            ((com.tencent.mm.plugin.webview.ui.tools.jsapi.j3) p4Var).a(true, respData, 5);
        }
    }
}
