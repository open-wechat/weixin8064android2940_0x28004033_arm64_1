package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f71102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f71102d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String appId = (String) obj;
        kotlin.jvm.internal.o.g(appId, "appId");
        List list = (List) this.f71102d.f71122e.get(appId);
        if (list != null) {
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.appbrand.launching.p2) ((com.tencent.mm.plugin.appbrand.service.e4) it.next())).a();
            }
        }
        return oh5.f0.f319900a;
    }
}
