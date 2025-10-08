package com.tencent.mm.app;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final /* synthetic */ class q3$$c0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        HashMap map = (HashMap) hg5.m.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null) {
                arrayList.add(new Pair((String) entry.getKey(), (Integer) entry.getValue()));
            }
        }
        return arrayList;
    }
}
