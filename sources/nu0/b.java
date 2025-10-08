package nu0;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import nt0.kc;
import rd5.t0;
import rd5.u0;

/* loaded from: classes14.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f314681a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f314682b = new g();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f314683c = true;

    /* renamed from: d, reason: collision with root package name */
    public static Future f314684d;

    public static void a(int i16, long j16) {
        if (f314683c && !f314681a) {
            e eVar = new e(kc.a(), System.currentTimeMillis(), i16, j16);
            List list = f314682b.f314719f.f314687f;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
            if (copyOnWriteArrayList.size() > 30000) {
                for (int i17 = 0; i17 < 100; i17++) {
                    try {
                        ((CopyOnWriteArrayList) list).remove(0);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.ActiveDetector.ProcessDetector", "addReceiveInterProcessList %s", e16.getMessage());
                    }
                }
            }
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void b(int i16, long j16) {
        if (f314683c && !f314681a) {
            e eVar = new e(kc.a(), System.currentTimeMillis(), i16, j16);
            List list = f314682b.f314719f.f314686e;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
            if (copyOnWriteArrayList.size() > 30000) {
                for (int i17 = 0; i17 < 100; i17++) {
                    try {
                        ((CopyOnWriteArrayList) list).remove(0);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.ActiveDetector.ProcessDetector", "addSendInterProcessList %s", e16.getMessage());
                    }
                }
            }
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static String c(long j16) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(j16));
    }

    public static void d(List list, List list2, boolean z16) {
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            s.e.a(it.next());
        }
    }

    public static final void e(boolean z16) {
        m2.j("MicroMsg.ActiveDetector", "onActive() active:%s", Boolean.valueOf(z16));
        boolean z17 = !a3.f181960a.getSharedPreferences("system_config_prefs", 4).getBoolean("msg_delay_close_detect", false);
        f314683c = z17;
        if (z17) {
            f314681a = z16;
            if (!z16) {
                m2.j("MicroMsg.ActiveDetector", "[oneliang]unactive, time%s, pid:%s", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid()));
                if (f314684d == null) {
                    u0 u0Var = t0.f344539d;
                    g gVar = f314682b;
                    f314684d = ((t0) u0Var).p(gVar);
                    gVar.f314725o = true;
                }
                kc.a();
                return;
            }
            m2.j("MicroMsg.ActiveDetector", "[oneliang]active, time%s, pid:%s", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid()));
            m2.j("MicroMsg.ActiveDetector", "active, interrupt end, time %s", Long.valueOf(System.currentTimeMillis()));
            Future future = f314684d;
            if (future != null) {
                future.cancel(true);
            }
            f314684d = null;
            g gVar2 = f314682b;
            gVar2.f314725o = false;
            gVar2.f314721h = 0L;
            gVar2.f314722i = 0L;
            m2.j("MicroMsg.ActiveDetector", "active, processDetector.clear end, time %s", Long.valueOf(System.currentTimeMillis()));
            kc.a();
        }
    }

    public static a f(f fVar, int i16) {
        if (fVar == null) {
            return null;
        }
        a aVar = new a();
        aVar.f314673d = fVar.f314710e;
        aVar.f314674e = fVar.f314711f;
        aVar.f314675f = fVar.f314712g;
        aVar.f314676g = i16;
        aVar.f314677h = fVar.f314709d;
        aVar.f314679m = fVar.f314714i;
        if (i16 == 1) {
            aVar.f314678i = fVar.f314713h;
        }
        return aVar;
    }
}
