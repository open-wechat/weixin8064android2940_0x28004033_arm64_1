package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
class m implements com.tencent.mm.ipcinvoker.k0 {
    private m() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int i16 = 0;
        if (!bv4.n0.h(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class)) {
            return new IPCInteger(0);
        }
        Iterator it = ((ArrayList) ((com.tencent.mm.plugin.appbrand.backgroundrunning.b1) ((com.tencent.mm.plugin.appbrand.backgroundrunning.x0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class))).fa()).iterator();
        while (it.hasNext()) {
            if (com.tencent.mm.plugin.appbrand.backgroundrunning.w.b(((AppBrandBackgroundRunningApp) it.next()).f72506f, 2)) {
                i16++;
            }
        }
        return new IPCInteger(i16);
    }
}
