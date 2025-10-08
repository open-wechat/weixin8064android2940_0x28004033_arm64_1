package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class b6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f79640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(j6 j6Var) {
        super(1);
        this.f79640d = j6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q4 it = (q4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("cancelPreDownloadTasks for args(scene:");
        j6 j6Var = this.f79640d;
        sb6.append(j6Var.f79824a);
        sb6.append(", username:");
        String str = j6Var.f79825b;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", appId:");
        String str2 = j6Var.f79826c;
        sb6.append(str2 != null ? str2 : "");
        sb6.append("), request:");
        sb6.append(it.f80188b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ICommonPkgFetcher", sb6.toString(), null);
        AtomicBoolean atomicBoolean = it.f80201o;
        ConcurrentLinkedQueue concurrentLinkedQueue = it.f80200n;
        try {
            Iterator it5 = concurrentLinkedQueue.iterator();
            while (it5.hasNext()) {
                com.tencent.mm.plugin.appbrand.appcache.da.da((k11.b) it5.next());
            }
            concurrentLinkedQueue.clear();
            atomicBoolean.set(true);
            ((j4) it.f80194h).invoke(y5.f80528f, null);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            concurrentLinkedQueue.clear();
            atomicBoolean.set(true);
            throw th6;
        }
    }
}
