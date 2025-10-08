package dl4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public abstract class y {
    public static void a(x xVar) {
        if (xVar != null) {
            tv0.x xVar2 = new tv0.x();
            xVar2.a("expid", xVar.f214914b + ",");
            xVar2.a("appid", xVar.f214913a + ",");
            xVar2.a("action", xVar.f214915c + ",");
            xVar2.a(AppMeasurement.Param.TIMESTAMP, xVar.f214916d + ",");
            xVar2.a("hasRedPoint", (xVar.f214917e ? 1 : 0) + ",");
            StringBuilder sb6 = new StringBuilder("report ");
            sb6.append(xVar2.c());
            m2.j("WelabReporter", sb6.toString(), null);
            g0.INSTANCE.c(14206, xVar2);
        }
    }

    public static void b(String str, int i16, boolean z16) {
        x xVar = new x();
        xVar.f214913a = str;
        xVar.f214915c = i16;
        xVar.f214916d = System.currentTimeMillis();
        xVar.f214914b = q.f214902c.b(str).field_expId;
        xVar.f214917e = z16;
        a(xVar);
    }
}
