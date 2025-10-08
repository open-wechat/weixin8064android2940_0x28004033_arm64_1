package com.tencent.mm.plugin.scanner;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
class x0 implements com.tencent.mm.ipcinvoker.k0 {
    private x0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        Set setB = y0.b();
        StringBuilder sb6 = new StringBuilder();
        HashSet hashSet = (HashSet) setB;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            sb6.append((String) it.next());
            while (it.hasNext()) {
                sb6.append("|");
                sb6.append((String) it.next());
            }
            bundle.putString("wxCodePrefix", sb6.toString());
        }
        return bundle;
    }
}
