package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
class e1 implements com.tencent.mm.ipcinvoker.j {
    private e1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = new IPCString();
        iPCString.f64406d = com.tencent.mm.plugin.webview.model.j5.d(((IPCString) obj).f64406d);
        rVar.a(iPCString);
    }
}
