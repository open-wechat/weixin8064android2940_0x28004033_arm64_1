package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.j2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class d implements j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f78091a;

    public d(e eVar) {
        this.f78091a = eVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.j2
    public boolean onAction(Object... objArr) {
        float[] fArr = (float[]) objArr[0];
        HashMap map = new HashMap();
        map.put("x", Float.valueOf((-fArr[0]) / 10.0f));
        map.put("y", Float.valueOf((-fArr[1]) / 10.0f));
        map.put("z", Float.valueOf((-fArr[2]) / 10.0f));
        f fVar = (f) this.f78091a;
        c cVar = fVar.f78097f;
        cVar.t(map);
        return j0.f78110a.a(cVar, fVar.f78098g);
    }
}
