package com.tencent.mm.plugin.appbrand.luggage.customize;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class d0 implements l21.e {

    /* renamed from: d, reason: collision with root package name */
    public final List f80619d;

    public d0(AppBrandRuntime appBrandRuntime) {
        LinkedList linkedList = new LinkedList();
        this.f80619d = linkedList;
        linkedList.add(new l0(appBrandRuntime));
        linkedList.add(new a0());
        linkedList.add(new b0(appBrandRuntime));
        linkedList.add(new z(appBrandRuntime));
    }

    @Override // l21.e
    public String Z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (lVar != null && str != null && str.length() != 0) {
            for (l21.e eVar : this.f80619d) {
                if (eVar.a0(lVar, str)) {
                    return eVar.Z(lVar, str);
                }
            }
        }
        return str;
    }

    @Override // l21.e
    public boolean a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (lVar != null && str != null && str.length() != 0) {
            Iterator it = this.f80619d.iterator();
            while (it.hasNext()) {
                if (((l21.e) it.next()).a0(lVar, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
