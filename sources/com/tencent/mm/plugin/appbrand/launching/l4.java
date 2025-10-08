package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q4 f79885d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f79886e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(q4 q4Var, di5.l lVar) {
        super(1);
        this.f79885d = q4Var;
        this.f79886e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n6 it = (n6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        q4 q4Var = this.f79885d;
        if (!q4Var.f80201o.get()) {
            this.f79886e.invoke(it);
            boolean z16 = it.f79931b instanceof o6;
            i6 i6Var = q4Var.f80191e;
            m6 request = q4Var.f80188b;
            if (z16) {
                if (i6Var != null) {
                    i6Var.d(request, it);
                }
            } else if (i6Var != null) {
                i6Var.e(request, it);
            }
            int i16 = q4Var.f80199m;
            if (i16 > 0) {
                o11.f.INSTANCE.b(i16, 190);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "onSuccess, request:" + request + ", response:" + it, null);
            h6 h6Var = v6.f80392a;
            ConcurrentLinkedQueue concurrentLinkedQueue = q4Var.f80198l;
            LinkedList linkedList = concurrentLinkedQueue != null ? new LinkedList(concurrentLinkedQueue) : null;
            h6Var.getClass();
            Map map = h6.f79770b;
            kotlin.jvm.internal.o.g(request, "request");
            com.tencent.mm.plugin.appbrand.app.h9.aa().getClass();
            com.tencent.mm.plugin.appbrand.app.h9.Ra();
            try {
                Set setF = h6.f79771c.f(request);
                if (setF != null) {
                    Iterator it5 = setF.iterator();
                    while (it5.hasNext()) {
                        ((di5.l) it5.next()).invoke(it);
                    }
                }
                ((ConcurrentHashMap) map).remove(request);
                Iterator it6 = h6.f79774f.iterator();
                while (it6.hasNext()) {
                    ((di5.r) it6.next()).E(request, it, q4Var.f80190d, linkedList);
                }
            } catch (Throwable th6) {
                ((ConcurrentHashMap) map).remove(request);
                throw th6;
            }
        }
        return oh5.f0.f319900a;
    }
}
