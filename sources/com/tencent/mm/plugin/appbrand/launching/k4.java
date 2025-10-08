package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ di5.l f79847d;

    /* renamed from: e */
    public final /* synthetic */ q4 f79848e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(di5.l lVar, q4 q4Var) {
        super(1);
        this.f79847d = lVar;
        this.f79848e = q4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WxaPkgLoadProgress it = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f79847d.invoke(it);
        h6 h6Var = v6.f80392a;
        m6 request = this.f79848e.f80188b;
        h6Var.getClass();
        kotlin.jvm.internal.o.g(request, "request");
        com.tencent.mm.plugin.appbrand.app.h9.aa().getClass();
        com.tencent.mm.plugin.appbrand.app.h9.Ra();
        Set setC = h6.f79773e.c(request);
        if (setC != null) {
            Iterator it5 = setC.iterator();
            while (it5.hasNext()) {
                ((di5.l) it5.next()).invoke(it);
            }
        }
        return oh5.f0.f319900a;
    }
}
