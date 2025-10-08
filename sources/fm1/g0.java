package fm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public class g0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public float f231676d = -85.0f;

    /* renamed from: e */
    public float f231677e = -1000.0f;

    /* renamed from: f */
    public long f231678f = 0;

    public void a(String str, String str2, int i16) {
        if ((System.currentTimeMillis() / 1000) - this.f231678f > 1800) {
            this.f231676d = -85.0f;
            this.f231677e = -1000.0f;
            m2.j("MicroMsg.CardReportLBSManager", "checkDataValid time is out", null);
        }
        if (this.f231676d == -85.0f) {
            m2.j("MicroMsg.CardReportLBSManager", "checkDataValid lbsLatitude ==  LocationGeo.INVALID_LAT", null);
        }
        if (this.f231677e == -1000.0f) {
            m2.j("MicroMsg.CardReportLBSManager", "checkDataValid lbsLongitude ==  LocationGeo.INVALID_LNG", null);
        }
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX, this);
        j1.n().f345592b.g(new gm1.c0(this.f231676d, this.f231677e, str, str2, i16));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CardReportLBSManager", "rplbs onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX, this);
    }
}
