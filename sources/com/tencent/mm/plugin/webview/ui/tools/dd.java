package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

@ve0.a
/* loaded from: classes6.dex */
final class dd implements com.tencent.mm.ipcinvoker.j {
    private dd() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws IllegalAccessException, InstantiationException {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUIStyleHelper", "InvokeTask, mm received invalid data", null);
            return;
        }
        String string = bundle.getString("userName");
        String string2 = bundle.getString("exportId");
        int i16 = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(string);
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).r(com.tencent.mm.sdk.platformtools.a3.f181960a, string, string2, 9, i16, null);
    }
}
