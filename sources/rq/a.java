package rq;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import nt0.kc;
import rg0.j1;
import vj.q7;
import vj.r7;

/* loaded from: classes13.dex */
public final class a implements r7, g {

    /* renamed from: a */
    public static final a f347725a;

    /* renamed from: b */
    public static volatile boolean f347726b = false;

    /* renamed from: c */
    public static boolean f347727c = true;

    /* renamed from: d */
    public static long f347728d;

    /* renamed from: e */
    public static final f f347729e;

    /* renamed from: f */
    public static long f347730f;

    /* renamed from: g */
    public static boolean f347731g;

    /* renamed from: h */
    public static final q7 f347732h;

    static {
        a aVar = new a();
        f347725a = aVar;
        f347729e = new f(aVar);
        f347732h = new hp.e();
    }

    public final boolean a() {
        if (!f347726b) {
            long jS = j1.u().d().s(8196, 0L);
            boolean z16 = (7 & jS) != 0;
            boolean z17 = f347731g || System.currentTimeMillis() - f347730f >= 15000;
            m2.j("FunctionMsg.FunctionMsgEngine", "[isNeedCheckTimer] continueFlag:" + jS + ", isContinueSync:" + z16 + ", isNeedCheck:" + z17 + ", isNeedCheckSoon:" + f347731g, null);
            long jUptimeMillis = z16 ? SystemClock.uptimeMillis() : 0L;
            f347728d = jUptimeMillis;
            if (0 != jUptimeMillis) {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - f347728d;
                if (jUptimeMillis2 >= 1800000) {
                    g0.INSTANCE.idkeyStat(1021L, 0L, 1L, true);
                } else if (jUptimeMillis2 >= 1200000) {
                    g0.INSTANCE.idkeyStat(1021L, 1L, 1L, true);
                } else if (jUptimeMillis2 >= 600000) {
                    g0.INSTANCE.idkeyStat(1021L, 2L, 1L, true);
                }
            }
            if (!z16 && z17) {
                f fVar = f347729e;
                fVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                d dVar = fVar.f347744b;
                synchronized (dVar.f347739d) {
                    m2.j("FunctionMsg.FunctionMsgQueue", "[loop] size:" + dVar.f347736a.size(), null);
                    ListIterator listIterator = dVar.f347736a.listIterator();
                    o.f(listIterator, "listIterator(...)");
                    while (listIterator.hasNext()) {
                        Object next = listIterator.next();
                        o.f(next, "next(...)");
                        e eVar = (e) next;
                        if (eVar.f347741b.field_actionTime <= kc.a() / 1000) {
                            listIterator.remove();
                            dVar.f347737b.remove(eVar.f347741b.field_functionmsgid);
                            dVar.f347738c.b(eVar);
                        }
                    }
                }
                m2.j("FunctionMsg.FunctionMsgTimer", "[check] Cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                f347730f = System.currentTimeMillis();
                f347731g = false;
                m2.j("FunctionMsg.FunctionMsgEngine", "[checkLoop] check time:%s", Long.valueOf(System.currentTimeMillis()));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(wq4.b4 r45, java.util.Map r46, java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq.a.b(wq4.b4, java.util.Map, java.lang.String):void");
    }
}
