package i50;

import com.tencent.mm.autogen.events.GpsInfoEvent;
import com.tencent.mm.modelstat.j0;
import com.tencent.mm.modelstat.l0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.dh;
import java.util.HashMap;
import rg0.j1;

@cv4.b
/* loaded from: classes8.dex */
public class u extends bv4.w implements j50.x {
    public void aa(int i16, float f16, float f17, int i17) {
        HashMap map = l0.f67390a;
        synchronized (l0.class) {
            if (i16 < 2000 || f16 == 0.0f || f17 == 0.0f) {
                m2.e("MicroMsg.NetTypeReporter", "reportGps, invalid args, scene = %d, lon = %f, lat = %f, pre = %d", Integer.valueOf(i16), Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i17));
                return;
            }
            long j16 = l0.f67403n;
            boolean z16 = x8.f182599a;
            if (System.currentTimeMillis() - j16 < 60000) {
                m2.e("MicroMsg.NetTypeReporter", "reportGps, hit lastReportGpsLimit, request dropped, scene = %d, lon = %f, lat = %f, pre = %d", Integer.valueOf(i16), Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i17));
                return;
            }
            m2.j("MicroMsg.NetTypeReporter", "reportGps scene:%d lon:%f lat:%f pre:%d last:%d", Integer.valueOf(i16), Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i17), Long.valueOf(System.currentTimeMillis() - l0.f67403n));
            l0.f67403n = System.currentTimeMillis();
            l0.f67402m = i16;
            l0.f67398i = System.currentTimeMillis();
            l0.f67401l = i17;
            l0.f67399j = f17;
            l0.f67400k = f16;
            GpsInfoEvent gpsInfoEvent = new GpsInfoEvent();
            dh dhVar = gpsInfoEvent.f51774g;
            dhVar.f212602a = i16;
            dhVar.f212603b = System.currentTimeMillis();
            dh dhVar2 = gpsInfoEvent.f51774g;
            dhVar2.f212604c = i17;
            dhVar2.f212605d = f16;
            dhVar2.f212606e = f17;
            gpsInfoEvent.e();
            if (a3.f181960a.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                m2.s("MicroMsg.NetTypeReporter", "reportGps failed, no location perms: scene=%d", Integer.valueOf(i16));
                return;
            }
            try {
                j1.e().k(new j0(), 5000L);
            } catch (Exception e16) {
                m2.e("MicroMsg.NetTypeReporter", "reportGps :%s", c4.c(e16));
            }
        }
    }
}
