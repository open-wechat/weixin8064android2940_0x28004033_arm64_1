package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.j2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class o implements j2 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78128a;

    /* renamed from: b */
    public final /* synthetic */ p f78129b;

    public o(p pVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f78129b = pVar;
        this.f78128a = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.j2
    public boolean onAction(Object... objArr) {
        float[] fArr = (float[]) objArr[0];
        HashMap map = new HashMap();
        map.put("alpha", Float.valueOf(fArr[0]));
        map.put("beta", Float.valueOf(fArr[1]));
        map.put("gamma", Float.valueOf(fArr[2]));
        p pVar = this.f78129b;
        pVar.f78132f.t(map);
        return j0.f78110a.a(pVar.f78132f, this.f78128a);
    }
}
