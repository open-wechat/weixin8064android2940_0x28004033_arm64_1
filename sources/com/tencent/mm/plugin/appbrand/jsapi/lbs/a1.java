package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class a1 implements cd1.b {

    /* renamed from: d */
    public final /* synthetic */ f1 f76608d;

    public a1(f1 f1Var) {
        this.f76608d = f1Var;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        if (i16 == 0) {
            this.f76608d.f76625g.j(i16, str, aVar);
            return;
        }
        d dVar = this.f76608d.f76626h;
        dVar.getClass();
        HashMap map = new HashMap(2);
        map.put("errCode", Integer.valueOf(i16));
        map.put("errStr", str);
        synchronized (dVar) {
            dVar.p(dVar.f76613i);
            dVar.t(map);
            dVar.m();
        }
    }
}
