package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.j2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class x implements j2 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78145a;

    /* renamed from: b */
    public final /* synthetic */ y f78146b;

    public x(y yVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f78146b = yVar;
        this.f78145a = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.j2
    public boolean onAction(Object... objArr) {
        float[] fArr = (float[]) objArr[0];
        HashMap map = new HashMap();
        map.put("x", Float.valueOf(fArr[0]));
        map.put("y", Float.valueOf(fArr[1]));
        map.put("z", Float.valueOf(fArr[2]));
        y yVar = this.f78146b;
        yVar.f78149f.t(map);
        return j0.f78110a.a(yVar.f78149f, this.f78145a);
    }
}
