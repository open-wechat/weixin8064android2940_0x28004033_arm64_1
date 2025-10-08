package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.l07;

/* loaded from: classes8.dex */
public enum a3 {
    ;

    public static void a(int i16, Bundle bundle, LinkedList linkedList, h21.k4 k4Var) {
        HashSet hashSet = new HashSet();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            l07 l07Var = (l07) it.next();
            if (!x8.K0(l07Var.f403640d)) {
                hashSet.add(l07Var.f403640d);
            }
        }
        ArrayList arrayList = new ArrayList(hashSet.size());
        arrayList.addAll(hashSet);
        com.tencent.mm.plugin.appbrand.config.p.c(arrayList, i16 == 3 ? h21.w0.RECENTS_LIST : h21.w0.DEFAULT, k4Var);
    }

    public static a3 valueOf(String str) {
        s.e.a(Enum.valueOf(a3.class, str));
        return null;
    }
}
