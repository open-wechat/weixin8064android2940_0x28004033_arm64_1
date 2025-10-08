package com.tencent.mm.plugin.appbrand.pip;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class m {
    public static final void a(o0 o0Var, nb1.g gVar) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        Iterator it = new LinkedList(((ConcurrentHashMap) o0Var.f82429h).values()).iterator();
        while (it.hasNext()) {
            ((d) it.next()).f82344b.O1(gVar);
        }
    }
}
