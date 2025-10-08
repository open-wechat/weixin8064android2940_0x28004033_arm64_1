package ch3;

import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes13.dex */
public final class u implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f23875d;

    public u(w wVar) {
        this.f23875d = wVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        w wVar = this.f23875d;
        if (!wVar.f23880g) {
            wVar.f23883m = s.f23872f;
            Location location = wVar.f23881h;
            if (location != null) {
                float f16 = location.f179068d;
                if (f16 == -85.0f || location.f179069e == -1000.0f) {
                    m2.e("MicroMsg.Radar.RadarManager", "error! location is null!", null);
                    return false;
                }
                float f17 = location.f179069e;
                int i16 = location.f179070f;
                int i17 = location.f179071g;
                String mac = location.f179072h;
                kotlin.jvm.internal.o.f(mac, "mac");
                String cellId = location.f179073i;
                kotlin.jvm.internal.o.f(cellId, "cellId");
                wVar.f23882i = new a(1, f16, f17, i16, i17, mac, cellId);
                j1.d().g(wVar.f23882i);
            } else {
                m2.e("MicroMsg.Radar.RadarManager", "error! location is null!", null);
            }
        }
        return false;
    }
}
