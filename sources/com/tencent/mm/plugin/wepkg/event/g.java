package com.tencent.mm.plugin.wepkg.event;

import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes6.dex */
class g implements j {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Iterator it = h.f178116a.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() != null) {
                ((c) weakReference.get()).a(obj);
            }
        }
        rVar.a(null);
    }
}
