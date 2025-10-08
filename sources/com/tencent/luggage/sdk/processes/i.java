package com.tencent.luggage.sdk.processes;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class i implements de5.j {
    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "";
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = r.f29198f;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("INSTANCE_");
            throw null;
        }
        Iterator it = rVar.k().iterator();
        while (it.hasNext()) {
            ((h) it.next()).j();
        }
    }
}
