package com.tencent.mm.plugin.appbrand.jsapi.picker;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class w implements ke1.u {

    /* renamed from: a */
    public final /* synthetic */ x f77875a;

    public w(x xVar) {
        this.f77875a = xVar;
    }

    @Override // ke1.u
    public void a(Object obj) {
        int[] iArr = (int[]) obj;
        int i16 = iArr[0];
        int i17 = iArr[1];
        n nVar = new n(null);
        HashMap map = new HashMap(2);
        map.put("errMsg", "ok");
        map.put("column", Integer.valueOf(i16));
        map.put("current", Integer.valueOf(i17));
        nVar.t(map);
        WeakReference weakReference = this.f77875a.f77858f;
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = weakReference != null ? (com.tencent.mm.plugin.appbrand.jsapi.t) weakReference.get() : null;
        if (tVar == null) {
            return;
        }
        nVar.p(tVar);
        nVar.m();
    }
}
