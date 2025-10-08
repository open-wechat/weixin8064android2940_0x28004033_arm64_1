package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85455d;

    public e3(ICommLibReader iCommLibReader) {
        this.f85455d = iCommLibReader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f3.f85458d.f();
        StringBuilder sb6 = new StringBuilder("onCommLibUsingVersionUpdate, reader: ");
        ICommLibReader iCommLibReader = this.f85455d;
        sb6.append(iCommLibReader);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", sb6.toString(), null);
        String strB = j2.b(iCommLibReader);
        if (strB == null || strB.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "onCommLibUsingVersionUpdate, reader is invalid", null);
            return;
        }
        Set set = f3.f85460f;
        if (set.contains(iCommLibReader)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "onCommLibUsingVersionUpdate, is creating now", null);
            return;
        }
        set.add(iCommLibReader);
        l3.f85522f.getClass();
        l3[] l3VarArrValues = l3.values();
        ArrayList arrayList = new ArrayList();
        for (l3 l3Var : l3VarArrValues) {
            if (!l3Var.f85528e) {
                arrayList.add(l3Var);
            }
        }
        AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "onCommLibUsingVersionUpdate, creatingCount: " + atomicInteger, null);
        k3 k3Var = l3.f85522f;
        d3 d3Var = new d3(iCommLibReader, strB, atomicInteger);
        k3Var.getClass();
        l3[] l3VarArrValues2 = l3.values();
        ArrayList arrayList2 = new ArrayList();
        for (l3 l3Var2 : l3VarArrValues2) {
            if (!l3Var2.f85528e) {
                arrayList2.add(l3Var2);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            d3Var.invoke(it.next());
        }
    }
}
