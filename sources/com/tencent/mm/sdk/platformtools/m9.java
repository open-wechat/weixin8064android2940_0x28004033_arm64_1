package com.tencent.mm.sdk.platformtools;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class m9 implements o0.a {
    public m9(p9 p9Var) {
    }

    @Override // o0.a
    public Object apply(Object obj) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            sb6.append(it.next().toString());
        }
        return sb6.toString();
    }
}
