package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;

/* loaded from: classes8.dex */
public class l implements y4 {

    /* renamed from: a */
    public final /* synthetic */ JsApiChattingTask f75848a;

    public l(JsApiChattingTask jsApiChattingTask) {
        this.f75848a = jsApiChattingTask;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(b5 b5Var) {
        if (b5Var == null) {
            m2.s("MicroMsg.JsApiChattingTask", "info is null, err", null);
        }
        this.f75848a.c();
    }
}
