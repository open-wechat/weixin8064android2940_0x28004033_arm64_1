package com.tencent.mm.plugin.downloader_app.model;

import android.os.Bundle;
import java.util.Iterator;

/* loaded from: classes6.dex */
class j0 implements com.tencent.mm.ipcinvoker.j {
    private j0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean z16 = ((Bundle) obj).getBoolean("show");
        Iterator it = k0.f91919v.iterator();
        while (it.hasNext()) {
            ((ts1.u) it.next()).a(z16);
        }
    }
}
