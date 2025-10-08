package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;

/* loaded from: classes8.dex */
public class k implements y4 {

    /* renamed from: a */
    public final /* synthetic */ JsApiChattingTask f75846a;

    public k(JsApiChattingTask jsApiChattingTask) {
        this.f75846a = jsApiChattingTask;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(b5 b5Var) {
        if (b5Var == null) {
            m2.s("MicroMsg.JsApiChattingTask", "privateUsername:%s info is null, err", this.f75846a.f75763g);
        }
    }
}
