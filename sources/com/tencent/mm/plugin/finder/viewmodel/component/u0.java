package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u0 f127957d = new u0();

    public u0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        CopyOnWriteArrayList copyOnWriteArrayListC;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        eo5.p pVar = eo5.p.f222559a;
        synchronized (pVar) {
            if (!pVar.c().isEmpty()) {
                copyOnWriteArrayListC = pVar.c();
            } else {
                try {
                    Collection allObjects = pVar.d().getAllObjects();
                    kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
                    Iterator it = allObjects.iterator();
                    while (it.hasNext()) {
                        eo5.p.f222559a.c().add((ad0.f) it.next());
                    }
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "getFinderAccountUpdateHistoryRecordList fail", null);
                }
                copyOnWriteArrayListC = pVar.c();
            }
        }
        return copyOnWriteArrayListC;
    }
}
