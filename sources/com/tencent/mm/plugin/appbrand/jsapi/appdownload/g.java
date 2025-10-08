package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes.dex */
class g implements com.tencent.mm.ipcinvoker.j {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            return;
        }
        ((HashSet) i.f74498n).add(iPCString.f64406d);
    }
}
