package com.tencent.mm.plugin.downloader.event;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.webview.luggage.d;
import hx.j1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
class b implements j {
    private b() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        Iterator it = ((CopyOnWriteArraySet) c.f91549g).iterator();
        while (it.hasNext()) {
            ((d) ((j1) it.next())).a(bundle);
        }
    }
}
