package com.tencent.mm.feature.appbrand.support;

import android.os.Process;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.magicbrush.p4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess;", "it", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class h<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h f61970a = new h();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        LinkedList linkedList;
        yr.d dVar;
        yr.d dVar2;
        LinkedList linkedList2 = new LinkedList();
        LinkedHashMap linkedHashMap = com.tencent.mm.plugin.appbrand.l.f79340b;
        synchronized (linkedHashMap) {
            linkedList = new LinkedList(linkedHashMap.values());
        }
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dVar = yr.d.WASERVICE;
            dVar2 = yr.d.WAGAME;
            if (!zHasNext) {
                break;
            }
            k6 k6Var = (k6) it.next();
            String str = k6Var.f70470m;
            kotlin.jvm.internal.o.f(str, "getAppId(...)");
            if (k6Var.L1()) {
                dVar = dVar2;
            }
            if (k6Var.a0().M1 != com.tencent.luggage.sdk.launching.p.HEADLESS) {
                z = false;
            }
            linkedList2.add(new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord(str, dVar, z));
        }
        if (linkedList2.isEmpty()) {
            String str2 = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(str2, "getProcessName(...)");
            if (!wk5.i0.l(str2, ":appbrand1", false) && !com.tencent.mm.plugin.appbrand.task.q.m(com.tencent.mm.plugin.appbrand.task.v0.WAGAME)) {
                dVar2 = dVar;
            }
        } else {
            dVar2 = ((AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord) linkedList2.getLast()).f61941e;
        }
        String str3 = com.tencent.mm.app.z.f51272c;
        kotlin.jvm.internal.o.d(str3);
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess(str3, linkedList2, dVar2, wk5.i0.l(str3, ":appbrand1", false) && p4.f139358b, Process.myPid());
    }
}
