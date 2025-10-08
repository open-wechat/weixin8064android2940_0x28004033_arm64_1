package com.tencent.mm.plugin.appbrand.game.preload;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import rg0.j1;

/* loaded from: classes.dex */
final class d implements k0 {
    private d() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String strH = j1.u().h();
        if (!strH.endsWith("/")) {
            strH = strH.concat("/");
        }
        return new IPCString(strH + "appbrand/loadingurl");
    }
}
