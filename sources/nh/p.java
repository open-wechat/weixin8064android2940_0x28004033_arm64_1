package nh;

import android.os.Handler;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;
import dh.f2;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static Handler f311290a = null;

    /* renamed from: b, reason: collision with root package name */
    public static String f311291b = "unknown";

    /* renamed from: c, reason: collision with root package name */
    public static List f311292c = Collections.emptyList();

    public static void a(boolean z16, String str) {
        wg.u uVarE = d.e();
        if (uVarE != null) {
            uVarE.a(z16);
        }
        if (!z16) {
            b("background");
            return;
        }
        b(str);
        ((rd5.t0) rd5.t0.f344539d).h(new p$$c(), "Matrix.battery.LifeCycle");
        i0.b(false);
    }

    public static void b(String str) {
        wg.u uVar;
        if (pg.d.c() && (uVar = (wg.u) pg.d.d().a(wg.u.class)) != null) {
            if (uVar.f423598g == 4) {
                return;
            }
            String strB = yh.t.b(str);
            yg.w wVar = (yg.w) uVar.f391888h.i(yg.w.class);
            if (wVar != null) {
                if (((com.tencent.matrix.batterycanary.stats.k) wVar.f436284a.i(com.tencent.matrix.batterycanary.stats.k.class)) != null) {
                    new BatteryRecord.SceneStatRecord().f34033f = strB;
                }
                synchronized ("Matrix.battery.AppStatMonitorFeature") {
                    try {
                        List list = wVar.f436519f;
                        if (list != Collections.EMPTY_LIST) {
                            list.add(0, new f2(strB));
                            Handler handler = wVar.f436284a.f423266f;
                            Runnable runnable = wVar.f436520g;
                            handler.removeCallbacks(runnable);
                            wVar.f436284a.f423266f.postDelayed(runnable, 1000L);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                vi.j.c("Matrix.battery.AppStatMonitorFeature", "updateAppImportance when launch: " + strB, new Object[0]);
                wVar.n();
            }
            if ("background".equals(str)) {
                return;
            }
            f311291b = strB;
        }
    }
}
