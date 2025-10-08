package com.tencent.mm.plugin.scanner;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
class w0 implements com.tencent.mm.ipcinvoker.k0 {
    private w0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        Set setA = y0.a();
        StringBuilder sb6 = new StringBuilder();
        HashSet hashSet = (HashSet) setA;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            sb6.append((String) it.next());
            while (it.hasNext()) {
                sb6.append("|");
                sb6.append((String) it.next());
            }
            bundle.putString("brandCodePrefix", sb6.toString());
        }
        return bundle;
    }
}
