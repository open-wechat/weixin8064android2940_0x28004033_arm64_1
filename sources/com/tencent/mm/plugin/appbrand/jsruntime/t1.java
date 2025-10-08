package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
final class t1 implements com.tencent.mm.ipcinvoker.k0 {
    private t1() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String strH = rg0.j1.u().h();
        if (!strH.endsWith("/")) {
            strH = strH.concat("/");
        }
        return new IPCString(strH + "appbrand/jscache");
    }
}
