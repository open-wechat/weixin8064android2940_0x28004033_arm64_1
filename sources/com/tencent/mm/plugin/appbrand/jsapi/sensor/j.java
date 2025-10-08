package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.hardware.SensorManager;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.plugin.appbrand.utils.j2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class j implements j2 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78108a;

    /* renamed from: b */
    public final /* synthetic */ k f78109b;

    public j(k kVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f78109b = kVar;
        this.f78108a = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.j2
    public boolean onAction(Object... objArr) {
        float[] fArr = new float[9];
        k kVar = this.f78109b;
        SensorManager.getRotationMatrix(fArr, null, kVar.f78112e, kVar.f78113f);
        SensorManager.getOrientation(fArr, new float[3]);
        HashMap map = new HashMap();
        float degrees = (float) Math.toDegrees(r6[0]);
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        map.put(TencentLocation.EXTRA_DIRECTION, Float.valueOf(degrees));
        if (kVar.f78115h.equalsIgnoreCase("unknow")) {
            map.put("accuracy", kVar.f78115h + "{value:" + kVar.f78116i + "}");
        } else {
            map.put("accuracy", kVar.f78115h);
        }
        kVar.f78117m.t(map);
        return j0.f78110a.a(kVar.f78117m, this.f78108a);
    }
}
