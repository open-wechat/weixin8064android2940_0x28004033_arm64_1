package jr;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.GpsInfoEvent;
import com.tencent.mm.autogen.mmdata.rpt.AiWeixinGpsInfoStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.dh;

/* loaded from: classes8.dex */
public class v extends com.tencent.mm.sdk.event.n {
    public v() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GpsInfoEvent gpsInfoEvent = (GpsInfoEvent) iEvent;
        x01.m mVarAa = x01.m.aa();
        mVarAa.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (gpsInfoEvent != null) {
            try {
                dh dhVar = gpsInfoEvent.f51774g;
                if (dhVar != null) {
                    AiWeixinGpsInfoStruct aiWeixinGpsInfoStruct = mVarAa.f419140f;
                    aiWeixinGpsInfoStruct.f52372d = dhVar.f212602a;
                    aiWeixinGpsInfoStruct.f52373e = dhVar.f212603b;
                    aiWeixinGpsInfoStruct.f52374f = dhVar.f212604c;
                    aiWeixinGpsInfoStruct.f52376h = aiWeixinGpsInfoStruct.b("latitude", dhVar.f212606e + "", true);
                    aiWeixinGpsInfoStruct.f52375g = aiWeixinGpsInfoStruct.b("longitude", dhVar.f212605d + "", true);
                    AiWeixinGpsInfoStruct aiWeixinGpsInfoStruct2 = mVarAa.f419140f;
                    a11.b bVarAa = a11.b.aa();
                    bVarAa.requireAccountInitialized();
                    a11.a aVar = bVarAa.f426d;
                    String strM = aiWeixinGpsInfoStruct2.m();
                    r4 r4VarA = aVar.a();
                    if (r4VarA != null) {
                        r4VarA.putString("last_gps_info", strM);
                    }
                }
            } catch (Exception unused) {
            }
        }
        m2.j("MicroMsg.AiWeixinData", "note gps info cost [%s]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return false;
    }
}
