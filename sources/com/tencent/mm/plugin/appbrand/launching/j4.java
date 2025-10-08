package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f79822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f79823e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(q4 q4Var, di5.p pVar) {
        super(2);
        this.f79822d = q4Var;
        this.f79823e = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y5 err = (y5) obj;
        String str = (String) obj2;
        kotlin.jvm.internal.o.g(err, "err");
        q4 q4Var = this.f79822d;
        if (!q4Var.f80201o.get() || y5.f80528f == err) {
            this.f79823e.invoke(err, str);
            int i16 = q4Var.f80199m;
            if (i16 > 0) {
                o11.f.INSTANCE.b(i16, 191);
            }
            y5 y5Var = y5.f80534o;
            m6 request = q4Var.f80188b;
            if (y5Var == err) {
                int i17 = h21.r2.a(com.tencent.mm.plugin.appbrand.report.t0.b(request.f79900d, 0)) ? 776 : 368;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(i17, 118);
                com.tencent.mm.plugin.appbrand.report.s0.i(request.f79900d, request.f79904h.a(), request.f79903g, i17, 118, 1);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "onError, request:" + request + ", err:" + err, null);
            v6.f80392a.getClass();
            Map map = h6.f79770b;
            kotlin.jvm.internal.o.g(request, "request");
            com.tencent.mm.plugin.appbrand.app.h9.aa().getClass();
            com.tencent.mm.plugin.appbrand.app.h9.Ra();
            try {
                Set setF = h6.f79772d.f(request);
                if (setF != null) {
                    Iterator it = setF.iterator();
                    while (it.hasNext()) {
                        ((di5.p) it.next()).invoke(err, str);
                    }
                }
            } finally {
                ((ConcurrentHashMap) map).remove(request);
            }
        }
        return oh5.f0.f319900a;
    }
}
