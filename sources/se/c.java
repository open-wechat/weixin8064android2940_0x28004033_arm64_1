package se;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import rd5.t0;

/* loaded from: classes11.dex */
public class c implements TencentLocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f354969a;

    public c(e eVar) {
        this.f354969a = eVar;
    }

    @Override // com.tencent.map.geolocation.sapp.TencentLocationListener
    public void onLocationChanged(TencentLocation tencentLocation, int i16, String str) {
        if (x3.e()) {
            ((t0) t0.f344539d).h(new b(this, this, tencentLocation, i16, str), "MicroMsg.DefaultTencentLocationManager");
            return;
        }
        if (i16 != 0) {
            m2.e("MicroMsg.DefaultTencentLocationManager", "[mlocationListener]error:%d, reason:%s", Integer.valueOf(i16), str);
        }
        List list = this.f354969a.f354979o;
        if (list != null && ((CopyOnWriteArrayList) list).size() > 0) {
            e eVar = this.f354969a;
            e.a(eVar, eVar.f354979o, i16, str, eVar.e(tencentLocation, false));
            ((CopyOnWriteArrayList) this.f354969a.f354979o).clear();
        }
        List list2 = this.f354969a.f354978n;
        if (list2 != null && ((CopyOnWriteArrayList) list2).size() > 0) {
            e eVar2 = this.f354969a;
            e.a(eVar2, eVar2.f354978n, i16, str, eVar2.e(tencentLocation, true));
            ((CopyOnWriteArrayList) this.f354969a.f354978n).clear();
        }
        List list3 = this.f354969a.f354981q;
        if (list3 != null && ((CopyOnWriteArrayList) list3).size() > 0) {
            e eVar3 = this.f354969a;
            e.a(eVar3, eVar3.f354981q, i16, str, eVar3.e(tencentLocation, false));
        }
        List list4 = this.f354969a.f354980p;
        if (list4 != null && ((CopyOnWriteArrayList) list4).size() > 0) {
            e eVar4 = this.f354969a;
            e.a(eVar4, eVar4.f354980p, i16, str, eVar4.e(tencentLocation, true));
        }
        e eVar5 = this.f354969a;
        eVar5.f354972e = tencentLocation;
        eVar5.f354973f = System.currentTimeMillis();
        if (tencentLocation != null && tencentLocation.getExtra() != null && tencentLocation.getExtra().getBoolean("KEY_IS_HIGH_ACCURACY")) {
            e eVar6 = this.f354969a;
            eVar6.f354974g = tencentLocation;
            eVar6.f354975h = System.currentTimeMillis();
        }
        e eVar7 = this.f354969a;
        eVar7.f354976i = i16;
        eVar7.f354977m = str;
        eVar7.g();
    }

    @Override // com.tencent.map.geolocation.sapp.TencentLocationListener
    public void onStatusUpdate(String str, int i16, String str2) {
        m2.j("MicroMsg.DefaultTencentLocationManager", "[mlocationListener]name:%s, status:%d, desc:%s", str, Integer.valueOf(i16), str2);
    }
}
