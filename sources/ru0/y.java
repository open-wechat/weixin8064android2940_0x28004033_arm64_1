package ru0;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.map.geolocation.sapp.TencentLocationManager;
import com.tencent.map.geolocation.sapp.TencentLocationManagerOptions;
import com.tencent.map.geolocation.sapp.TencentLocationRequest;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import vn.w0;
import yt4.e1;
import yt4.h0;
import yt4.n0;

/* loaded from: classes11.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f349642d;

    /* renamed from: e */
    public final /* synthetic */ TencentLocationListener f349643e;

    /* renamed from: f */
    public final /* synthetic */ int f349644f;

    /* renamed from: g */
    public final /* synthetic */ Looper f349645g;

    /* renamed from: h */
    public final /* synthetic */ u f349646h;

    public y(u uVar, Context context, TencentLocationListener tencentLocationListener, int i16, Looper looper) {
        this.f349646h = uVar;
        this.f349642d = context;
        this.f349643e = tencentLocationListener;
        this.f349644f = i16;
        this.f349645g = looper;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue;
        boolean zH = pp4.u.h(this.f349642d, "android.permission.ACCESS_FINE_LOCATION");
        TencentLocationListener tencentLocationListener = this.f349643e;
        if (zH) {
            if (((e1) ((n0) bv4.n0.c(n0.class))).sa(h0.LOCAION, null)) {
                TencentLocationManagerOptions.isLoadLibraryEnabled();
                g0.INSTANCE.idkeyStat(584L, 0L, 1L, true);
                TencentLocationManager.getInstance(u.f349636d, new Pair(TencentLocationManager.TYPE_OAID, "")).setCoordinateType(this.f349644f);
                TencentLocationRequest tencentLocationRequestCreate = TencentLocationRequest.create();
                this.f349646h.getClass();
                Boolean bool = u.f349637e;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    String str = (String) j1.u().d().l(274436, null);
                    boolean z16 = x8.f182599a;
                    if (str == null) {
                        str = "CN";
                    }
                    Boolean boolValueOf = Boolean.valueOf(!"CN".equalsIgnoreCase(str));
                    u.f349637e = boolValueOf;
                    m2.j("MicroMsg.SLocationManager", "isOverseasUser: %b", boolValueOf);
                    zBooleanValue = u.f349637e.booleanValue();
                }
                if (zBooleanValue) {
                    tencentLocationRequestCreate.setLocationDomainMode(1);
                } else {
                    tencentLocationRequestCreate.setLocationDomainMode(0);
                }
                tencentLocationRequestCreate.setInterval(2000L);
                tencentLocationRequestCreate.setAndroidId(w0.c());
                m2.j("MicroMsg.SLocationManager", "requestCode %d", Integer.valueOf(TencentLocationManager.getInstance(u.f349636d, new Pair(TencentLocationManager.TYPE_OAID, "")).requestLocationUpdates(tencentLocationRequestCreate, tencentLocationListener, this.f349645g)));
                return;
            }
        }
        m2.s("MicroMsg.SLocationManager", "no location permission, just return.", null);
        tencentLocationListener.onLocationChanged(null, -1, null);
    }
}
